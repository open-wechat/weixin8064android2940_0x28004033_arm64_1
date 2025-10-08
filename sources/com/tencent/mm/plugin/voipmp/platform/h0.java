package com.tencent.mm.plugin.voipmp.platform;

import com.tencent.wechat.zidl2.ZidlBaseCaller;
import com.tencent.wechat.zidl2.ZidlLibraryLoader;

/* loaded from: classes13.dex */
public class h0 extends ZidlBaseCaller {
    public h0(j0 j0Var) {
        ZIDL_ibmKH7hbMK zIDL_ibmKH7hbMK = new ZIDL_ibmKH7hbMK();
        this.zidlCreateName = "voipmp.VoipmpCoreUIController@Attach";
        ZidlLibraryLoader.getInstance().loadLibrary("iam_feat_voipmp", "aff_biz");
        zIDL_ibmKH7hbMK.ZIDL_ibmKH7hbMC(this, this.zidlCreateName, this.zidlSvrIdentity, j0Var);
    }

    @Override // com.tencent.wechat.zidl2.ZidlBaseCaller
    public void readyForLifeCycle() {
        g0 g0Var = new g0(this, this.nativeHandler);
        g0Var.f167276c = this.nativeHandler;
        g0Var.f167274a = this.zidlIdentity;
        g0Var.f167275b = this.zidlSvrIdentity;
    }

    public h0(ZidlBaseCaller.ObjConstructorKey objConstructorKey, String str, String str2, long j16) {
        ZIDL_ibmKH7hbMK zIDL_ibmKH7hbMK = new ZIDL_ibmKH7hbMK();
        this.zidlCreateName = str;
        this.zidlSvrIdentity = str2;
        this.refCntManagerHandler = j16;
        ZidlLibraryLoader.getInstance().loadLibrary("iam_feat_voipmp", "aff_biz");
        zIDL_ibmKH7hbMK.ZIDL_ibmKH7hbMC(this, this.zidlCreateName, this.zidlSvrIdentity, null);
    }
}
