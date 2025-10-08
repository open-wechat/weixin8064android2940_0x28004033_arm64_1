package com.tencent.mm.plugin.appbrand.jsapi.bluetooth;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.Future;

/* loaded from: classes8.dex */
public final class v0 extends com.tencent.mm.plugin.appbrand.v0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w0 f75612d;

    public v0(w0 w0Var) {
        this.f75612d = w0Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void c() {
        m2.j(this.f75612d.f75620e, "onDestroy", null);
        s.s4(this.f75612d, false, 1, null);
        com.tencent.mm.plugin.appbrand.device_discovery.bluetooth.k0 k0Var = com.tencent.mm.plugin.appbrand.device_discovery.bluetooth.k0.f73475a;
        com.tencent.mm.plugin.appbrand.device_discovery.bluetooth.k0.f73476b.c(this.f75612d.f75619d.f70470m, this.f75612d.f75619d.f70472o.f72851g, com.tencent.mm.app.z.f51272c);
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void g() {
        m2.j(this.f75612d.f75620e, "onResume", null);
        w0 w0Var = this.f75612d;
        Future future = w0Var.f75632t;
        if (future == null) {
            m2.j(w0Var.f75620e, "consumeDelayDisableOnResume, disableFuture is null", null);
            return;
        }
        if (future.isDone()) {
            m2.j(w0Var.f75620e, "consumeDelayDisableOnResume, disableFuture is done", null);
        } else if (future.cancel(false)) {
            m2.j(w0Var.f75620e, "consumeDelayDisableOnResume, canceled, do real disable", null);
            w0Var.b();
        }
    }
}
