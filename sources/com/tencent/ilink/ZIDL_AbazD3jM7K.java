package com.tencent.ilink;

import com.tencent.ilink.CloudSession;
import com.tencent.ilink.network.CloudCgiRequest;
import com.tencent.wechat.zidl2.ZidlObjHolder2;
import com.tencent.wechat.zidl2.ZidlUtil;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes14.dex */
class ZIDL_AbazD3jM7K {
    private static final AtomicLong taskId = new AtomicLong(0);
    private final ConcurrentHashMap<String, CloudSession.SendCloudCgiRequestEvent> sendCloudCgiRequestEventMap = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, CloudSession.CancelCloudCgiRequestEvent> cancelCloudCgiRequestEventMap = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, CloudSession.LoginEvent> loginEventMap = new ConcurrentHashMap<>();

    public static long GenTaskId() {
        return taskId.incrementAndGet();
    }

    public static native void ZIDL_AbazD3jM7D(long j16, String str, String str2);

    private void ZIDL_BI(byte[] bArr) {
        this.sendCloudCgiRequestEventMap.size();
        for (Map.Entry<String, CloudSession.SendCloudCgiRequestEvent> entry : this.sendCloudCgiRequestEventMap.entrySet()) {
            entry.getKey();
            entry.getValue().event((CloudCgiRequest) ZidlUtil.mmpbUnSerialize(CloudCgiRequest.getDefaultInstance(), bArr));
        }
    }

    private void ZIDL_CI(int i16) {
        this.cancelCloudCgiRequestEventMap.size();
        for (Map.Entry<String, CloudSession.CancelCloudCgiRequestEvent> entry : this.cancelCloudCgiRequestEventMap.entrySet()) {
            entry.getKey();
            entry.getValue().event(i16);
        }
    }

    private void ZIDL_FI() {
        this.loginEventMap.size();
        for (Map.Entry<String, CloudSession.LoginEvent> entry : this.loginEventMap.entrySet()) {
            entry.getKey();
            entry.getValue().event();
        }
    }

    private void ZIDL_GX(Object obj, int i16) {
        ((CloudSession.LogoutCallback) obj).complete(i16);
    }

    public native void ZIDL_A(long j16, String str);

    public native void ZIDL_AbazD3jM7C(Object obj, String str, String str2, Object obj2);

    public native void ZIDL_D(long j16, int i16, int i17, byte[] bArr);

    public native void ZIDL_E(long j16, byte[] bArr);

    public native void ZIDL_GV(long j16, Object obj);

    public native byte[] ZIDL_H(long j16);

    public native void ZIDL_I(long j16, int i16, byte[] bArr);

    public native ZidlObjHolder2 ZIDL_J(long j16);

    public native void ZIDL_K(long j16);

    public void subscribeCancelCloudCgiRequestEvent(String str, CloudSession.CancelCloudCgiRequestEvent cancelCloudCgiRequestEvent) {
        this.cancelCloudCgiRequestEventMap.put(str, cancelCloudCgiRequestEvent);
    }

    public void subscribeLoginEvent(String str, CloudSession.LoginEvent loginEvent) {
        this.loginEventMap.put(str, loginEvent);
    }

    public void subscribeSendCloudCgiRequestEvent(String str, CloudSession.SendCloudCgiRequestEvent sendCloudCgiRequestEvent) {
        this.sendCloudCgiRequestEventMap.put(str, sendCloudCgiRequestEvent);
    }

    public void unsubscribeCancelCloudCgiRequestEvent(String str) {
        this.cancelCloudCgiRequestEventMap.remove(str);
    }

    public void unsubscribeLoginEvent(String str) {
        this.loginEventMap.remove(str);
    }

    public void unsubscribeSendCloudCgiRequestEvent(String str) {
        this.sendCloudCgiRequestEventMap.remove(str);
    }
}
