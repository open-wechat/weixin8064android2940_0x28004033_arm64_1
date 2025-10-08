package com.tencent.ilink;

import com.tencent.wechat.zidl2.DestructorThread;
import com.tencent.wechat.zidl2.ZidlBaseCaller;
import com.tencent.wechat.zidl2.ZidlLibraryLoader;
import com.tencent.wechat.zidl2.ZidlUtil;

/* loaded from: classes14.dex */
public class DeviceSession extends ZidlBaseCaller {
    private Destructor destructor;
    ZIDL_AbazB1X2oK jniCaller = new ZIDL_AbazB1X2oK();

    public static class Destructor extends DestructorThread.Destructor {
        long nativeHandler;
        public String zidlIdentity;
        public String zidlSvrIdentity;

        public Destructor(Object obj, long j16) {
            super(obj);
        }

        @Override // com.tencent.wechat.zidl2.DestructorThread.Destructor
        public void destruct() {
            ZIDL_AbazB1X2oK.ZIDL_AbazB1X2oD(this.nativeHandler, this.zidlIdentity, this.zidlSvrIdentity);
        }
    }

    public interface LonglinkConnectedEvent {
        void event();
    }

    public interface LonglinkDisconnectedEvent {
        void event();
    }

    public interface SessionTimeoutEvent {
        void event();
    }

    public DeviceSession(ZidlBaseCaller.ObjConstructorKey objConstructorKey, String str, String str2, long j16) {
        this.zidlCreateName = str;
        this.zidlSvrIdentity = str2;
        this.refCntManagerHandler = j16;
        ZidlLibraryLoader.getInstance().loadLibrary("ilink2", "ilink2");
        this.jniCaller.ZIDL_AbazB1X2oC(this, this.zidlCreateName, this.zidlSvrIdentity, null);
    }

    public static DeviceSession buildZidlObjForHolder(String str, String str2, long j16) {
        return new DeviceSession(new ZidlBaseCaller.ObjConstructorKey(), str, str2, j16);
    }

    public AuthManager getAuthManager() {
        return (AuthManager) ZidlUtil.jniToJavaObj2(this.jniCaller.ZIDL_B(this.nativeHandler), new AppDeviceSession$$b());
    }

    public long ident() {
        return this.jniCaller.ZIDL_A(this.nativeHandler);
    }

    public void manualDestroy() {
        this.jniCaller.ZIDL_I(this.nativeHandler);
    }

    public NetworkManager newNetworkManager() {
        return (NetworkManager) ZidlUtil.jniToJavaObj2(this.jniCaller.ZIDL_C(this.nativeHandler), new AppDeviceSession$$a());
    }

    @Override // com.tencent.wechat.zidl2.ZidlBaseCaller
    public void readyForLifeCycle() {
        Destructor destructor = new Destructor(this, this.nativeHandler);
        this.destructor = destructor;
        destructor.nativeHandler = this.nativeHandler;
        destructor.zidlIdentity = this.zidlIdentity;
        destructor.zidlSvrIdentity = this.zidlSvrIdentity;
    }

    public void startSync() {
        this.jniCaller.ZIDL_D(this.nativeHandler);
    }

    public void subscribeLonglinkConnectedEvent(String str, LonglinkConnectedEvent longlinkConnectedEvent) {
        this.jniCaller.subscribeLonglinkConnectedEvent(str, longlinkConnectedEvent);
    }

    public void subscribeLonglinkDisconnectedEvent(String str, LonglinkDisconnectedEvent longlinkDisconnectedEvent) {
        this.jniCaller.subscribeLonglinkDisconnectedEvent(str, longlinkDisconnectedEvent);
    }

    public void subscribeSessionTimeoutEvent(String str, SessionTimeoutEvent sessionTimeoutEvent) {
        this.jniCaller.subscribeSessionTimeoutEvent(str, sessionTimeoutEvent);
    }

    public void unsubscribeLonglinkConnectedEvent(String str) {
        this.jniCaller.unsubscribeLonglinkConnectedEvent(str);
    }

    public void unsubscribeLonglinkDisconnectedEvent(String str) {
        this.jniCaller.unsubscribeLonglinkDisconnectedEvent(str);
    }

    public void unsubscribeSessionTimeoutEvent(String str) {
        this.jniCaller.unsubscribeSessionTimeoutEvent(str);
    }

    public void updateSession(byte[] bArr) {
        this.jniCaller.ZIDL_E(this.nativeHandler, bArr);
    }
}
