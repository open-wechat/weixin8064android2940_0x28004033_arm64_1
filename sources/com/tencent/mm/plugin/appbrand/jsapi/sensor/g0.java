package com.tencent.mm.plugin.appbrand.jsapi.sensor;

import com.tencent.mm.plugin.appbrand.jsapi.m5;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class g0 implements a {

    /* renamed from: d, reason: collision with root package name */
    public static Boolean f78101d;

    /* renamed from: e, reason: collision with root package name */
    public static Boolean f78102e;

    /* renamed from: f, reason: collision with root package name */
    public static Boolean f78103f;

    @Override // com.tencent.mm.plugin.appbrand.jsapi.sensor.a
    public boolean C2() {
        if (f78101d == null) {
            f78101d = Boolean.TRUE;
            m2.j("MicroMsg.SensorJsEventControllerWx", "ignorePublishFrequencyLimit: true", null);
        }
        return f78101d.booleanValue();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.sensor.a
    public int I() {
        return 5;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.sensor.a
    public boolean I7() {
        if (f78103f == null) {
            Boolean bool = Boolean.TRUE;
            f78103f = bool;
            m2.j("MicroMsg.SensorJsEventControllerWx", "disableDispatchJsApi:%b", bool);
        }
        return f78103f.booleanValue();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.sensor.a
    public boolean X4(com.tencent.mm.plugin.appbrand.jsapi.l lVar, m5 m5Var) {
        boolean zA;
        if (lVar == null || !lVar.isRunning() || m5Var == null) {
            zA = false;
        } else {
            if (lVar instanceof com.tencent.mm.plugin.appbrand.jsapi.c0) {
                com.tencent.mm.plugin.appbrand.jsapi.c0 c0Var = (com.tencent.mm.plugin.appbrand.jsapi.c0) lVar;
                if (c0Var.getRuntime() == null) {
                    m2.e("MicroMsg.SensorJsEventControllerWx", "runtime is null, return", null);
                } else if (c0Var.getRuntime() instanceof k6) {
                    zA = ((k6) c0Var.getRuntime()).O1.a(lVar, m5Var.getClass());
                } else {
                    m2.e("MicroMsg.SensorJsEventControllerWx", "hasPermission not AppBrandRuntimeWC", null);
                }
            } else {
                m2.e("MicroMsg.SensorJsEventControllerWx", "hasPermission AppBrandComponentWithExtra", null);
            }
            zA = false;
        }
        return zA;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.sensor.a
    public boolean a3() {
        if (f78102e == null) {
            f78102e = Boolean.TRUE;
            m2.j("MicroMsg.SensorJsEventControllerWx", "useNewDeviceMotionStrategy: true", null);
        }
        return f78102e.booleanValue();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.sensor.a
    public int q5() {
        return 20;
    }
}
