package com.tencent.wechat.aff.affroam;

import com.tencent.wechat.zidl2.ZidlBaseCaller;
import com.tencent.wechat.zidl2.ZidlLibraryLoader;

/* loaded from: classes7.dex */
public class u1 extends ZidlBaseCaller {

    /* renamed from: b, reason: collision with root package name */
    public static final u1 f202608b = new u1();

    /* renamed from: a, reason: collision with root package name */
    public final ZIDL_esFfE4Hv2K f202609a;

    public u1() {
        ZIDL_esFfE4Hv2K zIDL_esFfE4Hv2K = new ZIDL_esFfE4Hv2K();
        this.f202609a = zIDL_esFfE4Hv2K;
        this.zidlCreateName = "affroam.RoamMediaFormatter@Get";
        ZidlLibraryLoader.getInstance().loadLibrary("iam_feat_roam", "aff_biz");
        zIDL_esFfE4Hv2K.ZIDL_esFfE4Hv2C(this, this.zidlCreateName, this.zidlSvrIdentity);
    }

    public String a(long j16, String str) {
        return this.f202609a.ZIDL_I(this.nativeHandler, j16, str);
    }

    public String b(long j16, String str) {
        return this.f202609a.ZIDL_H(this.nativeHandler, j16, str);
    }

    public String c(long j16, int i16) {
        return this.f202609a.ZIDL_G(this.nativeHandler, j16, i16);
    }

    public String d(long j16, int i16) {
        return this.f202609a.ZIDL_F(this.nativeHandler, j16, i16);
    }

    public String e(long j16) {
        return this.f202609a.ZIDL_C(this.nativeHandler, j16);
    }

    public String f(long j16) {
        return this.f202609a.ZIDL_D(this.nativeHandler, j16);
    }

    public String g(long j16) {
        return this.f202609a.ZIDL_E(this.nativeHandler, j16);
    }
}
