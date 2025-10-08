package com.tencent.mm.plugin.appbrand.backgroundrunning;

import com.tencent.mm.plugin.appbrand.ipc.MMToClientEvent;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashSet;

/* loaded from: classes8.dex */
public class o implements r11.f {
    @Override // r11.f
    public void a(String str, r11.b bVar) {
        k6 k6VarB;
        if (bVar == r11.b.DESTROYED) {
            m2.j("MicroMsg.AppBrandBackgroundRunningMonitor", "AppBrandRuntime state changed to destroyed", null);
            if (bv4.n0.c(v0.class) != null) {
                AppBrandBackgroundRunningOperationParcel appBrandBackgroundRunningOperationParcel = new AppBrandBackgroundRunningOperationParcel();
                appBrandBackgroundRunningOperationParcel.f72515d = str;
                appBrandBackgroundRunningOperationParcel.f72517f = 65535;
                appBrandBackgroundRunningOperationParcel.f72518g = 2;
                if (com.tencent.mm.plugin.appbrand.l.b(str) != null && (k6VarB = com.tencent.mm.plugin.appbrand.l.b(str)) != null) {
                    appBrandBackgroundRunningOperationParcel.f72524p = k6VarB.a0().X;
                    appBrandBackgroundRunningOperationParcel.f72516e = k6VarB.f70472o.f72851g;
                    if (k6VarB.U() != null) {
                        appBrandBackgroundRunningOperationParcel.f72519h = k6VarB.U().getClass().getName();
                    }
                }
                ((k) ((v0) bv4.n0.c(v0.class))).ga(appBrandBackgroundRunningOperationParcel);
            }
            HashSet hashSet = (HashSet) t.f72578d;
            if (!hashSet.remove(str)) {
                m2.s("MicroMsg.AppBrandBackgroundRunningMonitor", "onRunningStateChanged, not start, return", null);
                return;
            }
            boolean zIsEmpty = hashSet.isEmpty();
            if (zIsEmpty) {
                m2.j("MicroMsg.AppBrandBackgroundRunningMonitor", "stopListeningOperationReceivedIfNeed", null);
                if (t.f72576b != null) {
                    if (bv4.n0.c(v0.class) != null) {
                        v0 v0Var = (v0) bv4.n0.c(v0.class);
                        t0 t0Var = t.f72576b;
                        k kVar = (k) v0Var;
                        if (t0Var == null) {
                            kVar.getClass();
                        } else {
                            synchronized (kVar.f72560e) {
                                kVar.f72560e.remove(t0Var);
                            }
                        }
                    }
                    t.f72576b = null;
                }
            }
            m2.j("MicroMsg.AppBrandBackgroundRunningMonitor", "stopListeningOperationEvent, appId:%s, lastStop: %b", str, Boolean.valueOf(zIsEmpty));
            com.tencent.mm.plugin.appbrand.ipc.i0 i0Var = t.f72575a;
            if (i0Var != null) {
                MMToClientEvent.B(str, i0Var);
                if (zIsEmpty) {
                    t.f72575a = null;
                }
            }
            if (zIsEmpty) {
                m2.j("MicroMsg.AppBrandBackgroundRunningMonitor", "onRunningStateChanged, last stop, dead listener", null);
                t.f72577c.dead();
            }
        }
    }
}
