package com.tencent.ilink;

import com.tencent.ilink.DeviceSession;
import com.tencent.wechat.zidl2.ZidlObjHolder2;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes14.dex */
class ZIDL_AbazB1X2oK {
    private static final AtomicLong taskId = new AtomicLong(0);
    private final ConcurrentHashMap<String, DeviceSession.SessionTimeoutEvent> sessionTimeoutEventMap = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, DeviceSession.LonglinkConnectedEvent> longlinkConnectedEventMap = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, DeviceSession.LonglinkDisconnectedEvent> longlinkDisconnectedEventMap = new ConcurrentHashMap<>();

    public static long GenTaskId() {
        return taskId.incrementAndGet();
    }

    public static native void ZIDL_AbazB1X2oD(long j16, String str, String str2);

    private void ZIDL_FI() {
        this.sessionTimeoutEventMap.size();
        for (Map.Entry<String, DeviceSession.SessionTimeoutEvent> entry : this.sessionTimeoutEventMap.entrySet()) {
            entry.getKey();
            entry.getValue().event();
        }
    }

    private void ZIDL_GI() {
        this.longlinkConnectedEventMap.size();
        for (Map.Entry<String, DeviceSession.LonglinkConnectedEvent> entry : this.longlinkConnectedEventMap.entrySet()) {
            entry.getKey();
            entry.getValue().event();
        }
    }

    private void ZIDL_HI() {
        this.longlinkDisconnectedEventMap.size();
        for (Map.Entry<String, DeviceSession.LonglinkDisconnectedEvent> entry : this.longlinkDisconnectedEventMap.entrySet()) {
            entry.getKey();
            entry.getValue().event();
        }
    }

    public native long ZIDL_A(long j16);

    public native void ZIDL_AbazB1X2oC(Object obj, String str, String str2, Object obj2);

    public native ZidlObjHolder2 ZIDL_B(long j16);

    public native ZidlObjHolder2 ZIDL_C(long j16);

    public native void ZIDL_D(long j16);

    public native void ZIDL_E(long j16, byte[] bArr);

    public native void ZIDL_I(long j16);

    public void subscribeLonglinkConnectedEvent(String str, DeviceSession.LonglinkConnectedEvent longlinkConnectedEvent) {
        this.longlinkConnectedEventMap.put(str, longlinkConnectedEvent);
    }

    public void subscribeLonglinkDisconnectedEvent(String str, DeviceSession.LonglinkDisconnectedEvent longlinkDisconnectedEvent) {
        this.longlinkDisconnectedEventMap.put(str, longlinkDisconnectedEvent);
    }

    public void subscribeSessionTimeoutEvent(String str, DeviceSession.SessionTimeoutEvent sessionTimeoutEvent) {
        this.sessionTimeoutEventMap.put(str, sessionTimeoutEvent);
    }

    public void unsubscribeLonglinkConnectedEvent(String str) {
        this.longlinkConnectedEventMap.remove(str);
    }

    public void unsubscribeLonglinkDisconnectedEvent(String str) {
        this.longlinkDisconnectedEventMap.remove(str);
    }

    public void unsubscribeSessionTimeoutEvent(String str) {
        this.sessionTimeoutEventMap.remove(str);
    }
}
