package com.tencent.ilink;

import com.tencent.ilink.SingletonSession;
import com.tencent.wechat.zidl2.ZidlObjHolder2;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes14.dex */
class ZIDL_AbazjmglK {
    private static final AtomicLong taskId = new AtomicLong(0);
    private final ConcurrentHashMap<String, SingletonSession.RequireLoginEvent> requireLoginEventMap = new ConcurrentHashMap<>();

    public static long GenTaskId() {
        return taskId.incrementAndGet();
    }

    public static native void ZIDL_AbazjmglD(long j16, String str, String str2);

    private void ZIDL_BI(boolean z16) {
        this.requireLoginEventMap.size();
        for (Map.Entry<String, SingletonSession.RequireLoginEvent> entry : this.requireLoginEventMap.entrySet()) {
            entry.getKey();
            entry.getValue().event(z16);
        }
    }

    public native void ZIDL_A(long j16, String str, boolean z16, byte[] bArr);

    public native void ZIDL_AbazjmglC(Object obj, String str, String str2, Object obj2);

    public native void ZIDL_C(long j16, int i16, byte[] bArr);

    public native byte[] ZIDL_D(long j16);

    public native void ZIDL_E(long j16);

    public native ZidlObjHolder2 ZIDL_F(long j16);

    public void subscribeRequireLoginEvent(String str, SingletonSession.RequireLoginEvent requireLoginEvent) {
        this.requireLoginEventMap.put(str, requireLoginEvent);
    }

    public void unsubscribeRequireLoginEvent(String str) {
        this.requireLoginEventMap.remove(str);
    }
}
