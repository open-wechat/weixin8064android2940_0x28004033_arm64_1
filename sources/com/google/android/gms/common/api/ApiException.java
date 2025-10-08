package com.google.android.gms.common.api;

/* loaded from: classes11.dex */
public class ApiException extends Exception {
    protected final Status mStatus;

    public ApiException(Status status) {
        int statusCode = status.getStatusCode();
        String statusMessage = status.getStatusMessage() != null ? status.getStatusMessage() : "";
        StringBuilder sb6 = new StringBuilder(String.valueOf(statusMessage).length() + 13);
        sb6.append(statusCode);
        sb6.append(": ");
        sb6.append(statusMessage);
        super(sb6.toString());
        this.mStatus = status;
    }

    public int getStatusCode() {
        return this.mStatus.getStatusCode();
    }

    @Deprecated
    public String getStatusMessage() {
        return this.mStatus.getStatusMessage();
    }
}
