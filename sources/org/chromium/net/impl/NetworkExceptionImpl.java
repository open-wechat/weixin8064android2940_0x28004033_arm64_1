package org.chromium.net.impl;

import org.chromium.net.NetworkException;

/* loaded from: classes15.dex */
public class NetworkExceptionImpl extends NetworkException {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    protected final int mCronetInternalErrorCode;
    protected final int mErrorCode;

    public NetworkExceptionImpl(String str, int i16, int i17) {
        super(str, null);
        this.mErrorCode = i16;
        this.mCronetInternalErrorCode = i17;
    }

    @Override // org.chromium.net.NetworkException
    public int getCronetInternalErrorCode() {
        return this.mCronetInternalErrorCode;
    }

    @Override // org.chromium.net.NetworkException
    public int getErrorCode() {
        return this.mErrorCode;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        StringBuilder sb6 = new StringBuilder(super.getMessage());
        sb6.append(", ErrorCode=");
        sb6.append(this.mErrorCode);
        if (this.mCronetInternalErrorCode != 0) {
            sb6.append(", InternalErrorCode=");
            sb6.append(this.mCronetInternalErrorCode);
        }
        sb6.append(", Retryable=");
        sb6.append(immediatelyRetryable());
        return sb6.toString();
    }

    @Override // org.chromium.net.NetworkException
    public boolean immediatelyRetryable() {
        int i16 = this.mErrorCode;
        return i16 == 3 || i16 == 4 || i16 == 5 || i16 == 6 || i16 == 8;
    }
}
