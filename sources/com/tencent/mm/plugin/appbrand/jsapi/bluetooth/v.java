package com.tencent.mm.plugin.appbrand.jsapi.bluetooth;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class v extends e41.t {
    public static final int CTRL_INDEX = 1094;
    public static final String NAME = "openBluetoothAdapterBackground";

    @Override // e41.t
    public k41.m E(com.tencent.mm.plugin.appbrand.jsapi.l component, k41.m result) {
        e eVarB;
        kotlin.jvm.internal.o.g(component, "component");
        kotlin.jvm.internal.o.g(result, "result");
        m2.j("MicroMsg.AppBrand.JsApiOpenBluetoothAdapterBackground", "overrideResultIfNeed, result: " + result, null);
        if ((kotlin.jvm.internal.o.b(f51.f.f225946a, result.f286166c) || kotlin.jvm.internal.o.b(f51.c.f225912b, result.f286166c)) && (eVarB = b.b(component.getAppId())) != null) {
            eVarB.f75553e = true;
        }
        return result;
    }
}
