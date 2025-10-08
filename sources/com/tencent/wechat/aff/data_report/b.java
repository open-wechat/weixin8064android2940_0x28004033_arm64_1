package com.tencent.wechat.aff.data_report;

import com.tencent.wechat.zidl2.ZidlBaseCaller;
import com.tencent.wechat.zidl2.ZidlLibraryLoader;

/* loaded from: classes9.dex */
public class b extends ZidlBaseCaller {

    /* renamed from: b, reason: collision with root package name */
    public static final b f202680b = new b();

    /* renamed from: a, reason: collision with root package name */
    public final ZIDL_s80O_egZK f202681a;

    public b() {
        ZIDL_s80O_egZK zIDL_s80O_egZK = new ZIDL_s80O_egZK();
        this.f202681a = zIDL_s80O_egZK;
        this.zidlCreateName = "global_finder_report.FinderDataReportManager@Get";
        ZidlLibraryLoader.getInstance().loadLibrary("iam_feat_data_report", "aff_biz");
        zIDL_s80O_egZK.ZIDL_s80O_egZC(this, this.zidlCreateName, this.zidlSvrIdentity);
    }

    public void a(c cVar, c cVar2, boolean z16) {
        this.f202681a.ZIDL_C(this.nativeHandler, cVar.toByteArrayOrNull(), cVar2.toByteArrayOrNull(), z16);
    }

    public void b(c cVar) {
        this.f202681a.ZIDL_F(this.nativeHandler, cVar.toByteArrayOrNull());
    }

    public void c(c cVar) {
        this.f202681a.ZIDL_G(this.nativeHandler, cVar.toByteArrayOrNull());
    }

    public void d(c cVar) {
        this.f202681a.ZIDL_D(this.nativeHandler, cVar.toByteArrayOrNull());
    }

    public void e(c cVar) {
        this.f202681a.ZIDL_E(this.nativeHandler, cVar.toByteArrayOrNull());
    }

    public void f(c cVar) {
        this.f202681a.ZIDL_B(this.nativeHandler, cVar.toByteArrayOrNull());
    }

    public void g(c cVar) {
        this.f202681a.ZIDL_A(this.nativeHandler, cVar.toByteArrayOrNull());
    }
}
