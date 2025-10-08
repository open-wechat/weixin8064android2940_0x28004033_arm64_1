package com.tencent.ilink;

import com.tencent.ilink.network.CloudCgiRequest;
import com.tencent.wechat.zidl2.DestructorThread;
import com.tencent.wechat.zidl2.ZidlBaseCaller;
import com.tencent.wechat.zidl2.ZidlLibraryLoader;
import com.tencent.wechat.zidl2.ZidlUtil;

/* loaded from: classes14.dex */
public class CloudSession extends ZidlBaseCaller {
    private Destructor destructor;
    ZIDL_AbazD3jM7K jniCaller = new ZIDL_AbazD3jM7K();

    public interface CancelCloudCgiRequestEvent {
        void event(int i16);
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
            ZIDL_AbazD3jM7K.ZIDL_AbazD3jM7D(this.nativeHandler, this.zidlIdentity, this.zidlSvrIdentity);
        }
    }

    public interface LoginEvent {
        void event();
    }

    /* loaded from: classes8.dex */
    public interface LogoutCallback {
        void complete(int i16);
    }

    public interface SendCloudCgiRequestEvent {
        void event(CloudCgiRequest cloudCgiRequest);
    }

    public CloudSession(ZidlBaseCaller.ObjConstructorKey objConstructorKey, String str, String str2, long j16) {
        this.zidlCreateName = str;
        this.zidlSvrIdentity = str2;
        this.refCntManagerHandler = j16;
        ZidlLibraryLoader.getInstance().loadLibrary("ilink2", "ilink2");
        this.jniCaller.ZIDL_AbazD3jM7C(this, this.zidlCreateName, this.zidlSvrIdentity, null);
    }

    public static CloudSession buildZidlObjForHolder(String str, String str2, long j16) {
        return new CloudSession(new ZidlBaseCaller.ObjConstructorKey(), str, str2, j16);
    }

    public void config(String str) {
        this.jniCaller.ZIDL_A(this.nativeHandler, str);
    }

    public byte[] lockToUseCustomAuth() {
        return this.jniCaller.ZIDL_H(this.nativeHandler);
    }

    public void logoutAsync(LogoutCallback logoutCallback) {
        this.jniCaller.ZIDL_GV(this.nativeHandler, logoutCallback);
    }

    public void manualDestroy() {
        this.jniCaller.ZIDL_K(this.nativeHandler);
    }

    public NetworkManager newNetworkManager() {
        return (NetworkManager) ZidlUtil.jniToJavaObj2(this.jniCaller.ZIDL_J(this.nativeHandler), new AppDeviceSession$$a());
    }

    public void notifyAuthResult(int i16, byte[] bArr) {
        this.jniCaller.ZIDL_I(this.nativeHandler, i16, bArr);
    }

    @Override // com.tencent.wechat.zidl2.ZidlBaseCaller
    public void readyForLifeCycle() {
        Destructor destructor = new Destructor(this, this.nativeHandler);
        this.destructor = destructor;
        destructor.nativeHandler = this.nativeHandler;
        destructor.zidlIdentity = this.zidlIdentity;
        destructor.zidlSvrIdentity = this.zidlSvrIdentity;
    }

    public void receiveCloudCgiResponse(int i16, int i17, byte[] bArr) {
        this.jniCaller.ZIDL_D(this.nativeHandler, i16, i17, bArr);
    }

    public void receiveCloudNotify(byte[] bArr) {
        this.jniCaller.ZIDL_E(this.nativeHandler, bArr);
    }

    public void subscribeCancelCloudCgiRequestEvent(String str, CancelCloudCgiRequestEvent cancelCloudCgiRequestEvent) {
        this.jniCaller.subscribeCancelCloudCgiRequestEvent(str, cancelCloudCgiRequestEvent);
    }

    public void subscribeLoginEvent(String str, LoginEvent loginEvent) {
        this.jniCaller.subscribeLoginEvent(str, loginEvent);
    }

    public void subscribeSendCloudCgiRequestEvent(String str, SendCloudCgiRequestEvent sendCloudCgiRequestEvent) {
        this.jniCaller.subscribeSendCloudCgiRequestEvent(str, sendCloudCgiRequestEvent);
    }

    public void unsubscribeCancelCloudCgiRequestEvent(String str) {
        this.jniCaller.unsubscribeCancelCloudCgiRequestEvent(str);
    }

    public void unsubscribeLoginEvent(String str) {
        this.jniCaller.unsubscribeLoginEvent(str);
    }

    public void unsubscribeSendCloudCgiRequestEvent(String str) {
        this.jniCaller.unsubscribeSendCloudCgiRequestEvent(str);
    }
}
