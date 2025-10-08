package com.tencent.wechat.aff.emoticon;

import com.tencent.wechat.zidl2.ZidlBaseCaller;
import com.tencent.wechat.zidl2.ZidlLibraryLoader;

/* loaded from: classes14.dex */
public class e extends ZidlBaseCaller {
    public e(ZidlBaseCaller.ObjConstructorKey objConstructorKey, String str, String str2, long j16) {
        ZIDL_J6WrA01dRK zIDL_J6WrA01dRK = new ZIDL_J6WrA01dRK();
        this.zidlCreateName = str;
        this.zidlSvrIdentity = str2;
        this.refCntManagerHandler = j16;
        ZidlLibraryLoader.getInstance().loadLibrary("iam_feat_emoticon", "aff_biz");
        zIDL_J6WrA01dRK.ZIDL_J6WrA01dRC(this, this.zidlCreateName, this.zidlSvrIdentity, null);
    }

    @Override // com.tencent.wechat.zidl2.ZidlBaseCaller
    public void readyForLifeCycle() {
        d dVar = new d(this, this.nativeHandler);
        dVar.f202705c = this.nativeHandler;
        dVar.f202703a = this.zidlIdentity;
        dVar.f202704b = this.zidlSvrIdentity;
    }
}
