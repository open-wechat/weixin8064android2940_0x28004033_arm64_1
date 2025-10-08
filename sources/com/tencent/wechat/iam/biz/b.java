package com.tencent.wechat.iam.biz;

import com.tencent.wechat.zidl2.ZidlBaseCaller;
import com.tencent.wechat.zidl2.ZidlLibraryLoader;

/* loaded from: classes9.dex */
public class b extends ZidlBaseCaller {
    public b(ZidlBaseCaller.ObjConstructorKey objConstructorKey, String str, String str2, long j16) {
        ZIDL_MvRZB14SLK zIDL_MvRZB14SLK = new ZIDL_MvRZB14SLK();
        this.zidlCreateName = str;
        this.zidlSvrIdentity = str2;
        this.refCntManagerHandler = j16;
        ZidlLibraryLoader.getInstance().loadLibrary("iam_feat_biz", "aff_biz");
        zIDL_MvRZB14SLK.ZIDL_MvRZB14SLC(this, this.zidlCreateName, this.zidlSvrIdentity, null);
    }

    @Override // com.tencent.wechat.zidl2.ZidlBaseCaller
    public void readyForLifeCycle() {
        a aVar = new a(this, this.nativeHandler);
        aVar.f202996c = this.nativeHandler;
        aVar.f202994a = this.zidlIdentity;
        aVar.f202995b = this.zidlSvrIdentity;
    }
}
