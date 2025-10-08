package com.tencent.wechat.aff.star;

import com.tencent.wechat.zidl2.ZidlBaseCaller;
import com.tencent.wechat.zidl2.ZidlLibraryLoader;
import gf5.w70;

/* loaded from: classes9.dex */
public class g extends ZidlBaseCaller {

    /* renamed from: b, reason: collision with root package name */
    public static final g f202969b = new g();

    /* renamed from: a, reason: collision with root package name */
    public final ZIDL_xmiCdvhZK f202970a;

    public g() {
        ZIDL_xmiCdvhZK zIDL_xmiCdvhZK = new ZIDL_xmiCdvhZK();
        this.f202970a = zIDL_xmiCdvhZK;
        this.zidlCreateName = "star.AffStarOptManager@Get";
        ZidlLibraryLoader.getInstance().loadLibrary("iam_feat_star", "aff_biz");
        zIDL_xmiCdvhZK.ZIDL_xmiCdvhZC(this, this.zidlCreateName, this.zidlSvrIdentity);
    }

    public void a(w70 w70Var, f fVar) {
        this.f202970a.ZIDL_AV(this.nativeHandler, fVar, w70Var.toByteArrayOrNull());
    }
}
