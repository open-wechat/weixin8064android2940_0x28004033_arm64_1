package org.chromium.net.impl;

/* loaded from: classes15.dex */
public class BidirectionalStreamNetworkException extends NetworkExceptionImpl {
    static final /* synthetic */ boolean $assertionsDisabled = false;

    public BidirectionalStreamNetworkException(String str, int i16, int i17) {
        super(str, i16, i17);
    }

    @Override // org.chromium.net.impl.NetworkExceptionImpl, org.chromium.net.NetworkException
    public boolean immediatelyRetryable() {
        int i16 = this.mCronetInternalErrorCode;
        if (i16 == -358 || i16 == -352) {
            return true;
        }
        return super.immediatelyRetryable();
    }
}
