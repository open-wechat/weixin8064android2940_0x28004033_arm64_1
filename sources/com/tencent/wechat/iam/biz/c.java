package com.tencent.wechat.iam.biz;

import com.tencent.wechat.zidl2.ZidlBaseCaller;
import com.tencent.wechat.zidl2.ZidlLibraryLoader;

/* loaded from: classes9.dex */
public class c extends ZidlBaseCaller {

    /* renamed from: b, reason: collision with root package name */
    public static final c f202997b = new c();

    /* renamed from: a, reason: collision with root package name */
    public final ZIDL_azs2FiDaK f202998a;

    public c() {
        ZIDL_azs2FiDaK zIDL_azs2FiDaK = new ZIDL_azs2FiDaK();
        this.f202998a = zIDL_azs2FiDaK;
        this.zidlCreateName = "biz.IamBizAudioRecommendManager@Get";
        ZidlLibraryLoader.getInstance().loadLibrary("iam_feat_biz", "aff_biz");
        zIDL_azs2FiDaK.ZIDL_azs2FiDaC(this, this.zidlCreateName, this.zidlSvrIdentity);
    }

    public void a() {
        this.f202998a.ZIDL_A(this.nativeHandler);
    }
}
