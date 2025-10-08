package com.facebook.jni;

/* loaded from: classes15.dex */
public class CppSystemErrorException extends CppException {
    int errorCode;

    public CppSystemErrorException(String str, int i16) {
        super(str);
        this.errorCode = i16;
    }

    public int getErrorCode() {
        return this.errorCode;
    }
}
