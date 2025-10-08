package com.tencent.mm.plugin.appbrand;

import com.tencent.mm.autogen.events.ActivateEvent;
import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes8.dex */
public final class x1 extends com.tencent.mm.sdk.event.n {
    public x1() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        if (((ActivateEvent) iEvent).f51310g.f212526a) {
            com.tencent.mm.plugin.appbrand.appcache.q3 q3Var = com.tencent.mm.plugin.appbrand.appcache.l3.f71249a;
            q3Var.getClass();
            try {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1007, 2);
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrand.PkgCleanupNewLogic", th6, "cleanup interrupted report", new Object[0]);
            }
            q3Var.f71514d.set(true);
            rc rcVar = q3Var.f71516f;
            if (rcVar != null) {
                rcVar.f82686a.set(true);
                q3Var.f71516f = null;
            }
        } else if (rg0.j1.a()) {
            w1.a();
        }
        return false;
    }
}
