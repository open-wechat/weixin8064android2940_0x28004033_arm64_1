package com.tencent.mm.plugin.vqm;

import com.tencent.wechat.zidl2.ZidlBaseCaller;
import com.tencent.wechat.zidl2.ZidlLibraryLoader;

/* loaded from: classes14.dex */
public class f extends ZidlBaseCaller {
    public f(g gVar) {
        ZIDL_dPmnyryCK zIDL_dPmnyryCK = new ZIDL_dPmnyryCK();
        this.zidlCreateName = "vqm.VQMObserver@Attach";
        ZidlLibraryLoader.getInstance().loadLibrary("iam_feat_vqm", "aff_biz");
        zIDL_dPmnyryCK.ZIDL_dPmnyryCC(this, this.zidlCreateName, this.zidlSvrIdentity, gVar);
    }

    @Override // com.tencent.wechat.zidl2.ZidlBaseCaller
    public void readyForLifeCycle() {
        e eVar = new e(this, this.nativeHandler);
        eVar.f167321c = this.nativeHandler;
        eVar.f167319a = this.zidlIdentity;
        eVar.f167320b = this.zidlSvrIdentity;
    }
}
