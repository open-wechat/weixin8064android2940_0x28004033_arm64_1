package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import wq4.gk1;

/* loaded from: classes3.dex */
public final class y3 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z3 f113677d;

    public y3(z3 z3Var) {
        this.f113677d = z3Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        Boolean bool = (Boolean) obj;
        z3 z3Var = this.f113677d;
        boolean z16 = ((zd2.v0) z3Var.f113761f.S0().a(zd2.v0.class)).p4() == null;
        md2.k4 k4Var = md2.k4.f304092a;
        Context context = z3Var.f113759d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        boolean zZ1 = k4Var.Z1(context);
        boolean z17 = (z16 || ((Number) x52.nl.f420481j6.p()).intValue() == 2 || !zZ1) ? false : true;
        com.tencent.mm.plugin.finder.live.plugin.i iVar = z3Var.f113761f;
        gk1 gk1Var = ((zd2.v0) iVar.S0().a(zd2.v0.class)).f444216s2;
        StringBuilder sb6 = new StringBuilder("gameInfo is not null: ");
        sb6.append(gk1Var != null);
        sb6.append(", setting: ");
        sb6.append(gk1Var != null ? Integer.valueOf(gk1Var.getInteger(1)) : null);
        sb6.append(", canshow: ");
        sb6.append(bool);
        sb6.append(", isLandScapeOpenLiteapp: ");
        sb6.append(z17);
        sb6.append(", isPlayTogetherJumpInfoNull:");
        sb6.append(z16);
        sb6.append(", isLandScape:");
        sb6.append(zZ1);
        com.tencent.mm.sdk.platformtools.m2.j(z3Var.f113762g, sb6.toString(), null);
        if (!kotlin.jvm.internal.o.b(bool, Boolean.TRUE) || z17) {
            z3Var.f113766n = false;
            aj0.c.e(z3Var.f113760e, aj0.b.f3815t2, null, 2, null);
        } else {
            z3Var.f113766n = true;
        }
        if (z3Var.f113767o != z3Var.f113766n) {
            e72.r rVar = (e72.r) iVar.T0(e72.r.class);
            if (rVar != null) {
                e72.r.O3(rVar, "canShowPlayTogetherEntracne", false, 2, null);
            }
            z3Var.f113767o = z3Var.f113766n;
        }
    }
}
