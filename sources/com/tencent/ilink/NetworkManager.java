package com.tencent.ilink;

import com.tencent.ilink.network.IlinkAppSessionType;
import com.tencent.ilink.network.IlinkBypassMsgList;
import com.tencent.ilink.network.IlinkC2CDownload;
import com.tencent.ilink.network.IlinkC2CDownloadOrigin;
import com.tencent.ilink.network.IlinkC2CDownloadOriginResult;
import com.tencent.ilink.network.IlinkC2CDownloadResult;
import com.tencent.ilink.network.IlinkC2CUpload;
import com.tencent.ilink.network.IlinkC2CUploadResult;
import com.tencent.ilink.network.IlinkKvReportInfo;
import com.tencent.ilink.network.IlinkRequestInfo;
import com.tencent.ilink.network.IlinkSmcBaseInfo;
import com.tencent.ilink.network.ResourceRequestInfo;
import com.tencent.wechat.zidl2.DestructorThread;
import com.tencent.wechat.zidl2.ZidlBaseCaller;
import com.tencent.wechat.zidl2.ZidlLibraryLoader;
import com.tencent.wechat.zidl2.ZidlUtil;
import java.util.ArrayList;

/* loaded from: classes14.dex */
public class NetworkManager extends ZidlBaseCaller {
    private Destructor destructor;
    ZIDL_AbazXgxoK jniCaller = new ZIDL_AbazXgxoK();

    public interface AppSessionTimeoutEvent {
        void event();
    }

    public interface C2CDownloadCallback {
        void complete(IlinkC2CDownloadResult ilinkC2CDownloadResult);
    }

    public interface C2CDownloadOriginCallback {
        void complete(IlinkC2CDownloadOriginResult ilinkC2CDownloadOriginResult);
    }

    public interface C2CDownloadOriginProgressCallback {
        void onProgress(long j16, long j17);
    }

    public interface C2CDownloadProgressCallback {
        void onProgress(long j16, long j17);
    }

    public interface C2CUploadCallback {
        void complete(IlinkC2CUploadResult ilinkC2CUploadResult);
    }

    public interface C2CUploadProgressCallback {
        void onProgress(long j16, long j17);
    }

    public static class Destructor extends DestructorThread.Destructor {
        long nativeHandler;
        public String zidlIdentity;
        public String zidlSvrIdentity;

        public Destructor(Object obj, long j16) {
            super(obj);
        }

        @Override // com.tencent.wechat.zidl2.DestructorThread.Destructor
        public void destruct() {
            ZIDL_AbazXgxoK.ZIDL_AbazXgxoD(this.nativeHandler, this.zidlIdentity, this.zidlSvrIdentity);
        }
    }

    /* loaded from: classes8.dex */
    public interface ReceiveAppMessageEvent {
        void event(IlinkBypassMsgList ilinkBypassMsgList);
    }

    public interface ReceiveNotifyEvent {
        void event(int i16, byte[] bArr);
    }

    public interface ReceiveSyncMessageEvent {
        void event(int i16, byte[] bArr);
    }

    /* loaded from: classes8.dex */
    public interface RequestCheckResourceCallback {
        void complete(int i16, byte[] bArr);
    }

    public interface RequestUploadLogEvent {
        void event(byte[] bArr);
    }

    public interface SendRequestCallback {
        void complete(int i16, byte[] bArr);
    }

    public interface UpdatePushTokenCallback {
        void complete(int i16, byte[] bArr, int i17);
    }

    public NetworkManager(ZidlBaseCaller.ObjConstructorKey objConstructorKey, String str, String str2, long j16) {
        this.zidlCreateName = str;
        this.zidlSvrIdentity = str2;
        this.refCntManagerHandler = j16;
        ZidlLibraryLoader.getInstance().loadLibrary("ilink2", "ilink2");
        this.jniCaller.ZIDL_AbazXgxoC(this, this.zidlCreateName, this.zidlSvrIdentity, null);
    }

    public static NetworkManager buildZidlObjForHolder(String str, String str2, long j16) {
        return new NetworkManager(new ZidlBaseCaller.ObjConstructorKey(), str, str2, j16);
    }

    public void c2CDownloadAsync(IlinkC2CDownload ilinkC2CDownload, C2CDownloadProgressCallback c2CDownloadProgressCallback, C2CDownloadCallback c2CDownloadCallback) {
        this.jniCaller.ZIDL_DV(this.nativeHandler, c2CDownloadProgressCallback, c2CDownloadCallback, ilinkC2CDownload.toByteArrayOrNull());
    }

    public void c2CDownloadOriginAsync(IlinkC2CDownloadOrigin ilinkC2CDownloadOrigin, int i16, C2CDownloadOriginProgressCallback c2CDownloadOriginProgressCallback, C2CDownloadOriginCallback c2CDownloadOriginCallback) {
        this.jniCaller.ZIDL_YV(this.nativeHandler, c2CDownloadOriginProgressCallback, c2CDownloadOriginCallback, ilinkC2CDownloadOrigin.toByteArrayOrNull(), i16);
    }

    public void c2CUploadAsync(IlinkC2CUpload ilinkC2CUpload, C2CUploadProgressCallback c2CUploadProgressCallback, C2CUploadCallback c2CUploadCallback) {
        this.jniCaller.ZIDL_CV(this.nativeHandler, c2CUploadProgressCallback, c2CUploadCallback, ilinkC2CUpload.toByteArrayOrNull());
    }

    public void cancelAllTask() {
        this.jniCaller.ZIDL_E(this.nativeHandler);
    }

    public void cancelC2CTask(String str) {
        this.jniCaller.ZIDL_Z(this.nativeHandler, str);
    }

    public long genTaskId() {
        return this.jniCaller.ZIDL_F(this.nativeHandler);
    }

    public void manualDestroy() {
        this.jniCaller.ZIDL_AB(this.nativeHandler);
    }

    @Override // com.tencent.wechat.zidl2.ZidlBaseCaller
    public void readyForLifeCycle() {
        Destructor destructor = new Destructor(this, this.nativeHandler);
        this.destructor = destructor;
        destructor.nativeHandler = this.nativeHandler;
        destructor.zidlIdentity = this.zidlIdentity;
        destructor.zidlSvrIdentity = this.zidlSvrIdentity;
    }

    public long realUin() {
        return this.jniCaller.ZIDL_G(this.nativeHandler);
    }

    public void requestCheckResourceAsync(ResourceRequestInfo resourceRequestInfo, RequestCheckResourceCallback requestCheckResourceCallback) {
        this.jniCaller.ZIDL_XV(this.nativeHandler, requestCheckResourceCallback, resourceRequestInfo.toByteArrayOrNull());
    }

    public void requestUploadLog(int i16, int i17) {
        this.jniCaller.ZIDL_R(this.nativeHandler, i16, i17);
    }

    public void sendRequestAsync(IlinkRequestInfo ilinkRequestInfo, SendRequestCallback sendRequestCallback) {
        this.jniCaller.ZIDL_AV(this.nativeHandler, sendRequestCallback, ilinkRequestInfo.toByteArrayOrNull());
    }

    public void setSmcBaseInfo(IlinkSmcBaseInfo ilinkSmcBaseInfo) {
        this.jniCaller.ZIDL_M(this.nativeHandler, ilinkSmcBaseInfo.toByteArrayOrNull());
    }

    public void setSmcUin(int i16) {
        this.jniCaller.ZIDL_N(this.nativeHandler, i16);
    }

    public long showUin() {
        return this.jniCaller.ZIDL_H(this.nativeHandler);
    }

    public void smcFlush() {
        this.jniCaller.ZIDL_P(this.nativeHandler);
    }

    public void subscribeAppSessionTimeoutEvent(String str, AppSessionTimeoutEvent appSessionTimeoutEvent) {
        this.jniCaller.subscribeAppSessionTimeoutEvent(str, appSessionTimeoutEvent);
    }

    public void subscribeNotify(ArrayList<Integer> arrayList) {
        this.jniCaller.ZIDL_I(this.nativeHandler, ZidlUtil.intListToArray(arrayList));
    }

    public void subscribeReceiveAppMessageEvent(String str, ReceiveAppMessageEvent receiveAppMessageEvent) {
        this.jniCaller.subscribeReceiveAppMessageEvent(str, receiveAppMessageEvent);
    }

    public void subscribeReceiveNotifyEvent(String str, ReceiveNotifyEvent receiveNotifyEvent) {
        this.jniCaller.subscribeReceiveNotifyEvent(str, receiveNotifyEvent);
    }

    public void subscribeReceiveSyncMessageEvent(String str, ReceiveSyncMessageEvent receiveSyncMessageEvent) {
        this.jniCaller.subscribeReceiveSyncMessageEvent(str, receiveSyncMessageEvent);
    }

    public void subscribeRequestUploadLogEvent(String str, RequestUploadLogEvent requestUploadLogEvent) {
        this.jniCaller.subscribeRequestUploadLogEvent(str, requestUploadLogEvent);
    }

    public void subscribeSyncMessage(ArrayList<Integer> arrayList) {
        this.jniCaller.ZIDL_K(this.nativeHandler, ZidlUtil.intListToArray(arrayList));
    }

    public void unsubscribeAppSessionTimeoutEvent(String str) {
        this.jniCaller.unsubscribeAppSessionTimeoutEvent(str);
    }

    public void unsubscribeNotify(ArrayList<Integer> arrayList) {
        this.jniCaller.ZIDL_J(this.nativeHandler, ZidlUtil.intListToArray(arrayList));
    }

    public void unsubscribeReceiveAppMessageEvent(String str) {
        this.jniCaller.unsubscribeReceiveAppMessageEvent(str);
    }

    public void unsubscribeReceiveNotifyEvent(String str) {
        this.jniCaller.unsubscribeReceiveNotifyEvent(str);
    }

    public void unsubscribeReceiveSyncMessageEvent(String str) {
        this.jniCaller.unsubscribeReceiveSyncMessageEvent(str);
    }

    public void unsubscribeRequestUploadLogEvent(String str) {
        this.jniCaller.unsubscribeRequestUploadLogEvent(str);
    }

    public void unsubscribeSyncMessage(ArrayList<Integer> arrayList) {
        this.jniCaller.ZIDL_L(this.nativeHandler, ZidlUtil.intListToArray(arrayList));
    }

    public void updateAppSession(byte[] bArr, IlinkAppSessionType ilinkAppSessionType) {
        this.jniCaller.ZIDL_Q(this.nativeHandler, bArr, ilinkAppSessionType.getNumber());
    }

    public void updatePushTokenAsync(byte[] bArr, UpdatePushTokenCallback updatePushTokenCallback) {
        this.jniCaller.ZIDL_BV(this.nativeHandler, updatePushTokenCallback, bArr);
    }

    public void writeKvData(IlinkKvReportInfo ilinkKvReportInfo) {
        this.jniCaller.ZIDL_O(this.nativeHandler, ilinkKvReportInfo.toByteArrayOrNull());
    }
}
