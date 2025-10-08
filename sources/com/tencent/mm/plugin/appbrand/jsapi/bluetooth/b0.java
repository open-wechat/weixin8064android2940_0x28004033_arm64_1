package com.tencent.mm.plugin.appbrand.jsapi.bluetooth;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.device_discovery.bluetooth.m1;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ h0 f75545d;

    /* renamed from: e */
    public final /* synthetic */ di5.l f75546e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(h0 h0Var, di5.l lVar) {
        super(1);
        this.f75545d = h0Var;
        this.f75546e = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        oh5.f0 f0Var;
        AppBrandRuntime runtime = (AppBrandRuntime) obj;
        kotlin.jvm.internal.o.g(runtime, "runtime");
        m2.j("MicroMsg.AppBrand.MonitoredBluetoothDevices", "dispatchWhenReady, runtime is ready", null);
        t8 t8VarG0 = runtime.g0();
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        if (t8VarG0 != null) {
            h0 h0Var = this.f75545d;
            h0Var.p(t8VarG0);
            h0Var.m();
            com.tencent.mm.plugin.appbrand.device_discovery.bluetooth.v0.a(h0Var.f75569i, m1.f73498n, new c0(t8VarG0));
            di5.l lVar = this.f75546e;
            if (lVar != null) {
                lVar.invoke(t8VarG0);
            }
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.s("MicroMsg.AppBrand.MonitoredBluetoothDevices", "dispatchWhenReady, appService is null", null);
        }
        return f0Var2;
    }
}
