package com.tencent.mm.plugin.voipmp.platform;

import com.tencent.wechat.zidl2.ZidlBaseCaller;
import com.tencent.wechat.zidl2.ZidlLibraryLoader;

/* loaded from: classes13.dex */
public class c extends ZidlBaseCaller {

    /* renamed from: b, reason: collision with root package name */
    public static final c f167268b = new c();

    /* renamed from: a, reason: collision with root package name */
    public final ZIDL_OJonAzsFK f167269a;

    public c() {
        ZIDL_OJonAzsFK zIDL_OJonAzsFK = new ZIDL_OJonAzsFK();
        this.f167269a = zIDL_OJonAzsFK;
        this.zidlCreateName = "voipmp.VoIPMPIlinkSDKStatAPI@Get";
        ZidlLibraryLoader.getInstance().loadLibrary("iam_feat_voipmp", "aff_biz");
        zIDL_OJonAzsFK.ZIDL_OJonAzsFC(this, this.zidlCreateName, this.zidlSvrIdentity);
    }

    public void a(de4.m mVar, de4.l lVar) {
        this.f167269a.ZIDL_B(this.nativeHandler, mVar.f210713d, lVar.toByteArrayOrNull());
    }

    public void launch() {
        this.f167269a.ZIDL_A(this.nativeHandler);
    }
}
