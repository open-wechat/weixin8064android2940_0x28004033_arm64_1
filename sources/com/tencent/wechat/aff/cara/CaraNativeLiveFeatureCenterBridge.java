package com.tencent.wechat.aff.cara;

import com.tencent.wechat.zidl2.ZidlBaseBridge;

/* loaded from: classes14.dex */
public class CaraNativeLiveFeatureCenterBridge extends ZidlBaseBridge {
    private CaraNativeLiveFeatureCenterBase stub;

    @Override // com.tencent.wechat.zidl2.ZidlBaseBridge
    public void attachStub(Object obj) {
        this.stub = (CaraNativeLiveFeatureCenterBase) obj;
    }

    public int currentNetworkQuality() {
        return this.stub.currentNetworkQuality().getNumber();
    }
}
