package com.tencent.mm.plugin.appbrand.jsapi.bluetooth;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfig;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class h implements p {
    public h(kotlin.jvm.internal.i iVar) {
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.bluetooth.p
    public s a(AppBrandRuntime runtime) {
        kotlin.jvm.internal.o.g(runtime, "runtime");
        m2.j("MicroMsg.AppBrand.BluetoothBackgroundSupportAccessible", "requireClient, runtime: " + d(runtime), null);
        return i.f75571c.a(runtime);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.bluetooth.p
    public void b(AppBrandRuntime runtime) {
        kotlin.jvm.internal.o.g(runtime, "runtime");
        m2.j("MicroMsg.AppBrand.BluetoothBackgroundSupportAccessible", "destroyClientIfNeed, runtime: " + d(runtime), null);
        i.f75571c.b(runtime);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.bluetooth.p
    public s c(AppBrandRuntime runtime) {
        kotlin.jvm.internal.o.g(runtime, "runtime");
        m2.j("MicroMsg.AppBrand.BluetoothBackgroundSupportAccessible", "getClient, runtime: " + d(runtime), null);
        return i.f75571c.c(runtime);
    }

    public final String d(AppBrandRuntime runtime) {
        kotlin.jvm.internal.o.g(runtime, "runtime");
        AppBrandInitConfig appBrandInitConfigA0 = runtime.a0();
        if (appBrandInitConfigA0 == null) {
            return String.valueOf(runtime.hashCode());
        }
        return appBrandInitConfigA0.f72848d + '#' + appBrandInitConfigA0.f72851g;
    }

    public final boolean e(AppBrandRuntime runtime) {
        kotlin.jvm.internal.o.g(runtime, "runtime");
        r11.h hVar = runtime.M;
        if (hVar == null) {
            m2.s("MicroMsg.AppBrand.BluetoothBackgroundSupportAccessible", "isRuntimeInBackground, runningStateController is null", null);
            return false;
        }
        r11.b bVarB = hVar.b();
        m2.j("MicroMsg.AppBrand.BluetoothBackgroundSupportAccessible", "isRuntimeInBackground, currentState: " + bVarB, null);
        return r11.b.BACKGROUND == bVarB;
    }
}
