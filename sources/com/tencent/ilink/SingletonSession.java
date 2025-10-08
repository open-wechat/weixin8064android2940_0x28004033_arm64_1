package com.tencent.ilink;

import com.tencent.ilink.auth.IlinkLoginRequest;
import com.tencent.ilink.auth.IlinkLoginType;
import com.tencent.ilink.auth.IlinkUserInfo;
import com.tencent.ilink.base.IlinkAuthConfig;
import com.tencent.wechat.zidl2.DestructorThread;
import com.tencent.wechat.zidl2.ZidlBaseCaller;
import com.tencent.wechat.zidl2.ZidlLibraryLoader;
import com.tencent.wechat.zidl2.ZidlUtil;

/* loaded from: classes14.dex */
public class SingletonSession extends ZidlBaseCaller {
    private Destructor destructor;
    ZIDL_AbazjmglK jniCaller = new ZIDL_AbazjmglK();

    public static class Destructor extends DestructorThread.Destructor {
        long nativeHandler;
        public String zidlIdentity;
        public String zidlSvrIdentity;

        public Destructor(Object obj, long j16) {
            super(obj);
        }

        @Override // com.tencent.wechat.zidl2.DestructorThread.Destructor
        public void destruct() {
            ZIDL_AbazjmglK.ZIDL_AbazjmglD(this.nativeHandler, this.zidlIdentity, this.zidlSvrIdentity);
        }
    }

    public interface RequireLoginEvent {
        void event(boolean z16);
    }

    public SingletonSession(ZidlBaseCaller.ObjConstructorKey objConstructorKey, String str, String str2, long j16) {
        this.zidlCreateName = str;
        this.zidlSvrIdentity = str2;
        this.refCntManagerHandler = j16;
        ZidlLibraryLoader.getInstance().loadLibrary("ilink2", "ilink2");
        this.jniCaller.ZIDL_AbazjmglC(this, this.zidlCreateName, this.zidlSvrIdentity, null);
    }

    public static SingletonSession buildZidlObjForHolder(String str, String str2, long j16) {
        return new SingletonSession(new ZidlBaseCaller.ObjConstructorKey(), str, str2, j16);
    }

    public void config(String str, boolean z16, IlinkAuthConfig ilinkAuthConfig) {
        this.jniCaller.ZIDL_A(this.nativeHandler, str, z16, ilinkAuthConfig.toByteArrayOrNull());
    }

    public void login(IlinkLoginType ilinkLoginType, IlinkLoginRequest ilinkLoginRequest) {
        this.jniCaller.ZIDL_C(this.nativeHandler, ilinkLoginType.getNumber(), ilinkLoginRequest.toByteArrayOrNull());
    }

    public void logout() {
        this.jniCaller.ZIDL_E(this.nativeHandler);
    }

    public NetworkManager newNetworkManager() {
        return (NetworkManager) ZidlUtil.jniToJavaObj2(this.jniCaller.ZIDL_F(this.nativeHandler), new AppDeviceSession$$a());
    }

    @Override // com.tencent.wechat.zidl2.ZidlBaseCaller
    public void readyForLifeCycle() {
        Destructor destructor = new Destructor(this, this.nativeHandler);
        this.destructor = destructor;
        destructor.nativeHandler = this.nativeHandler;
        destructor.zidlIdentity = this.zidlIdentity;
        destructor.zidlSvrIdentity = this.zidlSvrIdentity;
    }

    public void subscribeRequireLoginEvent(String str, RequireLoginEvent requireLoginEvent) {
        this.jniCaller.subscribeRequireLoginEvent(str, requireLoginEvent);
    }

    public void unsubscribeRequireLoginEvent(String str) {
        this.jniCaller.unsubscribeRequireLoginEvent(str);
    }

    public IlinkUserInfo userInfo() {
        return (IlinkUserInfo) ZidlUtil.mmpbUnSerialize(IlinkUserInfo.getDefaultInstance(), this.jniCaller.ZIDL_D(this.nativeHandler));
    }
}
