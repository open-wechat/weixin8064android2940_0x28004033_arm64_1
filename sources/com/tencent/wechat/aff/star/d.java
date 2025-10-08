package com.tencent.wechat.aff.star;

import com.tencent.wechat.zidl2.ZidlBaseCaller;
import com.tencent.wechat.zidl2.ZidlLibraryLoader;
import com.tencent.wechat.zidl2.ZidlUtil;
import gf5.dw;

/* loaded from: classes9.dex */
public class d extends ZidlBaseCaller {

    /* renamed from: b */
    public static final d f202965b = new d();

    /* renamed from: a */
    public final ZIDL_xmiCPWJ3K f202966a;

    public d() {
        ZIDL_xmiCPWJ3K zIDL_xmiCPWJ3K = new ZIDL_xmiCPWJ3K();
        this.f202966a = zIDL_xmiCPWJ3K;
        this.zidlCreateName = "star.AffStarDataManager@Get";
        ZidlLibraryLoader.getInstance().loadLibrary("iam_feat_star", "aff_biz");
        zIDL_xmiCPWJ3K.ZIDL_xmiCPWJ3C(this, this.zidlCreateName, this.zidlSvrIdentity);
    }

    public void a(String str, int i16, a aVar) {
        this.f202966a.ZIDL_DV(this.nativeHandler, aVar, str, i16);
    }

    public void b(long j16, b bVar) {
        this.f202966a.ZIDL_FV(this.nativeHandler, bVar, j16);
    }

    public dw c(String str, int i16) {
        return (dw) ZidlUtil.mmpbUnSerialize(dw.f239420g, this.f202966a.ZIDL_E(this.nativeHandler, str, i16));
    }

    public boolean d() {
        return this.f202966a.ZIDL_G(this.nativeHandler);
    }

    public boolean e(String str) {
        return this.f202966a.ZIDL_A(this.nativeHandler, str);
    }

    public void f(dw dwVar, c cVar) {
        this.f202966a.ZIDL_BV(this.nativeHandler, cVar, dwVar.toByteArrayOrNull());
    }
}
