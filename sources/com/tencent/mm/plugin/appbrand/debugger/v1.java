package com.tencent.mm.plugin.appbrand.debugger;

import com.tencent.luggage.skyline.wxa.AppServiceSkylineExtensionImpl;
import java.util.Map;

/* loaded from: classes8.dex */
public final class v1 extends com.tencent.luggage.sdk.jsapi.component.service.n1 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(com.tencent.mm.plugin.appbrand.service.c0 service) {
        super(service);
        kotlin.jvm.internal.o.g(service, "service");
        com.tencent.mm.plugin.appbrand.jsapi.l lVarF = F();
        kotlin.jvm.internal.o.d(lVarF);
        G(com.tencent.luggage.sdk.jsapi.component.service.y.class, new AppServiceSkylineExtensionImpl((com.tencent.luggage.sdk.jsapi.component.service.x) lVarF));
        ne.v0.f310662a = new u1();
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.z
    public Map p() {
        com.tencent.mm.plugin.appbrand.jsapi.o0 o0Var = new com.tencent.mm.plugin.appbrand.jsapi.o0();
        o0Var.g();
        Map map = o0Var.f77579c;
        kotlin.jvm.internal.o.f(map, "getServiceApiPool(...)");
        return map;
    }
}
