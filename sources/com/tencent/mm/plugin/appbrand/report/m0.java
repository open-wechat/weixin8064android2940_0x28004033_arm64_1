package com.tencent.mm.plugin.appbrand.report;

import android.app.Application;
import java.util.HashMap;

/* loaded from: classes8.dex */
public final class m0 extends com.tencent.mm.plugin.appbrand.utils.a1 implements c65.a {

    /* renamed from: d, reason: collision with root package name */
    public ge.n f82826d;

    /* renamed from: e, reason: collision with root package name */
    public final Application f82827e;

    public m0(ge.n nVar, l0 l0Var) {
        this.f82826d = nVar;
        nVar.keep(this);
        Application application = (Application) nVar.f70463d.getApplicationContext();
        this.f82827e = application;
        application.registerComponentCallbacks(this);
    }

    @Override // c65.a
    public void dead() {
        this.f82827e.unregisterComponentCallbacks(this);
        this.f82826d = null;
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i16) {
        ge.n nVar = this.f82826d;
        if (nVar == null) {
            return;
        }
        if (i16 == 5 || i16 == 10 || i16 == 15) {
            if (nVar.a0() != null) {
                boolean zK = this.f82826d.a0().k();
                if (i16 == 5) {
                    if (zK) {
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(386L, 15L, 1L, false);
                    } else {
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(386L, 14L, 1L, false);
                    }
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(386L, 9L, 1L, false);
                } else if (i16 == 10) {
                    if (zK) {
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(386L, 13L, 1L, false);
                    } else {
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(386L, 12L, 1L, false);
                    }
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(386L, 8L, 1L, false);
                } else if (i16 == 15) {
                    if (zK) {
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(386L, 11L, 1L, false);
                    } else {
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(386L, 10L, 1L, false);
                    }
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(386L, 7L, 1L, false);
                }
            }
            ge.n nVar2 = this.f82826d;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandOnMemoryWarningReceiveEvent", "memory warning receive event dispatch, appId:%s, initialized:%b, level:%d", nVar2.f70470m, Boolean.valueOf(nVar2.o0()), Integer.valueOf(i16));
            if (nVar2.o0()) {
                HashMap map = new HashMap();
                map.put(oa.b.LEVEL, Integer.valueOf(i16));
                com.tencent.mm.plugin.appbrand.jsapi.t0 t0Var = new com.tencent.mm.plugin.appbrand.jsapi.t0();
                t0Var.u(nVar2.g0());
                t0Var.t(map);
                t0Var.m();
            }
        }
    }
}
