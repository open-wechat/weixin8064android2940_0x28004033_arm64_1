package com.tencent.tmassistantsdk.downloadservice;

/* loaded from: classes11.dex */
public class StopRequestException extends Exception {
    protected static final long serialVersionUID = 1;
    public final int mFinalErrCode;

    public StopRequestException(int i16, String str) {
        super(str);
        this.mFinalErrCode = i16;
    }

    public StopRequestException(int i16, Throwable th6) {
        super(th6);
        this.mFinalErrCode = i16;
    }
}
