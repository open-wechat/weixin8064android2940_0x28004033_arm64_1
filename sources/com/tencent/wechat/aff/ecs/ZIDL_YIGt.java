package com.tencent.wechat.aff.ecs;

import com.tencent.wechat.zidl2.ZidlBaseBridge;
import java.util.Objects;

/* loaded from: classes7.dex */
class ZIDL_YIGt {
    public static void ZIDL_YIGtnab6(Object obj) {
        Objects.toString(obj);
        Object objCreateZidlStub = d.f202696a.createZidlStub();
        ((ZidlBaseBridge) obj).attachStub(objCreateZidlStub);
        Objects.toString(objCreateZidlStub);
    }
}
