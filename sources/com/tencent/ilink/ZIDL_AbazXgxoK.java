package com.tencent.ilink;

import com.tencent.ilink.NetworkManager;
import com.tencent.ilink.network.IlinkBypassMsgList;
import com.tencent.ilink.network.IlinkC2CDownloadOriginResult;
import com.tencent.ilink.network.IlinkC2CDownloadResult;
import com.tencent.ilink.network.IlinkC2CUploadResult;
import com.tencent.wechat.zidl2.ZidlUtil;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes14.dex */
class ZIDL_AbazXgxoK {
    private static final AtomicLong taskId = new AtomicLong(0);
    private final ConcurrentHashMap<String, NetworkManager.RequestUploadLogEvent> requestUploadLogEventMap = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, NetworkManager.ReceiveNotifyEvent> receiveNotifyEventMap = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, NetworkManager.ReceiveSyncMessageEvent> receiveSyncMessageEventMap = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, NetworkManager.ReceiveAppMessageEvent> receiveAppMessageEventMap = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, NetworkManager.AppSessionTimeoutEvent> appSessionTimeoutEventMap = new ConcurrentHashMap<>();

    public static long GenTaskId() {
        return taskId.incrementAndGet();
    }

    private void ZIDL_AX(Object obj, int i16, byte[] bArr) {
        ((NetworkManager.SendRequestCallback) obj).complete(i16, bArr);
    }

    public static native void ZIDL_AbazXgxoD(long j16, String str, String str2);

    private void ZIDL_BX(Object obj, int i16, byte[] bArr, int i17) {
        ((NetworkManager.UpdatePushTokenCallback) obj).complete(i16, bArr, i17);
    }

    private void ZIDL_CU(Object obj, long j16, long j17) {
        ((NetworkManager.C2CUploadProgressCallback) obj).onProgress(j16, j17);
    }

    private void ZIDL_CX(Object obj, byte[] bArr) {
        ((NetworkManager.C2CUploadCallback) obj).complete((IlinkC2CUploadResult) ZidlUtil.mmpbUnSerialize(IlinkC2CUploadResult.getDefaultInstance(), bArr));
    }

    private void ZIDL_DU(Object obj, long j16, long j17) {
        ((NetworkManager.C2CDownloadProgressCallback) obj).onProgress(j16, j17);
    }

    private void ZIDL_DX(Object obj, byte[] bArr) {
        ((NetworkManager.C2CDownloadCallback) obj).complete((IlinkC2CDownloadResult) ZidlUtil.mmpbUnSerialize(IlinkC2CDownloadResult.getDefaultInstance(), bArr));
    }

    private void ZIDL_SI(byte[] bArr) {
        this.requestUploadLogEventMap.size();
        for (Map.Entry<String, NetworkManager.RequestUploadLogEvent> entry : this.requestUploadLogEventMap.entrySet()) {
            entry.getKey();
            entry.getValue().event(bArr);
        }
    }

    private void ZIDL_TI(int i16, byte[] bArr) {
        this.receiveNotifyEventMap.size();
        for (Map.Entry<String, NetworkManager.ReceiveNotifyEvent> entry : this.receiveNotifyEventMap.entrySet()) {
            entry.getKey();
            entry.getValue().event(i16, bArr);
        }
    }

    private void ZIDL_UI(int i16, byte[] bArr) {
        this.receiveSyncMessageEventMap.size();
        for (Map.Entry<String, NetworkManager.ReceiveSyncMessageEvent> entry : this.receiveSyncMessageEventMap.entrySet()) {
            entry.getKey();
            entry.getValue().event(i16, bArr);
        }
    }

    private void ZIDL_VI(byte[] bArr) {
        this.receiveAppMessageEventMap.size();
        for (Map.Entry<String, NetworkManager.ReceiveAppMessageEvent> entry : this.receiveAppMessageEventMap.entrySet()) {
            entry.getKey();
            entry.getValue().event((IlinkBypassMsgList) ZidlUtil.mmpbUnSerialize(IlinkBypassMsgList.getDefaultInstance(), bArr));
        }
    }

    private void ZIDL_WI() {
        this.appSessionTimeoutEventMap.size();
        for (Map.Entry<String, NetworkManager.AppSessionTimeoutEvent> entry : this.appSessionTimeoutEventMap.entrySet()) {
            entry.getKey();
            entry.getValue().event();
        }
    }

    private void ZIDL_XX(Object obj, int i16, byte[] bArr) {
        ((NetworkManager.RequestCheckResourceCallback) obj).complete(i16, bArr);
    }

    private void ZIDL_YU(Object obj, long j16, long j17) {
        ((NetworkManager.C2CDownloadOriginProgressCallback) obj).onProgress(j16, j17);
    }

    private void ZIDL_YX(Object obj, byte[] bArr) {
        ((NetworkManager.C2CDownloadOriginCallback) obj).complete((IlinkC2CDownloadOriginResult) ZidlUtil.mmpbUnSerialize(IlinkC2CDownloadOriginResult.getDefaultInstance(), bArr));
    }

    public native void ZIDL_AB(long j16);

    public native void ZIDL_AV(long j16, Object obj, byte[] bArr);

    public native void ZIDL_AbazXgxoC(Object obj, String str, String str2, Object obj2);

    public native void ZIDL_BV(long j16, Object obj, byte[] bArr);

    public native void ZIDL_CV(long j16, Object obj, Object obj2, byte[] bArr);

    public native void ZIDL_DV(long j16, Object obj, Object obj2, byte[] bArr);

    public native void ZIDL_E(long j16);

    public native long ZIDL_F(long j16);

    public native long ZIDL_G(long j16);

    public native long ZIDL_H(long j16);

    public native void ZIDL_I(long j16, int[] iArr);

    public native void ZIDL_J(long j16, int[] iArr);

    public native void ZIDL_K(long j16, int[] iArr);

    public native void ZIDL_L(long j16, int[] iArr);

    public native void ZIDL_M(long j16, byte[] bArr);

    public native void ZIDL_N(long j16, int i16);

    public native void ZIDL_O(long j16, byte[] bArr);

    public native void ZIDL_P(long j16);

    public native void ZIDL_Q(long j16, byte[] bArr, int i16);

    public native void ZIDL_R(long j16, int i16, int i17);

    public native void ZIDL_XV(long j16, Object obj, byte[] bArr);

    public native void ZIDL_YV(long j16, Object obj, Object obj2, byte[] bArr, int i16);

    public native void ZIDL_Z(long j16, String str);

    public void subscribeAppSessionTimeoutEvent(String str, NetworkManager.AppSessionTimeoutEvent appSessionTimeoutEvent) {
        this.appSessionTimeoutEventMap.put(str, appSessionTimeoutEvent);
    }

    public void subscribeReceiveAppMessageEvent(String str, NetworkManager.ReceiveAppMessageEvent receiveAppMessageEvent) {
        this.receiveAppMessageEventMap.put(str, receiveAppMessageEvent);
    }

    public void subscribeReceiveNotifyEvent(String str, NetworkManager.ReceiveNotifyEvent receiveNotifyEvent) {
        this.receiveNotifyEventMap.put(str, receiveNotifyEvent);
    }

    public void subscribeReceiveSyncMessageEvent(String str, NetworkManager.ReceiveSyncMessageEvent receiveSyncMessageEvent) {
        this.receiveSyncMessageEventMap.put(str, receiveSyncMessageEvent);
    }

    public void subscribeRequestUploadLogEvent(String str, NetworkManager.RequestUploadLogEvent requestUploadLogEvent) {
        this.requestUploadLogEventMap.put(str, requestUploadLogEvent);
    }

    public void unsubscribeAppSessionTimeoutEvent(String str) {
        this.appSessionTimeoutEventMap.remove(str);
    }

    public void unsubscribeReceiveAppMessageEvent(String str) {
        this.receiveAppMessageEventMap.remove(str);
    }

    public void unsubscribeReceiveNotifyEvent(String str) {
        this.receiveNotifyEventMap.remove(str);
    }

    public void unsubscribeReceiveSyncMessageEvent(String str) {
        this.receiveSyncMessageEventMap.remove(str);
    }

    public void unsubscribeRequestUploadLogEvent(String str) {
        this.requestUploadLogEventMap.remove(str);
    }
}
