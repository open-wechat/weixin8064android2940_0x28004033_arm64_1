package com.tencent.wechat.aff.ext_device;

import com.tencent.wechat.zidl2.ZidlBaseCaller;
import com.tencent.wechat.zidl2.ZidlLibraryLoader;

/* loaded from: classes7.dex */
public class c extends ZidlBaseCaller {

    /* renamed from: b, reason: collision with root package name */
    public static final c f202753b = new c();

    /* renamed from: a, reason: collision with root package name */
    public final ZIDL__wvRFproK f202754a;

    public c() {
        ZIDL__wvRFproK zIDL__wvRFproK = new ZIDL__wvRFproK();
        this.f202754a = zIDL__wvRFproK;
        this.zidlCreateName = "ext_device.ExtDeviceStatusManager@Get";
        ZidlLibraryLoader.getInstance().loadLibrary("iam_feat_ext_device", "aff_biz");
        zIDL__wvRFproK.ZIDL__wvRFproC(this, this.zidlCreateName, this.zidlSvrIdentity);
    }

    public void a(int i16, int i17, String str) {
        this.f202754a.ZIDL_A(this.nativeHandler, i16, i17, str);
    }
}
