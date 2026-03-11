package com.example.message.service;

import com.example.message.Repository.MessageRepository;
import com.example.message.model.Message;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
    public class MessageService {
        private final MessageRepository repository;

        public MessageService(MessageRepository repository) {
            this.repository = repository;
        }

        public List<Message> getMessages() {
            return repository.getAllMessages();
        }

        public Message findMessageById(int id, String caps) {
            Message message = repository.findMessageById(id, "yes");
            if (caps != null && caps.equals("yes")) {
                return new Message(message.getId(), message.getContent().toUpperCase());
            }
            return message;
        }
    }

