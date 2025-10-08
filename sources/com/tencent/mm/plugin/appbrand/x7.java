package com.tencent.mm.plugin.appbrand;

import android.util.Log;

/* loaded from: classes8.dex */
public class x7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k6 f86879d;

    public x7(k6 k6Var) {
        this.f86879d = k6Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16;
        boolean z16;
        fa1.j jVar = this.f86879d.f79167o2;
        w0 w0Var = w0.CLOSE;
        w0 w0Var2 = w0.BACK;
        boolean zA = true;
        boolean z17 = false;
        if (jVar != null) {
            if (jVar.f227603b == null) {
                z16 = false;
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandMultiTaskLogic", "close, runtime:%s", jVar.f227603b.f70470m);
                com.tencent.mm.plugin.appbrand.page.l5 l5VarD0 = jVar.f227603b.d0();
                if (!fa1.b.f227592a || l5VarD0 == null || l5VarD0.getCurrentPage() == null || !l5VarD0.getCurrentPage().R) {
                    w0 w0VarD = x0.d(jVar.f227603b.f70470m);
                    i16 = w0VarD == w0Var2 ? 2 : w0VarD == w0Var ? 1 : 0;
                } else {
                    i16 = 3;
                }
                z16 = jVar.f227604c != null && jVar.f227604c.U(i16, true);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandMultiTaskLogic", "close, result:%s", Boolean.valueOf(z16));
            }
            if (z16) {
                return;
            }
        }
        com.tencent.mm.plugin.appbrand.floatball.u uVar = this.f86879d.f79166n2;
        if (uVar != null) {
            uVar.c(null);
            k6 k6Var = uVar.f73714a;
            if (uVar.f73724k) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandFloatBallLogic", "close, runtime:%s", k6Var.f70470m);
                w0 w0VarD2 = x0.d(k6Var.f70470m);
                int i17 = w0VarD2 != w0Var2 ? w0VarD2 == w0Var ? 1 : 0 : 2;
                boolean z18 = uVar.f73719f != null && uVar.f73719f.z2();
                if (uVar.f73720g != null) {
                    com.tencent.mm.plugin.appbrand.floatball.l1 l1Var = uVar.f73720g;
                    l1Var.getClass();
                    if (l1Var.B1() && !com.tencent.mm.sdk.platformtools.r4.G().i("has_shown_appbrand_voip_1v1_tip", false)) {
                        z17 = true;
                    }
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandFloatBallLogic", "close, voip:%s, voip1v1:%s", Boolean.valueOf(z18), Boolean.valueOf(z17));
                if (z18) {
                    uVar.f73719f.A2(k6Var.U(), new com.tencent.mm.plugin.appbrand.floatball.c0(uVar, i17));
                } else if (z17) {
                    uVar.f73720g.z2(k6Var.U(), new com.tencent.mm.plugin.appbrand.floatball.d0(uVar, i17));
                } else {
                    zA = uVar.a(i17);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandFloatBallLogic", "close, result:%s", Boolean.valueOf(zA));
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandFloatBallLogic", "close, not init, runtime:%s, stack:%s", k6Var.f70470m, Log.getStackTraceString(new Throwable()));
                zA = false;
            }
            if (zA) {
                return;
            }
        }
        this.f86879d.a2();
    }
}
