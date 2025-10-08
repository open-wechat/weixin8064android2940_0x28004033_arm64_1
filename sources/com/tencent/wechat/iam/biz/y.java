package com.tencent.wechat.iam.biz;

import com.tencent.wechat.mm.biz.y2;
import com.tencent.wechat.zidl2.ZidlBaseCaller;
import com.tencent.wechat.zidl2.ZidlLibraryLoader;

/* loaded from: classes9.dex */
public class y extends ZidlBaseCaller {

    /* renamed from: b, reason: collision with root package name */
    public static final y f203019b = new y();

    /* renamed from: a, reason: collision with root package name */
    public final ZIDL_XqmGHCCoK f203020a;

    public y() {
        ZIDL_XqmGHCCoK zIDL_XqmGHCCoK = new ZIDL_XqmGHCCoK();
        this.f203020a = zIDL_XqmGHCCoK;
        this.zidlCreateName = "biz.IamBizPersonalCenterRedDotManager@Get";
        ZidlLibraryLoader.getInstance().loadLibrary("iam_feat_biz", "aff_biz");
        zIDL_XqmGHCCoK.ZIDL_XqmGHCCoC(this, this.zidlCreateName, this.zidlSvrIdentity);
    }

    public void a(y2 y2Var, v vVar) {
        this.f203020a.ZIDL_AV(this.nativeHandler, vVar, y2Var.f203660d);
    }

    public void b(y2 y2Var, w wVar) {
        this.f203020a.ZIDL_GV(this.nativeHandler, wVar, y2Var.f203660d);
    }

    public void c(y2 y2Var, boolean z16) {
        this.f203020a.ZIDL_H(this.nativeHandler, y2Var.f203660d, z16);
    }

    public void d(String str, x xVar) {
        this.f203020a.f202989a.put(str, xVar);
    }

    public void e(String str) {
        this.f203020a.f202989a.remove(str);
    }

    public void f(String str, int i16) {
        this.f203020a.ZIDL_F(this.nativeHandler, str, i16);
    }

    public void g(boolean z16) {
        this.f203020a.ZIDL_E(this.nativeHandler, z16);
    }
}
