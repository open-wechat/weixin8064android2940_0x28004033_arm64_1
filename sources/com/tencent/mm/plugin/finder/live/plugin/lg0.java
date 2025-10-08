package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Bundle;
import com.tencent.mm.pluginsdk.permission.AbsRequestFloatWindowPermissionDialog;

/* loaded from: classes3.dex */
public final class lg0 implements pp4.a {

    /* renamed from: a */
    public final /* synthetic */ mg0 f107328a;

    public lg0(mg0 mg0Var) {
        this.f107328a = mg0Var;
    }

    @Override // pp4.a
    public void a(AbsRequestFloatWindowPermissionDialog absRequestFloatWindowPermissionDialog) {
        vh0.p pVar;
        if (absRequestFloatWindowPermissionDialog != null) {
            absRequestFloatWindowPermissionDialog.finish();
        }
        mg0 mg0Var = this.f107328a;
        if (mg0Var.f107443q) {
            if (mg0Var.f107442p.getLiveRole() == 1) {
                md2.k4 k4Var = md2.k4.f304092a;
                if (k4Var.X1(mg0Var.S0()) || k4Var.D1(mg0Var.S0())) {
                    if (di0.b.T1 == null) {
                        com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.LiveCoreSecondaryDevice", "createInstance", new Object[0]);
                        di0.b.T1 = new di0.b();
                    }
                    di0.b bVar = di0.b.T1;
                    kotlin.jvm.internal.o.d(bVar);
                    bVar.D.f381727a = true;
                } else {
                    if (th0.q.Q1 == null) {
                        th0.q.Q1 = new th0.q(ci0.a.f23895a.a());
                    }
                    th0.q qVar = th0.q.Q1;
                    kotlin.jvm.internal.o.d(qVar);
                    qVar.D.f381727a = true;
                }
            } else {
                ni0.b bVarC = ni0.b.T1.c(((zd2.x0) mg0Var.P0(zd2.x0.class)).f444317q.getLong(0));
                if (bVarC != null && (pVar = bVarC.D) != null) {
                    pVar.f381727a = true;
                }
            }
            Bundle bundle = new Bundle();
            bundle.putInt("PARAM_LIVE_MINI_WINDOW_GENERATE_TYPE", 2);
            bundle.putInt("PARAM_LIVE_MINI_WINDOW_OP_TYPE", 12);
            mg0Var.f107442p.statusChange(aj0.b.B, bundle);
            if (mg0Var.f107442p.getLiveRole() != 1) {
                ((yc2.p0) bv4.n0.c(yc2.p0.class)).Mc(true, yc2.w1.f434653g);
                return;
            }
            ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
            yc2.h4 h4Var = yc2.h0.f433913i;
            h4Var.U = true;
            ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
            h4Var.V = false;
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa qaVar = (pp2.qa) mVarC;
            yc2.i4 i4Var = yc2.i4.f434004g;
            yc2.w1 w1Var = yc2.w1.f434651e;
            pp2.qa.L6(qaVar, i4Var, String.valueOf(2), null, 4, null);
        }
    }

    @Override // pp4.a
    public void b(AbsRequestFloatWindowPermissionDialog absRequestFloatWindowPermissionDialog) {
        aj0.c.e(this.f107328a.f107442p, aj0.b.G, null, 2, null);
    }

    @Override // pp4.a
    public void c(AbsRequestFloatWindowPermissionDialog absRequestFloatWindowPermissionDialog) {
        if (absRequestFloatWindowPermissionDialog != null) {
            absRequestFloatWindowPermissionDialog.finish();
        }
        aj0.c.e(this.f107328a.f107442p, aj0.b.E, null, 2, null);
    }
}
