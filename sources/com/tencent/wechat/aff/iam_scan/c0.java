package com.tencent.wechat.aff.iam_scan;

import com.tencent.wechat.zidl2.ZidlBaseCaller;
import com.tencent.wechat.zidl2.ZidlLibraryLoader;

/* loaded from: classes13.dex */
public class c0 extends ZidlBaseCaller {

    /* renamed from: b, reason: collision with root package name */
    public static final c0 f202784b = new c0();

    /* renamed from: a, reason: collision with root package name */
    public final ZIDL_RhOmjyIdK f202785a;

    public c0() {
        ZIDL_RhOmjyIdK zIDL_RhOmjyIdK = new ZIDL_RhOmjyIdK();
        this.f202785a = zIDL_RhOmjyIdK;
        this.zidlCreateName = "scan.ScanKeyActionReportManager@Get";
        ZidlLibraryLoader.getInstance().loadLibrary("iam_feat_scan", "aff_biz");
        zIDL_RhOmjyIdK.ZIDL_RhOmjyIdC(this, this.zidlCreateName, this.zidlSvrIdentity);
    }

    public void a(String str, int i16, b0 b0Var) {
        this.f202785a.ZIDL_AV(this.nativeHandler, b0Var, str, i16);
    }
}
