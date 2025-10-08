package com.tencent.mm.plugin.vqm;

import com.tencent.wechat.zidl2.ZidlBaseCaller;
import com.tencent.wechat.zidl2.ZidlLibraryLoader;

/* loaded from: classes14.dex */
public class b extends ZidlBaseCaller {

    /* renamed from: b, reason: collision with root package name */
    public static final b f167309b = new b();

    /* renamed from: a, reason: collision with root package name */
    public final ZIDL_qbXqC2cfFK f167310a;

    public b() {
        ZIDL_qbXqC2cfFK zIDL_qbXqC2cfFK = new ZIDL_qbXqC2cfFK();
        this.f167310a = zIDL_qbXqC2cfFK;
        this.zidlCreateName = "vqm.VQMConfAPI@Get";
        ZidlLibraryLoader.getInstance().loadLibrary("iam_feat_vqm", "aff_biz");
        zIDL_qbXqC2cfFK.ZIDL_qbXqC2cfFC(this, this.zidlCreateName, this.zidlSvrIdentity);
    }

    public boolean a() {
        return this.f167310a.ZIDL_A(this.nativeHandler);
    }
}
