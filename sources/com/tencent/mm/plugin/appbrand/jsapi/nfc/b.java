package com.tencent.mm.plugin.appbrand.jsapi.nfc;

import com.tencent.mm.plugin.appbrand.v0;
import com.tencent.mm.plugin.appbrand.w0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class b extends v0 {
    @Override // com.tencent.mm.plugin.appbrand.v0
    public void b() {
        m2.j("MicroMsg.HCEEventLogic", "AppBrandLifeCycle mHCELifeCycleListener onCreate", null);
        super.b();
        d.a(d.f77528a, 21, null);
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void c() {
        m2.j("MicroMsg.HCEEventLogic", "AppBrandLifeCycle mHCELifeCycleListener onDestroy", null);
        d.a(d.f77528a, 24, null);
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void e(w0 w0Var) {
        m2.j("MicroMsg.HCEEventLogic", "AppBrandLifeCycle mHCELifeCycleListener onPause", null);
        super.e(w0Var);
        d.a(d.f77528a, 23, null);
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void g() {
        m2.j("MicroMsg.HCEEventLogic", "AppBrandLifeCycle mHCELifeCycleListener onResume", null);
        super.g();
        d.a(d.f77528a, 22, null);
    }
}
