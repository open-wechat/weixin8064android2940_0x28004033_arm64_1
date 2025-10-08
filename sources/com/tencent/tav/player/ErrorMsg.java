package com.tencent.tav.player;

/* loaded from: classes11.dex */
public class ErrorMsg {
    private int errorCode;
    private String errorMsg;

    public ErrorMsg(int i16, String str) {
        this.errorCode = i16;
        this.errorMsg = str;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public String getErrorMsg() {
        return this.errorMsg;
    }
}
