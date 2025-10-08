package com.tencent.wechat.mm.brand_service;

import com.tencent.wechat.zidl2.ZidlBaseCaller;
import com.tencent.wechat.zidl2.ZidlLibraryLoader;
import com.tencent.wechat.zidl2.ZidlUtil;

/* loaded from: classes12.dex */
public class b extends ZidlBaseCaller {

    /* renamed from: b, reason: collision with root package name */
    public static final b f203698b = new b();

    /* renamed from: a, reason: collision with root package name */
    public final ZIDL_q1bTF5JNVK f203699a;

    public b() {
        ZIDL_q1bTF5JNVK zIDL_q1bTF5JNVK = new ZIDL_q1bTF5JNVK();
        this.f203699a = zIDL_q1bTF5JNVK;
        this.zidlCreateName = "brand_service.AffBrandServiceRedDotManager@Get";
        ZidlLibraryLoader.getInstance().loadLibrary("iam_feat_brand_service", "aff_biz");
        zIDL_q1bTF5JNVK.ZIDL_q1bTF5JNVC(this, this.zidlCreateName, this.zidlSvrIdentity);
    }

    public g a() {
        return (g) ZidlUtil.mmpbUnSerialize(g.f203778r, this.f203699a.ZIDL_A(this.nativeHandler));
    }
}
