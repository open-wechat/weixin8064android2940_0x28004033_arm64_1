package com.tencent.wechat.aff.brand_service;

import com.tencent.wechat.mm.brand_service.j1;
import com.tencent.wechat.zidl2.ZidlBaseCaller;
import com.tencent.wechat.zidl2.ZidlLibraryLoader;
import com.tencent.wechat.zidl2.ZidlUtil;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public class u extends ZidlBaseCaller {

    /* renamed from: b */
    public static final u f202671b = new u();

    /* renamed from: a */
    public final ZIDL_eRuvB8TjK f202672a;

    public u() {
        ZIDL_eRuvB8TjK zIDL_eRuvB8TjK = new ZIDL_eRuvB8TjK();
        this.f202672a = zIDL_eRuvB8TjK;
        this.zidlCreateName = "brand_service.BrandServiceManagerBridge@Get";
        ZidlLibraryLoader.getInstance().loadLibrary("iam_feat_brand_service", "aff_biz");
        zIDL_eRuvB8TjK.ZIDL_eRuvB8TjC(this, this.zidlCreateName, this.zidlSvrIdentity);
    }

    public void a() {
        this.f202672a.ZIDL_W(this.nativeHandler);
    }

    public void b(b bVar) {
        this.f202672a.ZIDL_EV(this.nativeHandler, bVar);
    }

    public void c(String str, long j16, c cVar) {
        this.f202672a.ZIDL_PV(this.nativeHandler, cVar, str, j16);
    }

    public void d(String str, d dVar) {
        this.f202672a.ZIDL_OV(this.nativeHandler, dVar, str);
    }

    public void e(e eVar) {
        this.f202672a.ZIDL_NBV(this.nativeHandler, eVar);
    }

    public void f(String str, String str2, int i16, com.tencent.wechat.mm.brand_service.d dVar, f fVar) {
        this.f202672a.ZIDL_FV(this.nativeHandler, fVar, str, str2, i16, dVar.toByteArrayOrNull());
    }

    public void g(com.tencent.wechat.mm.brand_service.h hVar, g gVar) {
        this.f202672a.ZIDL_MV(this.nativeHandler, gVar, hVar.toByteArrayOrNull());
    }

    public boolean h() {
        return this.f202672a.ZIDL_B(this.nativeHandler);
    }

    public void i(long j16, h hVar) {
        this.f202672a.ZIDL_PBV(this.nativeHandler, hVar, j16);
    }

    public void j(i iVar) {
        this.f202672a.ZIDL_IV(this.nativeHandler, iVar);
    }

    public void k(int i16, long j16, j jVar) {
        this.f202672a.ZIDL_JV(this.nativeHandler, jVar, i16, j16);
    }

    public void l(k kVar) {
        this.f202672a.ZIDL_KV(this.nativeHandler, kVar);
    }

    public void m(l lVar) {
        this.f202672a.ZIDL_TBV(this.nativeHandler, lVar);
    }

    public void n() {
        this.f202672a.ZIDL_IB(this.nativeHandler);
    }

    public void o(String str, String str2, m mVar) {
        this.f202672a.ZIDL_EBV(this.nativeHandler, mVar, str, str2);
    }

    public void p(long j16, n nVar) {
        this.f202672a.ZIDL_OBV(this.nativeHandler, nVar, j16);
    }

    public void q(p pVar) {
        this.f202672a.ZIDL_TV(this.nativeHandler, pVar);
    }

    public void r(int i16, int i17, ArrayList arrayList, j1 j1Var, q qVar) {
        this.f202672a.ZIDL_UV(this.nativeHandler, qVar, i16, i17, ZidlUtil.stringListToArray(arrayList), j1Var.toByteArrayOrNull());
    }

    public void s() {
        this.f202672a.ZIDL_KB(this.nativeHandler);
    }

    public void t(boolean z16, r rVar) {
        this.f202672a.ZIDL_LV(this.nativeHandler, rVar, z16);
    }

    public void u(String str, o oVar) {
        this.f202672a.f202656a.put(str, oVar);
    }

    public void v(com.tencent.wechat.mm.brand_service.d dVar, s sVar) {
        this.f202672a.ZIDL_GV(this.nativeHandler, sVar, dVar.toByteArrayOrNull());
    }

    public void w(long j16, long j17, t tVar) {
        this.f202672a.ZIDL_DV(this.nativeHandler, tVar, j16, j17);
    }
}
