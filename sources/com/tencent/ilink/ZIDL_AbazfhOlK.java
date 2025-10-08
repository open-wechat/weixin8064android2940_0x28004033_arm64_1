package com.tencent.ilink;

import com.tencent.ilink.AppDeviceSession;
import com.tencent.wechat.zidl2.ZidlObjHolder2;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes14.dex */
class ZIDL_AbazfhOlK {
    private static final AtomicLong taskId = new AtomicLong(0);
    private final ConcurrentHashMap<String, AppDeviceSession.SessionTimeoutEvent> sessionTimeoutEventMap = new ConcurrentHashMap<>();

    public static long GenTaskId() {
        return taskId.incrementAndGet();
    }

    public static native void ZIDL_AbazfhOlD(long j16, String str, String str2);

    private void ZIDL_EI() {
        this.sessionTimeoutEventMap.size();
        for (Map.Entry<String, AppDeviceSession.SessionTimeoutEvent> entry : this.sessionTimeoutEventMap.entrySet()) {
            entry.getKey();
            entry.getValue().event();
        }
    }

    public native String ZIDL_A(long j16);

    public native void ZIDL_AbazfhOlC(Object obj, String str, String str2, Object obj2);

    public native long ZIDL_B(long j16);

    public native ZidlObjHolder2 ZIDL_C(long j16);

    public native ZidlObjHolder2 ZIDL_D(long j16);

    public native void ZIDL_F(long j16);

    public void subscribeSessionTimeoutEvent(String str, AppDeviceSession.SessionTimeoutEvent sessionTimeoutEvent) {
        this.sessionTimeoutEventMap.put(str, sessionTimeoutEvent);
    }

    public void unsubscribeSessionTimeoutEvent(String str) {
        this.sessionTimeoutEventMap.remove(str);
    }
}
