package com.tencent.mm.plugin.voipmp.platform;

import com.tencent.wechat.zidl2.ZidlBaseCaller;
import com.tencent.wechat.zidl2.ZidlLibraryLoader;

/* loaded from: classes13.dex */
public class e extends ZidlBaseCaller {

    /* renamed from: b, reason: collision with root package name */
    public static final e f167270b = new e();

    /* renamed from: a, reason: collision with root package name */
    public final ZIDL_dKaZdiUVK f167271a;

    public e() {
        ZIDL_dKaZdiUVK zIDL_dKaZdiUVK = new ZIDL_dKaZdiUVK();
        this.f167271a = zIDL_dKaZdiUVK;
        this.zidlCreateName = "voipmp.VoIPMPSystemAuthAPI@Get";
        ZidlLibraryLoader.getInstance().loadLibrary("iam_feat_voipmp", "aff_biz");
        zIDL_dKaZdiUVK.ZIDL_dKaZdiUVC(this, this.zidlCreateName, this.zidlSvrIdentity);
    }

    public void a(de4.x xVar, d dVar) {
        this.f167271a.ZIDL_AV(this.nativeHandler, dVar, xVar.f210785d);
    }
}
