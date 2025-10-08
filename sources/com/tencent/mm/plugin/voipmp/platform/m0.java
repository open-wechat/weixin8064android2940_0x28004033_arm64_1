package com.tencent.mm.plugin.voipmp.platform;

import com.tencent.wechat.zidl2.ZidlBaseCaller;
import com.tencent.wechat.zidl2.ZidlLibraryLoader;

/* loaded from: classes13.dex */
public class m0 extends ZidlBaseCaller {

    /* renamed from: b, reason: collision with root package name */
    public static final m0 f167281b = new m0();

    /* renamed from: a, reason: collision with root package name */
    public final ZIDL_XwAjBIoHK f167282a;

    public m0() {
        ZIDL_XwAjBIoHK zIDL_XwAjBIoHK = new ZIDL_XwAjBIoHK();
        this.f167282a = zIDL_XwAjBIoHK;
        this.zidlCreateName = "voipmp.VoipmpFlutterUIService@Get";
        ZidlLibraryLoader.getInstance().loadLibrary("iam_feat_voipmp", "aff_biz");
        zIDL_XwAjBIoHK.ZIDL_XwAjBIoHC(this, this.zidlCreateName, this.zidlSvrIdentity);
    }

    public void a(de4.v vVar, l0 l0Var) {
        this.f167282a.ZIDL_AV(this.nativeHandler, l0Var, vVar.f210775d);
    }
}
