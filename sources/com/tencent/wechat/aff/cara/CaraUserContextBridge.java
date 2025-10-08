package com.tencent.wechat.aff.cara;

import com.tencent.wechat.zidl2.ZidlBaseBridge;

/* loaded from: classes14.dex */
public class CaraUserContextBridge extends ZidlBaseBridge {
    private CaraUserContextBase stub;

    @Override // com.tencent.wechat.zidl2.ZidlBaseBridge
    public void attachStub(Object obj) {
        this.stub = (CaraUserContextBase) obj;
    }

    public void pop() {
        this.stub.pop();
    }

    public void push() {
        this.stub.push();
    }
}
