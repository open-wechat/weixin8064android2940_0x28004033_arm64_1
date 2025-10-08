package com.tencent.wechat.aff;

import com.tencent.wechat.zidl2.ZidlBaseCaller;
import com.tencent.wechat.zidl2.ZidlLibraryLoader;

/* loaded from: classes14.dex */
public class NetworkAuth extends ZidlBaseCaller {
    private static NetworkAuth instance = new NetworkAuth();
    ZIDL_SoYkoXcKK jniCaller = new ZIDL_SoYkoXcKK();

    public interface EnsureAuthCallback {
        void complete(int i16);
    }

    private NetworkAuth() {
        this.zidlCreateName = "aff.NetworkAuth@Get";
        ZidlLibraryLoader.getInstance().loadLibrary("iam_common", "aff_biz");
        this.jniCaller.ZIDL_SoYkoXcKC(this, this.zidlCreateName, this.zidlSvrIdentity);
    }

    public static NetworkAuth buildZidlObjForHolder(String str, String str2, long j16) {
        return getInstance();
    }

    public static NetworkAuth getInstance() {
        return instance;
    }

    public void ensureAuthAsync(EnsureAuthCallback ensureAuthCallback) {
        this.jniCaller.ZIDL_AV(this.nativeHandler, ensureAuthCallback);
    }
}
