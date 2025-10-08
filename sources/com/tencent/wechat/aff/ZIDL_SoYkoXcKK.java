package com.tencent.wechat.aff;

import com.tencent.wechat.aff.NetworkAuth;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes14.dex */
class ZIDL_SoYkoXcKK {
    private static final AtomicLong taskId = new AtomicLong(0);

    public static long GenTaskId() {
        return taskId.incrementAndGet();
    }

    private void ZIDL_AX(Object obj, int i16) {
        ((NetworkAuth.EnsureAuthCallback) obj).complete(i16);
    }

    public native void ZIDL_AV(long j16, Object obj);

    public native void ZIDL_SoYkoXcKC(Object obj, String str, String str2);
}
