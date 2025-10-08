package com.tencent.midas.api.request;

/* loaded from: classes6.dex */
public class APIabResult {
    String mMessage;
    int mResponse;

    public APIabResult(int i16, String str) {
        this.mResponse = i16;
        if (str == null || str.trim().length() == 0) {
            this.mMessage = getResponseDesc(i16);
            return;
        }
        this.mMessage = str + " (response: " + getResponseDesc(i16) + ")";
    }

    public static String getResponseDesc(int i16) {
        return "";
    }

    public String getMessage() {
        return this.mMessage;
    }

    public int getResponse() {
        return this.mResponse;
    }

    public boolean isFailure() {
        return !isSuccess();
    }

    public boolean isPendig() {
        return this.mResponse == 101;
    }

    public boolean isSuccess() {
        return this.mResponse == 0;
    }

    public String toString() {
        return "IabResult: " + getMessage();
    }
}
