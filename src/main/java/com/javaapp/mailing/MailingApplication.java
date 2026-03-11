package com.javaapp.mailing;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;

import java.awt.desktop.AppReopenedEvent;

@SpringBootApplication
public class MailingApplication {
@Autowired
private EmailSender emailSender;
    public static void main(String[] args) {

        SpringApplication.run(MailingApplication.class, args);
    }
@EventListener(ApplicationReadyEvent.class)
    public void sendMail(){
        emailSender.sendEmail("amine150assad@gmail.com",
                "this is subject email",
                "hello dear  i hope you good ");
}
}
