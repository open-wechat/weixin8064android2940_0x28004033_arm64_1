package com.tencent.mm.plugin.appbrand.jsapi.bluetooth;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class u extends e41.e {
    @Override // e41.e
    public void C(com.tencent.mm.plugin.appbrand.jsapi.l env, String deviceId, boolean z16) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(deviceId, "deviceId");
        m2.j("MicroMsg.AppBrand.JsApiCreateBLEConnectionWC", "onCreateConnectionDone, deviceId: " + deviceId + ", isSuccess: " + z16, null);
        if (z16) {
            String appId = env.getAppId();
            if (appId == null) {
                m2.s("MicroMsg.AppBrand.JsApiCreateBLEConnectionWC", "onCreateConnectionDone, appId is null", null);
            } else {
                com.tencent.mm.plugin.appbrand.device_discovery.bluetooth.u.f73532a.d(appId, deviceId);
            }
        }
    }
}
