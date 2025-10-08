package com.tencent.wechat.aff.cara;

import com.tencent.wechat.zidl2.ZidlBaseBridge;

/* loaded from: classes14.dex */
public class CaraNativeConsumeSessionBridge extends ZidlBaseBridge {
    private CaraNativeConsumeSessionBase stub;

    public CaraNativeConsumeSessionBridge(Object obj) {
        this.stub = (CaraNativeConsumeSessionBase) obj;
    }

    public float stayTimeInterval() {
        return this.stub.stayTimeInterval();
    }

    public String username() {
        return this.stub.username();
    }
}
