package com.example;

import org.junit.Test;
import static org.junit.Assert.*;

public class AppTest {
    @Test
    public void testApp() {
        App app = new App();
        assertEquals("Hello Ivolve Trainee, you have successfuly run maven application", app.getGreeting());
    }
}
