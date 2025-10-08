package com.tencent.wechat.aff.star;

import com.tencent.wechat.zidl2.ZidlBaseCaller;
import com.tencent.wechat.zidl2.ZidlLibraryLoader;

/* loaded from: classes9.dex */
public class e extends ZidlBaseCaller {

    /* renamed from: b, reason: collision with root package name */
    public static final e f202967b = new e();

    /* renamed from: a, reason: collision with root package name */
    public final ZIDL_C2K0tzJXdK f202968a;

    public e() {
        ZIDL_C2K0tzJXdK zIDL_C2K0tzJXdK = new ZIDL_C2K0tzJXdK();
        this.f202968a = zIDL_C2K0tzJXdK;
        this.zidlCreateName = "star.AffStarManager@Get";
        ZidlLibraryLoader.getInstance().loadLibrary("iam_feat_star_api", "aff_biz");
        zIDL_C2K0tzJXdK.ZIDL_C2K0tzJXdC(this, this.zidlCreateName, this.zidlSvrIdentity);
    }

    public boolean a() {
        return this.f202968a.ZIDL_A(this.nativeHandler);
    }

    public void b(boolean z16) {
        this.f202968a.ZIDL_B(this.nativeHandler, z16);
    }
}
