package com.tencent.wechat.aff;

import com.tencent.wechat.aff.IlinkAuthKeeper;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes14.dex */
class ZIDL_SoYkO8DQK {
    private static final AtomicLong taskId = new AtomicLong(0);
    private final ConcurrentHashMap<String, IlinkAuthKeeper.RequireAuthCodeEvent> requireAuthCodeEventMap = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, IlinkAuthKeeper.UploadLogCompleteEvent> uploadLogCompleteEventMap = new ConcurrentHashMap<>();

    public static long GenTaskId() {
        return taskId.incrementAndGet();
    }

    private void ZIDL_CI() {
        this.requireAuthCodeEventMap.size();
        for (Map.Entry<String, IlinkAuthKeeper.RequireAuthCodeEvent> entry : this.requireAuthCodeEventMap.entrySet()) {
            entry.getKey();
            entry.getValue().event();
        }
    }

    private void ZIDL_EX(Object obj, int i16, long j16) {
        ((IlinkAuthKeeper.TryAutoLoginCallback) obj).complete(i16, j16);
    }

    private void ZIDL_FX(Object obj, int i16, String str) {
        ((IlinkAuthKeeper.RequestLoginQrcodeCallback) obj).complete(i16, str);
    }

    private void ZIDL_GX(Object obj, int i16, int i17) {
        ((IlinkAuthKeeper.CheckLoginQrCodeCallback) obj).complete(i16, i17);
    }

    private void ZIDL_HX(Object obj, int i16, long j16) {
        ((IlinkAuthKeeper.LoginCallback) obj).complete(i16, j16);
    }

    private void ZIDL_IX(Object obj, int i16) {
        ((IlinkAuthKeeper.LogoutCallback) obj).complete(i16);
    }

    private void ZIDL_KI(int i16) {
        this.uploadLogCompleteEventMap.size();
        for (Map.Entry<String, IlinkAuthKeeper.UploadLogCompleteEvent> entry : this.uploadLogCompleteEventMap.entrySet()) {
            entry.getKey();
            entry.getValue().event(i16);
        }
    }

    public native void ZIDL_A(long j16, String str, int i16, int i17);

    public native void ZIDL_B(long j16);

    public native void ZIDL_D(long j16, int i16, String str);

    public native void ZIDL_EV(long j16, Object obj);

    public native void ZIDL_FV(long j16, Object obj);

    public native void ZIDL_GV(long j16, Object obj);

    public native void ZIDL_HV(long j16, Object obj);

    public native void ZIDL_IV(long j16, Object obj);

    public native void ZIDL_J(long j16, int i16, int i17);

    public native void ZIDL_SoYkO8DQC(Object obj, String str, String str2);

    public void subscribeRequireAuthCodeEvent(String str, IlinkAuthKeeper.RequireAuthCodeEvent requireAuthCodeEvent) {
        this.requireAuthCodeEventMap.put(str, requireAuthCodeEvent);
    }

    public void subscribeUploadLogCompleteEvent(String str, IlinkAuthKeeper.UploadLogCompleteEvent uploadLogCompleteEvent) {
        this.uploadLogCompleteEventMap.put(str, uploadLogCompleteEvent);
    }

    public void unsubscribeRequireAuthCodeEvent(String str) {
        this.requireAuthCodeEventMap.remove(str);
    }

    public void unsubscribeUploadLogCompleteEvent(String str) {
        this.uploadLogCompleteEventMap.remove(str);
    }
}
