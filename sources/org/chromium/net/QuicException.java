package org.chromium.net;

/* loaded from: classes15.dex */
public abstract class QuicException extends NetworkException {
    public QuicException(String str, Throwable th6) {
        super(str, th6);
    }

    public abstract int getQuicDetailedErrorCode();
}
