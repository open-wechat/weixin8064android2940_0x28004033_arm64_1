package com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.jsapi;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class p extends com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.w {
    public static final int CTRL_INDEX = -2;
    public static final String NAME = "sdk_navigateToMiniProgram";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.w, com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.s
    public com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.g E(com.tencent.mm.plugin.appbrand.y service, JSONObject data, int i16) {
        kotlin.jvm.internal.o.g(service, "service");
        kotlin.jvm.internal.o.g(data, "data");
        AppBrandRuntime runtime = service.getRuntime();
        kotlin.jvm.internal.o.e(runtime, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.FunctionalRuntime");
        ((com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.t) runtime).Y2 = new n(service, i16, this);
        return new o(data, service, i16, this);
    }
}
