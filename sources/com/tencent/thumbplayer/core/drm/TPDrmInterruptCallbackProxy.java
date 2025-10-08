package com.tencent.thumbplayer.core.drm;

import com.tencent.thumbplayer.core.common.TPNativeLog;

/* loaded from: classes11.dex */
public final class TPDrmInterruptCallbackProxy implements ITPDrmInterruptCallback {
    private long mNativeContext;

    private TPDrmInterruptCallbackProxy() {
    }

    private native boolean native_isInterrupted();

    @Override // com.tencent.thumbplayer.core.drm.ITPDrmInterruptCallback
    public boolean isInterrupted() {
        try {
            return native_isInterrupted();
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
            return false;
        }
    }
}
