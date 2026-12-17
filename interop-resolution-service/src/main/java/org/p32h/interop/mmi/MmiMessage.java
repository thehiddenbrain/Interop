package org.p32h.interop.mmi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record MmiMessage(String messageType, String statusCode, String messageCode, String message) {

    /**
     * Leaves out the free text, which may carry PHI, so a log line that prints MMI's messages shows their type, status
     * and code only. The text goes to the caller as MMI sent it, in {@code sourceMessage} or in an error message, and
     * reaches the log only inside the raw MMI body, when {@code mmi.log-payloads} is on.
     */
    @Override
    public String toString() {
        return "MmiMessage[type=" + messageType + ", status=" + statusCode + ", code=" + messageCode + "]";
    }
}
