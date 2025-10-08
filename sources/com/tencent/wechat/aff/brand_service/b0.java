package com.tencent.wechat.aff.brand_service;

import com.tencent.wechat.zidl2.ZidlBaseCaller;
import com.tencent.wechat.zidl2.ZidlLibraryLoader;

/* loaded from: classes12.dex */
public class b0 extends ZidlBaseCaller {

    /* renamed from: b, reason: collision with root package name */
    public static final b0 f202669b = new b0();

    /* renamed from: a, reason: collision with root package name */
    public final ZIDL_eRuvSxNiK f202670a;

    public b0() {
        ZIDL_eRuvSxNiK zIDL_eRuvSxNiK = new ZIDL_eRuvSxNiK();
        this.f202670a = zIDL_eRuvSxNiK;
        this.zidlCreateName = "brand_service.BrandServiceNativeNotifyBridge@Get";
        ZidlLibraryLoader.getInstance().loadLibrary("iam_feat_brand_service", "aff_biz");
        zIDL_eRuvSxNiK.ZIDL_eRuvSxNiC(this, this.zidlCreateName, this.zidlSvrIdentity);
    }

    public void a(String str, v vVar) {
        this.f202670a.f202661a.put(str, vVar);
    }

    public void b(String str, w wVar) {
        this.f202670a.f202666f.put(str, wVar);
    }

    public void c(String str, x xVar) {
        this.f202670a.f202665e.put(str, xVar);
    }

    public void d(String str, y yVar) {
        this.f202670a.f202663c.put(str, yVar);
    }

    public void e(String str, z zVar) {
        this.f202670a.f202662b.put(str, zVar);
    }

    public void f(String str, a0 a0Var) {
        this.f202670a.f202664d.put(str, a0Var);
    }
}
