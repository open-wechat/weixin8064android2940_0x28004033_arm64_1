package com.tencent.wechat.mm.brand_service;

import com.tencent.wechat.zidl2.ZidlBaseBridge;
import com.tencent.wechat.zidl2.ZidlUtil;

/* loaded from: classes12.dex */
class ZIDL_ZiHEpDanB extends ZidlBaseBridge {

    /* renamed from: a, reason: collision with root package name */
    public a f203688a;

    public void ZIDL_A() {
        this.f203688a.forceInitBrsAffEnv();
    }

    public int ZIDL_B() {
        return this.f203688a.getLocalCanvasPkgVersion();
    }

    public boolean ZIDL_C() {
        return this.f203688a.getAllowEmptyListResortSwitch();
    }

    public long ZIDL_D() {
        return this.f203688a.getSyncServerTimeMs();
    }

    public boolean ZIDL_E(int i16) {
        return this.f203688a.registerDIct(i16);
    }

    public boolean ZIDL_F() {
        return this.f203688a.checkBrandListDBHasStartCompression();
    }

    public boolean ZIDL_G() {
        return this.f203688a.checkBrandNotiListDBHasStartCompression();
    }

    public String ZIDL_H(byte[] bArr) {
        return this.f203688a.getDigest((h) ZidlUtil.mmpbUnSerialize(h.I, bArr));
    }

    @Override // com.tencent.wechat.zidl2.ZidlBaseBridge
    public void attachStub(Object obj) {
        this.f203688a = (a) obj;
    }
}
