package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import wq4.az2;
import wq4.gk1;
import wq4.ny2;
import wq4.zw2;

/* loaded from: classes3.dex */
public final class j4 extends s65.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r4 f112157a;

    public j4(r4 r4Var) {
        this.f112157a = r4Var;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            r4 r4Var = this.f112157a;
            if (!r4Var.g()) {
                ny2 ny2Var = (ny2) ((kotlinx.coroutines.flow.g3) ((zd2.z0) r4Var.f112990c.P0(zd2.z0.class)).f444365i).getValue();
                zw2 zw2Var = ny2Var != null ? (zw2) ny2Var.getCustom(1) : null;
                com.tencent.mm.plugin.finder.assist.x2 x2Var = com.tencent.mm.plugin.finder.assist.x2.f97169a;
                lf0.g gVar = new lf0.g();
                gVar.o("result", 2);
                gVar.h("appid", zw2Var != null ? zw2Var.getString(0) : null);
                gVar.o("game_type", 2 - (zw2Var != null ? zw2Var.getInteger(13) : 0));
                x2Var.d(22, gVar);
                return;
            }
            gk1 gk1Var = ((zd2.v0) r4Var.f112990c.S0().a(zd2.v0.class)).f444216s2;
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa qaVar = (pp2.qa) mVarC;
            yc2.i4 i4Var = yc2.i4.f434023u1;
            lf0.g gVar2 = new lf0.g();
            gVar2.o("result", 2);
            gVar2.h("appid", gk1Var != null ? gk1Var.getString(2) : null);
            md2.k4 k4Var = md2.k4.f304092a;
            az2 az2Var = ((zd2.v0) r4Var.f112990c.P0(zd2.v0.class)).V5;
            gVar2.o("game_type", k4Var.i3(az2Var != null ? az2Var.getInteger(2) : 0));
            pp2.qa.L6(qaVar, i4Var, gVar2.toString(), null, 4, null);
        }
    }
}
