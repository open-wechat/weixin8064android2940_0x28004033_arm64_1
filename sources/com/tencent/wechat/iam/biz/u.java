package com.tencent.wechat.iam.biz;

import com.tencent.wechat.zidl2.ZidlBaseCaller;
import com.tencent.wechat.zidl2.ZidlLibraryLoader;

/* loaded from: classes8.dex */
public class u extends ZidlBaseCaller {

    /* renamed from: b */
    public static final u f203017b = new u();

    /* renamed from: a */
    public final ZIDL_XqmGB1Os3K f203018a;

    public u() {
        ZIDL_XqmGB1Os3K zIDL_XqmGB1Os3K = new ZIDL_XqmGB1Os3K();
        this.f203018a = zIDL_XqmGB1Os3K;
        this.zidlCreateName = "biz.IamBizPersonalCenterManager@Get";
        ZidlLibraryLoader.getInstance().loadLibrary("iam_feat_biz", "aff_biz");
        zIDL_XqmGB1Os3K.ZIDL_XqmGB1Os3C(this, this.zidlCreateName, this.zidlSvrIdentity);
    }

    public void a(boolean z16, q qVar) {
        this.f203018a.ZIDL_AV(this.nativeHandler, qVar, z16);
    }

    public void b(r rVar) {
        this.f203018a.ZIDL_IV(this.nativeHandler, rVar);
    }

    public String c() {
        return this.f203018a.ZIDL_C(this.nativeHandler);
    }

    public void d(s sVar) {
        this.f203018a.ZIDL_DV(this.nativeHandler, sVar);
    }

    public void e(byte[] bArr) {
        this.f203018a.ZIDL_J(this.nativeHandler, bArr);
    }

    public void f(String str, p pVar) {
        this.f203018a.f202985a.put(str, pVar);
    }

    public void g(String str, t tVar) {
        this.f203018a.f202986b.put(str, tVar);
    }

    public void h() {
        this.f203018a.ZIDL_H(this.nativeHandler);
    }
}
