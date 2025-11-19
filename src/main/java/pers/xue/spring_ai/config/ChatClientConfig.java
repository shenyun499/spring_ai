package pers.xue.spring_ai.config;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.InMemoryChatMemory;
import org.springframework.ai.moonshot.MoonshotChatModel;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
@RequiredArgsConstructor
public class ChatClientConfig {

    final MoonshotChatModel moonshotChatModel;

    final OllamaChatModel ollamaChatModel;

    @Bean
    @Primary
    public ChatClient chatClient() {
        return ChatClient
                .builder(moonshotChatModel)
                .defaultAdvisors(new MessageChatMemoryAdvisor(getChatMemory()))
                .build();
    }

    public ChatMemory getChatMemory() {
        return new InMemoryChatMemory();
    }
}
