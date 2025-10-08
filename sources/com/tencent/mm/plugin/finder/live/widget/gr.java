package com.tencent.mm.plugin.finder.live.widget;

import wq4.hu1;

/* loaded from: classes3.dex */
public final class gr implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ lr f111922d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ er f111923e;

    public gr(lr lrVar, er erVar) {
        this.f111922d = lrVar;
        this.f111923e = erVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kotlinx.coroutines.flow.i2 i2Var;
        qb2.nc ncVar = qb2.nc.f334681a;
        zd2.z0 z0Var = (zd2.z0) ncVar.i(zd2.z0.class);
        lr lrVar = this.f111922d;
        if (z0Var != null && (i2Var = z0Var.f444362f) != null) {
            hu1 hu1Var = new hu1();
            hu1Var.set(0, Integer.valueOf(lrVar.f112436J.f402894d));
            hu1Var.set(1, Integer.valueOf(this.f111923e.f111712a));
            int integer = hu1Var.getInteger(0);
            if (integer == 1) {
                if (hu1Var.getInteger(1) == 1) {
                    lf0.g gVar = new lf0.g();
                    gVar.o("type", 3);
                    gVar.h("game_id", null);
                    bv4.m mVarC = bv4.n0.c(yc2.h0.class);
                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                    pp2.qa qaVar = (pp2.qa) mVarC;
                    yc2.a1 a1Var = yc2.a1.f433727e;
                    pp2.qa.wf(qaVar, 47L, gVar.toString(), null, 4, null);
                } else if (hu1Var.getInteger(1) == 2) {
                    lf0.g gVar2 = new lf0.g();
                    gVar2.o("type", 4);
                    gVar2.h("game_id", null);
                    bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
                    kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                    pp2.qa qaVar2 = (pp2.qa) mVarC2;
                    yc2.a1 a1Var2 = yc2.a1.f433727e;
                    pp2.qa.wf(qaVar2, 47L, gVar2.toString(), null, 4, null);
                }
            } else if (integer == 2) {
                if (hu1Var.getInteger(1) == 1) {
                    lf0.g gVar3 = new lf0.g();
                    gVar3.o("type", 7);
                    gVar3.h("game_id", null);
                    bv4.m mVarC3 = bv4.n0.c(yc2.h0.class);
                    kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
                    pp2.qa qaVar3 = (pp2.qa) mVarC3;
                    yc2.a1 a1Var3 = yc2.a1.f433727e;
                    pp2.qa.wf(qaVar3, 47L, gVar3.toString(), null, 4, null);
                }
                if (hu1Var.getInteger(1) == 2) {
                    lf0.g gVar4 = new lf0.g();
                    gVar4.o("type", 8);
                    gVar4.h("game_id", null);
                    bv4.m mVarC4 = bv4.n0.c(yc2.h0.class);
                    kotlin.jvm.internal.o.f(mVarC4, "getService(...)");
                    pp2.qa qaVar4 = (pp2.qa) mVarC4;
                    yc2.a1 a1Var4 = yc2.a1.f433727e;
                    pp2.qa.wf(qaVar4, 47L, gVar4.toString(), null, 4, null);
                }
                if (hu1Var.getInteger(1) == 8) {
                    lf0.g gVar5 = new lf0.g();
                    gVar5.o("type", 15);
                    gVar5.h("game_id", null);
                    bv4.m mVarC5 = bv4.n0.c(yc2.h0.class);
                    kotlin.jvm.internal.o.f(mVarC5, "getService(...)");
                    pp2.qa qaVar5 = (pp2.qa) mVarC5;
                    yc2.a1 a1Var5 = yc2.a1.f433727e;
                    pp2.qa.wf(qaVar5, 47L, gVar5.toString(), null, 4, null);
                }
            }
            ((kotlinx.coroutines.flow.g3) i2Var).i(hu1Var);
            zd2.l1 l1Var = (zd2.l1) ncVar.i(zd2.l1.class);
            if (l1Var != null) {
                l1Var.E3(hu1Var);
            }
        }
        d0.h(lrVar, false, 1, null);
    }
}
