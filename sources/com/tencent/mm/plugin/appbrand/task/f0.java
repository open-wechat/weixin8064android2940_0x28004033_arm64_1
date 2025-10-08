package com.tencent.mm.plugin.appbrand.task;

import com.tencent.mm.plugin.appbrand.ui.AppBrandUI;
import com.tencent.mm.plugin.appbrand.ui.AppBrandUI1;
import com.tencent.mm.plugin.appbrand.ui.AppBrandUI2;
import com.tencent.mm.plugin.appbrand.ui.AppBrandUI3;
import com.tencent.mm.plugin.appbrand.ui.AppBrandUI4;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes8.dex */
public final class f0 {
    public f0(kotlin.jvm.internal.i iVar) {
    }

    public final s0 a() {
        boolean z16 = false;
        if (s0.f83979i == null) {
            synchronized (com.tencent.luggage.sdk.processes.r.f29197e) {
                if (s0.f83979i == null) {
                    s0 s0VarB = t0.b();
                    s0.f83979i = s0VarB;
                    if (!a3.q()) {
                        throw new IllegalAccessError("ProcessManager can only used by main process");
                    }
                    if (com.tencent.luggage.sdk.processes.r.f29198f == null) {
                        com.tencent.luggage.sdk.processes.r.f29198f = s0VarB;
                        ((rd5.t0) rd5.t0.f344539d).a(new com.tencent.luggage.sdk.processes.i());
                    }
                    com.tencent.mm.app.x xVar = com.tencent.mm.app.x.INSTANCE;
                    s0 s0Var = s0.f83979i;
                    if (s0Var == null) {
                        kotlin.jvm.internal.o.o("INSTANCE_");
                        throw null;
                    }
                    xVar.a(s0Var);
                    z16 = true;
                }
            }
        }
        if (z16) {
            ((rd5.t0) rd5.t0.f344539d).a(e0.f83821d);
        }
        s0 s0Var2 = s0.f83979i;
        if (s0Var2 != null) {
            return s0Var2;
        }
        kotlin.jvm.internal.o.o("INSTANCE_");
        throw null;
    }

    public final String[] b() {
        com.tencent.luggage.sdk.processes.e eVar = com.tencent.luggage.sdk.processes.h.f29155g;
        return (String[]) ph5.n0.O(ph5.n0.T0(ph5.z.G(new String[]{eVar.a(AppBrandUI.class), eVar.a(AppBrandUI1.class), eVar.a(AppBrandUI2.class), eVar.a(AppBrandUI3.class), eVar.a(AppBrandUI4.class)}))).toArray(new String[0]);
    }
}
