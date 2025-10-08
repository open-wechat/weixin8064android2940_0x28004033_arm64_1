package com.tencent.wechat.mm.brand_service;

import com.tencent.wechat.zidl2.ZidlBaseCaller;
import com.tencent.wechat.zidl2.ZidlLibraryLoader;
import com.tencent.wechat.zidl2.ZidlUtil;

/* loaded from: classes12.dex */
public class e0 extends ZidlBaseCaller {

    /* renamed from: b */
    public static final e0 f203742b = new e0();

    /* renamed from: a */
    public final ZIDL_q1bTCHfwK f203743a;

    public e0() {
        ZIDL_q1bTCHfwK zIDL_q1bTCHfwK = new ZIDL_q1bTCHfwK();
        this.f203743a = zIDL_q1bTCHfwK;
        this.zidlCreateName = "brand_service.BrandServiceNotiManagerBridge@Get";
        ZidlLibraryLoader.getInstance().loadLibrary("iam_feat_brand_service", "aff_biz");
        zIDL_q1bTCHfwK.ZIDL_q1bTCHfwC(this, this.zidlCreateName, this.zidlSvrIdentity);
    }

    public boolean a(long j16) {
        return this.f203743a.ZIDL_L(this.nativeHandler, j16);
    }

    public h b(long j16) {
        return (h) ZidlUtil.mmpbUnSerialize(h.I, this.f203743a.ZIDL_D(this.nativeHandler, j16));
    }

    public i c(long j16, int i16) {
        return (i) ZidlUtil.mmpbUnSerialize(i.f203824h, this.f203743a.ZIDL_B(this.nativeHandler, j16, i16));
    }

    public long d() {
        return this.f203743a.ZIDL_E(this.nativeHandler);
    }

    public long e() {
        return this.f203743a.ZIDL_F(this.nativeHandler);
    }

    public void f(h hVar, a0 a0Var) {
        this.f203743a.ZIDL_AV(this.nativeHandler, a0Var, hVar.toByteArrayOrNull());
    }

    public void g(long j16, d0 d0Var) {
        this.f203743a.ZIDL_HV(this.nativeHandler, d0Var, j16);
    }

    public void h(String str, y yVar) {
        this.f203743a.f203692d.put(str, yVar);
    }

    public void i(String str, z zVar) {
        this.f203743a.f203691c.put(str, zVar);
    }

    public void j(String str, b0 b0Var) {
        this.f203743a.f203690b.put(str, b0Var);
    }

    public void k(String str, c0 c0Var) {
        this.f203743a.f203689a.put(str, c0Var);
    }
}
