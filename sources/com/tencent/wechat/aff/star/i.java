package com.tencent.wechat.aff.star;

import com.tencent.wechat.zidl2.ZidlBaseCaller;
import com.tencent.wechat.zidl2.ZidlLibraryLoader;

/* loaded from: classes9.dex */
public class i extends ZidlBaseCaller {

    /* renamed from: b, reason: collision with root package name */
    public static final i f202971b = new i();

    /* renamed from: a, reason: collision with root package name */
    public final ZIDL_xmiC_E9_K f202972a;

    public i() {
        ZIDL_xmiC_E9_K zIDL_xmiC_E9_K = new ZIDL_xmiC_E9_K();
        this.f202972a = zIDL_xmiC_E9_K;
        this.zidlCreateName = "star.AffStarSyncManager@Get";
        ZidlLibraryLoader.getInstance().loadLibrary("iam_feat_star", "aff_biz");
        zIDL_xmiC_E9_K.ZIDL_xmiC_E9_C(this, this.zidlCreateName, this.zidlSvrIdentity);
    }

    public void a() {
        this.f202972a.ZIDL_A(this.nativeHandler);
    }
}
