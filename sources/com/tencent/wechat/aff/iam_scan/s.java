package com.tencent.wechat.aff.iam_scan;

import com.tencent.wechat.zidl2.ZidlBaseCaller;
import com.tencent.wechat.zidl2.ZidlLibraryLoader;

/* loaded from: classes13.dex */
public class s extends ZidlBaseCaller {
    public s(t tVar) {
        ZIDL__CzVbChcK zIDL__CzVbChcK = new ZIDL__CzVbChcK();
        this.zidlCreateName = "scan.ScanDecodeCallback@Attach";
        ZidlLibraryLoader.getInstance().loadLibrary("iam_feat_scan", "aff_biz");
        zIDL__CzVbChcK.ZIDL__CzVbChcC(this, this.zidlCreateName, this.zidlSvrIdentity, tVar);
    }

    @Override // com.tencent.wechat.zidl2.ZidlBaseCaller
    public void readyForLifeCycle() {
        r rVar = new r(this, this.nativeHandler);
        rVar.f202923c = this.nativeHandler;
        rVar.f202921a = this.zidlIdentity;
        rVar.f202922b = this.zidlSvrIdentity;
    }
}
