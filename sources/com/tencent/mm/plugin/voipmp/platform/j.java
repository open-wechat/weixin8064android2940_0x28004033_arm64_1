package com.tencent.mm.plugin.voipmp.platform;

import com.tencent.wechat.zidl2.ZidlBaseCaller;
import com.tencent.wechat.zidl2.ZidlLibraryLoader;

/* loaded from: classes13.dex */
public class j extends ZidlBaseCaller {
    public j(l lVar) {
        ZIDL_DVO6HrxwK zIDL_DVO6HrxwK = new ZIDL_DVO6HrxwK();
        this.zidlCreateName = "voipmp.VoipmpCoreNativeController@Attach";
        ZidlLibraryLoader.getInstance().loadLibrary("iam_feat_voipmp", "aff_biz");
        zIDL_DVO6HrxwK.ZIDL_DVO6HrxwC(this, this.zidlCreateName, this.zidlSvrIdentity, lVar);
    }

    @Override // com.tencent.wechat.zidl2.ZidlBaseCaller
    public void readyForLifeCycle() {
        i iVar = new i(this, this.nativeHandler);
        iVar.f167279c = this.nativeHandler;
        iVar.f167277a = this.zidlIdentity;
        iVar.f167278b = this.zidlSvrIdentity;
    }
}
