package com.tencent.wechat.aff.ext_device;

import com.tencent.wechat.zidl2.ZidlBaseBridge;
import java.util.Objects;

/* loaded from: classes7.dex */
class ZIDL_J9_A7 {
    public static void ZIDL_J9_A7t6S1(Object obj) {
        Objects.toString(obj);
        Object objCreateZidlStub = b.f202752a.createZidlStub();
        ((ZidlBaseBridge) obj).attachStub(objCreateZidlStub);
        Objects.toString(objCreateZidlStub);
    }
}
