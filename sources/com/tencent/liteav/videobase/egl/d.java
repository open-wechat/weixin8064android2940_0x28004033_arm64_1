package com.tencent.liteav.videobase.egl;

import java.io.IOException;

/* loaded from: classes13.dex */
public final class d extends IOException {
    private static final long serialVersionUID = 2723743254380545567L;
    public final int mErrorCode;
    private final String mErrorMessage;

    public d(int i16) {
        this(i16, "");
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        if (this.mErrorMessage != null) {
            return "EGL error code: " + this.mErrorCode + ", " + this.mErrorMessage;
        }
        return "EGL error code: " + this.mErrorCode + ", " + super.getMessage();
    }

    public d(int i16, String str) {
        super(str);
        this.mErrorCode = i16;
        this.mErrorMessage = str;
    }

    public d(int i16, String str, Throwable th6) {
        super(str, th6);
        this.mErrorCode = i16;
        this.mErrorMessage = str;
    }
}
