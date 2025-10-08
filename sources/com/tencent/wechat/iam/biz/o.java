package com.tencent.wechat.iam.biz;

import com.tencent.wechat.zidl2.ZidlBaseCaller;
import com.tencent.wechat.zidl2.ZidlLibraryLoader;

/* loaded from: classes9.dex */
public class o extends ZidlBaseCaller {

    /* renamed from: b */
    public static final o f203015b = new o();

    /* renamed from: a */
    public final ZIDL_idvlmtlKK f203016a;

    public o() {
        ZIDL_idvlmtlKK zIDL_idvlmtlKK = new ZIDL_idvlmtlKK();
        this.f203016a = zIDL_idvlmtlKK;
        this.zidlCreateName = "biz.IamBizInteractiveNativeToCppManager@Get";
        ZidlLibraryLoader.getInstance().loadLibrary("iam_feat_biz", "aff_biz");
        zIDL_idvlmtlKK.ZIDL_idvlmtlKC(this, this.zidlCreateName, this.zidlSvrIdentity);
    }

    public void a(String str, int i16, h hVar) {
        this.f203016a.ZIDL_FV(this.nativeHandler, hVar, str, i16);
    }

    public void b(int i16, String str, i iVar) {
        this.f203016a.ZIDL_AV(this.nativeHandler, iVar, i16, str);
    }

    public void c(j jVar) {
        this.f203016a.ZIDL_CV(this.nativeHandler, jVar);
    }

    public void d(n nVar) {
        this.f203016a.ZIDL_HV(this.nativeHandler, nVar);
    }

    public void e(String str, k kVar) {
        this.f203016a.ZIDL_EV(this.nativeHandler, kVar, str);
    }

    public void f(String str, int i16, int i17, String str2, m mVar) {
        this.f203016a.ZIDL_GV(this.nativeHandler, mVar, str, i16, i17, str2);
    }

    public void g(String str, l lVar) {
        this.f203016a.f202991a.put(str, lVar);
    }

    public void h(String str) {
        this.f203016a.f202991a.remove(str);
    }
}
