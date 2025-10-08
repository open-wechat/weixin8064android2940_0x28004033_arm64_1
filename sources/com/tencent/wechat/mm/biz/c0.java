package com.tencent.wechat.mm.biz;

import com.tencent.wechat.zidl2.ZidlBaseCaller;
import com.tencent.wechat.zidl2.ZidlLibraryLoader;
import com.tencent.wechat.zidl2.ZidlUtil;

/* loaded from: classes12.dex */
public class c0 extends ZidlBaseCaller {

    /* renamed from: b */
    public static final c0 f203086b = new c0();

    /* renamed from: a */
    public final ZIDL_sfAZC2EoHK f203087a;

    public c0() {
        ZIDL_sfAZC2EoHK zIDL_sfAZC2EoHK = new ZIDL_sfAZC2EoHK();
        this.f203087a = zIDL_sfAZC2EoHK;
        this.zidlCreateName = "biz.AffBizNativeToCppManager@Get";
        ZidlLibraryLoader.getInstance().loadLibrary("aff_biz", "aff_biz");
        zIDL_sfAZC2EoHK.ZIDL_sfAZC2EoHC(this, this.zidlCreateName, this.zidlSvrIdentity);
    }

    public void A(x xVar) {
        this.f203087a.ZIDL_AV(this.nativeHandler, xVar);
    }

    public void B(int i16, String str, y yVar) {
        this.f203087a.ZIDL_MBV(this.nativeHandler, yVar, i16, str);
    }

    public void C(z zVar) {
        this.f203087a.ZIDL_DV(this.nativeHandler, zVar);
    }

    public void D() {
        this.f203087a.ZIDL_IB(this.nativeHandler);
    }

    public void E(int i16, a0 a0Var) {
        this.f203087a.ZIDL_NBV(this.nativeHandler, a0Var, i16);
    }

    public void F() {
        this.f203087a.ZIDL_SB(this.nativeHandler);
    }

    public void G(int i16, if5.l lVar, h hVar) {
        this.f203087a.ZIDL_OBV(this.nativeHandler, hVar, i16, lVar.toByteArrayOrNull());
    }

    public void H(boolean z16, b0 b0Var) {
        this.f203087a.ZIDL_OV(this.nativeHandler, b0Var, z16);
    }

    public void a(String str, i iVar) {
        this.f203087a.ZIDL_BV(this.nativeHandler, iVar, str);
    }

    public void b(String str, long j16, j jVar) {
        this.f203087a.ZIDL_VV(this.nativeHandler, jVar, str, j16);
    }

    public void c(String str, k kVar) {
        this.f203087a.ZIDL_RV(this.nativeHandler, kVar, str);
    }

    public void d(l lVar) {
        this.f203087a.ZIDL_CV(this.nativeHandler, lVar);
    }

    public int e() {
        return this.f203087a.ZIDL_DB(this.nativeHandler);
    }

    public String f() {
        return this.f203087a.ZIDL_Z(this.nativeHandler);
    }

    public h2 g() {
        return (h2) ZidlUtil.mmpbUnSerialize(h2.f203208h, this.f203087a.ZIDL_LB(this.nativeHandler));
    }

    public v0 h() {
        return (v0) ZidlUtil.mmpbUnSerialize(v0.L, this.f203087a.ZIDL_EB(this.nativeHandler));
    }

    public v0 i(long j16) {
        return (v0) ZidlUtil.mmpbUnSerialize(v0.L, this.f203087a.ZIDL_GB(this.nativeHandler, j16));
    }

    public boolean j() {
        return this.f203087a.ZIDL_FB(this.nativeHandler);
    }

    public w0 k(int i16) {
        return (w0) ZidlUtil.mmpbUnSerialize(w0.f203595h, this.f203087a.ZIDL_E(this.nativeHandler, i16));
    }

    public int l() {
        return this.f203087a.ZIDL_AB(this.nativeHandler);
    }

    public void m(int i16) {
        this.f203087a.ZIDL_X(this.nativeHandler, i16);
    }

    public void n(String str, String str2, int i16, if5.a aVar, m mVar) {
        this.f203087a.ZIDL_FV(this.nativeHandler, mVar, str, str2, i16, aVar.toByteArrayOrNull());
    }

    public void o(v0 v0Var, n nVar) {
        this.f203087a.ZIDL_PV(this.nativeHandler, nVar, v0Var.toByteArrayOrNull());
    }

    public void p(o oVar) {
        this.f203087a.ZIDL_IV(this.nativeHandler, oVar);
    }

    public void q(p pVar) {
        this.f203087a.ZIDL_HV(this.nativeHandler, pVar);
    }

    public void r(int i16, long j16, q qVar) {
        this.f203087a.ZIDL_MV(this.nativeHandler, qVar, i16, j16);
    }

    public void s(r rVar) {
        this.f203087a.ZIDL_NV(this.nativeHandler, rVar);
    }

    public void t(s sVar) {
        this.f203087a.ZIDL_KV(this.nativeHandler, sVar);
    }

    public void u(t tVar) {
        this.f203087a.ZIDL_JV(this.nativeHandler, tVar);
    }

    public void v(boolean z16, u uVar) {
        this.f203087a.ZIDL_KBV(this.nativeHandler, uVar, z16);
    }

    public void w(v vVar) {
        this.f203087a.ZIDL_LV(this.nativeHandler, vVar);
    }

    public void x() {
        this.f203087a.ZIDL_QB(this.nativeHandler);
    }

    public void y(String str, String str2, g gVar) {
        this.f203087a.ZIDL_PBV(this.nativeHandler, gVar, str, str2);
    }

    public void z(String str, w wVar) {
        this.f203087a.ZIDL_TV(this.nativeHandler, wVar, str);
    }
}
