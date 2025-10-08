package com.tencent.mm.plugin.appbrand.jsapi.bluetooth;

import com.tencent.luggage.sdk.config.AppBrandInitConfigLU;
import com.tencent.mm.plugin.appbrand.device_discovery.bluetooth.l1;
import com.tencent.mm.plugin.appbrand.t8;

/* loaded from: classes8.dex */
public final class c0 extends l1 {

    /* renamed from: a */
    public final String f75548a;

    /* renamed from: b */
    public final String f75549b;

    public c0(t8 t8Var) {
        ge.n runtime;
        AppBrandInitConfigLU appBrandInitConfigLUA0;
        ge.n runtime2;
        AppBrandInitConfigLU appBrandInitConfigLUA02;
        boolean z16 = t8Var instanceof com.tencent.luggage.sdk.jsapi.component.service.x;
        String str = null;
        com.tencent.luggage.sdk.jsapi.component.service.x xVar = z16 ? (com.tencent.luggage.sdk.jsapi.component.service.x) t8Var : null;
        String str2 = (xVar == null || (runtime2 = xVar.getRuntime()) == null || (appBrandInitConfigLUA02 = runtime2.a0()) == null) ? null : appBrandInitConfigLUA02.f28808w;
        this.f75548a = str2 == null ? "" : str2;
        com.tencent.luggage.sdk.jsapi.component.service.x xVar2 = z16 ? (com.tencent.luggage.sdk.jsapi.component.service.x) t8Var : null;
        if (xVar2 != null && (runtime = xVar2.getRuntime()) != null && (appBrandInitConfigLUA0 = runtime.a0()) != null) {
            str = appBrandInitConfigLUA0.f28806v;
        }
        this.f75549b = str != null ? str : "";
    }

    @Override // com.tencent.mm.plugin.appbrand.device_discovery.bluetooth.l1, com.tencent.mm.plugin.appbrand.device_discovery.bluetooth.e1
    public String a() {
        return this.f75549b;
    }

    @Override // com.tencent.mm.plugin.appbrand.device_discovery.bluetooth.l1, com.tencent.mm.plugin.appbrand.device_discovery.bluetooth.e1
    public String b() {
        return this.f75548a;
    }
}
