package slaouini.kafkaCode.consumer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class KafkaConsumer {
    private static final Logger log = LoggerFactory.getLogger(KafkaConsumer.class);

    @KafkaListener(topics = "timestamp")
    void listenTimestamp(String timestamp) {
        log.info("Received from 'timestamp': {}", timestamp);
    }

   /* @KafkaListener(topics = "user-events")
    void listenUserEvents(String message) {
        log.info("Received from 'user-events': {}", message);
    }*/
    @KafkaListener(topics = "user-events")
    public void listenUserEvents(String event) {
        log.info("Received from user-events: {}", event);
    }

    @KafkaListener(topics = "timestamp")
    public void listener(String timestamp) {
        log.info("Received: {}", timestamp);
    }






}