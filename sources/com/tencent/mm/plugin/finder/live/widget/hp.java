package com.tencent.mm.plugin.finder.live.widget;

import wq4.hu1;
import wq4.ny2;
import wq4.zw2;

/* loaded from: classes.dex */
public final class hp extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ ip f111995d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hp(ip ipVar) {
        super(1);
        this.f111995d = ipVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ny2 gameAppInfo = (ny2) obj;
        kotlin.jvm.internal.o.g(gameAppInfo, "gameAppInfo");
        zw2 zw2Var = (zw2) gameAppInfo.getCustom(1);
        String string = zw2Var != null ? zw2Var.getString(0) : null;
        lf0.g gVar = new lf0.g();
        gVar.o("type", 13);
        gVar.h("game_id", string);
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa qaVar = (pp2.qa) mVarC;
        yc2.a1 a1Var = yc2.a1.f433727e;
        pp2.qa.wf(qaVar, 47L, gVar.toString(), null, 4, null);
        qb2.nc ncVar = qb2.nc.f334681a;
        zd2.g2 g2Var = (zd2.g2) ncVar.i(zd2.g2.class);
        if (g2Var != null) {
            g2Var.A3(gameAppInfo);
        }
        hu1 hu1Var = new hu1();
        hu1Var.set(0, 3);
        zd2.z0 z0Var = (zd2.z0) ncVar.i(zd2.z0.class);
        kotlinx.coroutines.flow.i2 i2Var = z0Var != null ? z0Var.f444362f : null;
        if (i2Var != null) {
            ((kotlinx.coroutines.flow.g3) i2Var).i(hu1Var);
        }
        zd2.z0 z0Var2 = (zd2.z0) ncVar.i(zd2.z0.class);
        kotlinx.coroutines.flow.i2 i2Var2 = z0Var2 != null ? z0Var2.f444365i : null;
        if (i2Var2 != null) {
            ((kotlinx.coroutines.flow.g3) i2Var2).i(gameAppInfo);
        }
        zd2.l1 l1Var = (zd2.l1) ncVar.i(zd2.l1.class);
        if (l1Var != null) {
            l1Var.E3(hu1Var);
        }
        d0 d0Var = this.f111995d;
        d0 d0VarS = d0Var.s(d0Var);
        if (d0VarS != null) {
            d0.h(d0VarS, false, 1, null);
        }
        return oh5.f0.f319900a;
    }
}
