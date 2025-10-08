package com.tencent.wechat.aff.brand_service;

import com.tencent.wechat.mm.brand_service.l1;
import com.tencent.wechat.zidl2.ZidlBaseCaller;
import com.tencent.wechat.zidl2.ZidlLibraryLoader;

/* loaded from: classes7.dex */
public class a extends ZidlBaseCaller {

    /* renamed from: b, reason: collision with root package name */
    public static final a f202667b = new a();

    /* renamed from: a, reason: collision with root package name */
    public final ZIDL_BN8fvwIZK f202668a;

    public a() {
        ZIDL_BN8fvwIZK zIDL_BN8fvwIZK = new ZIDL_BN8fvwIZK();
        this.f202668a = zIDL_BN8fvwIZK;
        this.zidlCreateName = "brand_service.BrandEcsReportMgr@Get";
        ZidlLibraryLoader.getInstance().loadLibrary("iam_feat_brand_service", "aff_biz");
        zIDL_BN8fvwIZK.ZIDL_BN8fvwIZC(this, this.zidlCreateName, this.zidlSvrIdentity);
    }

    public void a() {
        this.f202668a.ZIDL_E(this.nativeHandler);
    }

    public String b() {
        return this.f202668a.ZIDL_F(this.nativeHandler);
    }

    public void c(l1 l1Var, int i16) {
        this.f202668a.ZIDL_B(this.nativeHandler, l1Var.f203919d, i16);
    }

    public void d(l1 l1Var, int i16, String str) {
        this.f202668a.ZIDL_C(this.nativeHandler, l1Var.f203919d, i16, str);
    }

    public void e(com.tencent.wechat.mm.brand_service.w wVar) {
        this.f202668a.ZIDL_A(this.nativeHandler, wVar.toByteArrayOrNull());
    }
}
