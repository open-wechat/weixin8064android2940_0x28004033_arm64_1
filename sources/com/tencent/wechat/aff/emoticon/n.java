package com.tencent.wechat.aff.emoticon;

import com.tencent.wechat.zidl2.ZidlBaseCaller;
import com.tencent.wechat.zidl2.ZidlLibraryLoader;

/* loaded from: classes9.dex */
public class n extends ZidlBaseCaller {

    /* renamed from: b, reason: collision with root package name */
    public static final n f202721b = new n();

    /* renamed from: a, reason: collision with root package name */
    public final ZIDL_J6WrC23whK f202722a;

    public n() {
        ZIDL_J6WrC23whK zIDL_J6WrC23whK = new ZIDL_J6WrC23whK();
        this.f202722a = zIDL_J6WrC23whK;
        this.zidlCreateName = "emoticon.EmoticonDesignerPortfolioPackDataSource@Get";
        ZidlLibraryLoader.getInstance().loadLibrary("iam_feat_emoticon", "aff_biz");
        zIDL_J6WrC23whK.ZIDL_J6WrC23whC(this, this.zidlCreateName, this.zidlSvrIdentity);
    }
}
