package com.tencent.mm.plugin.voipmp.platform;

import com.tencent.wechat.zidl2.ZidlBaseBridge;
import java.util.Objects;

/* loaded from: classes10.dex */
class ZIDL_aTSV {
    public static void ZIDL_aTSVJ9_Cs(Object obj) {
        Objects.toString(obj);
        Object objCreateZidlStub = k0.f167280a.createZidlStub();
        ((ZidlBaseBridge) obj).attachStub(objCreateZidlStub);
        Objects.toString(objCreateZidlStub);
    }
}
