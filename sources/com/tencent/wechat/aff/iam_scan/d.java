package com.tencent.wechat.aff.iam_scan;

import com.tencent.wechat.zidl2.ZidlBaseCaller;
import com.tencent.wechat.zidl2.ZidlLibraryLoader;
import com.tencent.wechat.zidl2.ZidlUtil;

/* loaded from: classes13.dex */
public class d extends ZidlBaseCaller {

    /* renamed from: b, reason: collision with root package name */
    public static final d f202786b = new d();

    /* renamed from: a, reason: collision with root package name */
    public final ZIDL_nneo_QSmK f202787a;

    public d() {
        ZIDL_nneo_QSmK zIDL_nneo_QSmK = new ZIDL_nneo_QSmK();
        this.f202787a = zIDL_nneo_QSmK;
        this.zidlCreateName = "scan.AffQBarManager@Get";
        ZidlLibraryLoader.getInstance().loadLibrary("iam_feat_scan", "aff_biz");
        zIDL_nneo_QSmK.ZIDL_nneo_QSmC(this, this.zidlCreateName, this.zidlSvrIdentity);
    }

    public b a() {
        return (b) ZidlUtil.jniToJavaObj2(this.f202787a.ZIDL_A(this.nativeHandler), new d$$a());
    }
}
