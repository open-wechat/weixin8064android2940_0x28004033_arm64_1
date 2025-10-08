package com.tencent.mm.feature.performance;

import java.util.HashMap;

/* loaded from: classes11.dex */
public final class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f63630d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ nh.h1 f63631e;

    public g(String str, nh.h1 h1Var) {
        this.f63630d = str;
        this.f63631e = h1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BatteryMonitorService", "traceEnd: " + this.f63630d, null);
        final nh.h1 h1Var = this.f63631e;
        final String str = this.f63630d;
        synchronized (h1Var.f311253b) {
            if (((HashMap) h1Var.f311253b).containsKey(str)) {
                h1Var.f436284a.f423266f.post(new Runnable() { // from class: nh.h1$$a
                    @Override // java.lang.Runnable
                    public final void run() {
                        h1 h1Var2 = h1Var;
                        String str2 = str;
                        synchronized (h1Var2.f311253b) {
                            l1 l1Var = (l1) ((HashMap) h1Var2.f311253b).remove(str2);
                            if (l1Var != null) {
                                h1Var2.k(l1Var, false);
                                final yg.c1 c1Var = l1Var.f311283c;
                                c1Var.q(new dh.t0() { // from class: nh.h1$$d
                                    @Override // dh.t0
                                    public final void accept(Object obj) {
                                        yg.c1 c1Var2 = c1Var;
                                        w0 w0Var = (w0) c1Var2;
                                        if (w0Var.P()) {
                                            xg.u uVar = new xg.u();
                                            uVar.i();
                                            StringBuilder sb6 = uVar.f423316a;
                                            sb6.append((Object) "| ModuleTest: '");
                                            sb6.append((Object) w0Var.z());
                                            uVar.a("'\n");
                                            new yh.m().a(c1Var2, uVar);
                                            uVar.f();
                                            uVar.d();
                                            new yh.n("module").a(c1Var2);
                                        }
                                    }
                                });
                            }
                        }
                    }
                });
            }
        }
    }
}
