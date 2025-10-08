package com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.jsapi;

import bv4.n0;
import com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.WechatNativeExtraDataInvokeFunctionalPage;
import j11.w0;
import nc0.d0;

/* loaded from: classes8.dex */
public final class m implements b {
    @Override // com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.jsapi.b
    public String b() {
        return "sdk_openGrowthCare";
    }

    @Override // com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.jsapi.b
    public void c(WechatNativeExtraDataInvokeFunctionalPage invokeArgs, w0 appOpenBundle) {
        kotlin.jvm.internal.o.g(invokeArgs, "invokeArgs");
        kotlin.jvm.internal.o.g(appOpenBundle, "appOpenBundle");
        ((d0) ((oc0.u) n0.c(oc0.u.class))).da();
        d.a(null, new l(this, invokeArgs, "https://jiazhang.qq.com/wap/family/dist/main/index.html?_wv=1&source=h5_wx_sdk#/Index"));
    }
}
