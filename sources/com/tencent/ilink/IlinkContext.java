package com.tencent.ilink;

import com.tencent.ilink.base.IlinkDomainType;
import com.tencent.ilink.network.IlinkNetProxyInfo;
import com.tencent.ilink.network.IlinkServerIplist;
import com.tencent.ilink.network.IlinkStartConfig;
import com.tencent.wechat.zidl2.ZidlBaseCaller;
import com.tencent.wechat.zidl2.ZidlLibraryLoader;
import com.tencent.wechat.zidl2.ZidlUtil;

/* loaded from: classes14.dex */
public class IlinkContext extends ZidlBaseCaller {
    private static IlinkContext instance = new IlinkContext();
    ZIDL_AbazxgAmK jniCaller = new ZIDL_AbazxgAmK();

    private IlinkContext() {
        this.zidlCreateName = "ilink.IlinkContext@Get";
        ZidlLibraryLoader.getInstance().loadLibrary("ilink2", "ilink2");
        this.jniCaller.ZIDL_AbazxgAmC(this, this.zidlCreateName, this.zidlSvrIdentity);
    }

    public static IlinkContext buildZidlObjForHolder(String str, String str2, long j16) {
        return getInstance();
    }

    public static IlinkContext getInstance() {
        return instance;
    }

    public void changeDomain(IlinkDomainType ilinkDomainType) {
        this.jniCaller.ZIDL_M(this.nativeHandler, ilinkDomainType.getNumber());
    }

    public IlinkStartConfig config() {
        return (IlinkStartConfig) ZidlUtil.mmpbUnSerialize(IlinkStartConfig.getDefaultInstance(), this.jniCaller.ZIDL_C(this.nativeHandler));
    }

    public void foregroundChanged(boolean z16) {
        this.jniCaller.ZIDL_E(this.nativeHandler, z16);
    }

    public CloudSession getCloudSession() {
        return (CloudSession) ZidlUtil.jniToJavaObj2(this.jniCaller.ZIDL_N(this.nativeHandler), new IlinkContext$$e());
    }

    public SingletonSession getSingletonSession() {
        return (SingletonSession) ZidlUtil.jniToJavaObj2(this.jniCaller.ZIDL_O(this.nativeHandler), new IlinkContext$$c());
    }

    public void init(IlinkStartConfig ilinkStartConfig) {
        this.jniCaller.ZIDL_A(this.nativeHandler, ilinkStartConfig.toByteArrayOrNull());
    }

    public boolean isAlreadyGetStrategy() {
        return this.jniCaller.ZIDL_G(this.nativeHandler);
    }

    public void networkChanged() {
        this.jniCaller.ZIDL_D(this.nativeHandler);
    }

    public AppDeviceSession newAppDeviceSession(String str, long j16) {
        return (AppDeviceSession) ZidlUtil.jniToJavaObj2(this.jniCaller.ZIDL_L(this.nativeHandler, str, j16), new IlinkContext$$a());
    }

    public AppSession newAppSession(String str) {
        return (AppSession) ZidlUtil.jniToJavaObj2(this.jniCaller.ZIDL_K(this.nativeHandler, str), new IlinkContext$$b());
    }

    public DeviceSession newDeviceSession() {
        return (DeviceSession) ZidlUtil.jniToJavaObj2(this.jniCaller.ZIDL_J(this.nativeHandler), new IlinkContext$$d());
    }

    public NetworkManager newNetworkManager(String str, long j16) {
        return (NetworkManager) ZidlUtil.jniToJavaObj2(this.jniCaller.ZIDL_P(this.nativeHandler, str, j16), new AppDeviceSession$$a());
    }

    public void setLonglinkIplist(IlinkServerIplist ilinkServerIplist) {
        this.jniCaller.ZIDL_H(this.nativeHandler, ilinkServerIplist.toByteArrayOrNull());
    }

    public void setProxy(IlinkNetProxyInfo ilinkNetProxyInfo) {
        this.jniCaller.ZIDL_F(this.nativeHandler, ilinkNetProxyInfo.toByteArrayOrNull());
    }

    public void setShortlinkIplist(IlinkServerIplist ilinkServerIplist) {
        this.jniCaller.ZIDL_I(this.nativeHandler, ilinkServerIplist.toByteArrayOrNull());
    }

    public void uninit() {
        this.jniCaller.ZIDL_B(this.nativeHandler);
    }
}
