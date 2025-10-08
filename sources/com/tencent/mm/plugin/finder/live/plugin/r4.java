package com.tencent.mm.plugin.finder.live.plugin;

import org.json.JSONException;

/* loaded from: classes3.dex */
public final class r4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ t4 f108054d;

    /* renamed from: e */
    public final /* synthetic */ boolean f108055e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r4(t4 t4Var, boolean z16) {
        super(0);
        this.f108054d = t4Var;
        this.f108055e = z16;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        t4 t4Var = this.f108054d;
        t4Var.w1();
        xc2.e eVar = xc2.e.f422337a;
        eVar.e(t4Var.H1() ? "anchorlive.bottom.videosetting.makeup" : "startlive.bottom.videosetting.makeup", false);
        eVar.e(t4Var.H1() ? "anchorlive.bottom.videosetting.beauty" : "startlive.bottom.videosetting.beauty", false);
        eVar.e(t4Var.H1() ? "anchorlive.bottom.videosetting.filter" : "startlive.bottom.videosetting.filter", false);
        eVar.e(t4Var.B1(), false);
        eVar.e(t4Var.C1(), false);
        eVar.e(t4Var.E1(), false);
        eVar.e(t4Var.D1(), false);
        int i16 = t4Var.f108367u1;
        qb2.yd ydVar = qb2.yd.f335173a;
        if (i16 != 2) {
            if (i16 == 4) {
                if (t4Var.H1()) {
                    bv4.m mVarC = bv4.n0.c(yc2.h0.class);
                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                    pp2.qa.L6((pp2.qa) mVarC, yc2.i4.U, ydVar.a(1), null, 4, null);
                } else {
                    bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
                    kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                    pp2.qa qaVar = (pp2.qa) mVarC2;
                    yc2.a1 a1Var = yc2.a1.f433727e;
                    pp2.qa.wf(qaVar, 28L, ydVar.a(1), null, 4, null);
                }
            }
        } else if (t4Var.H1()) {
            bv4.m mVarC3 = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
            pp2.qa.L6((pp2.qa) mVarC3, yc2.i4.U, ydVar.a(2), null, 4, null);
        } else {
            bv4.m mVarC4 = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC4, "getService(...)");
            pp2.qa qaVar2 = (pp2.qa) mVarC4;
            yc2.a1 a1Var2 = yc2.a1.f433727e;
            pp2.qa.wf(qaVar2, 28L, ydVar.a(2), null, 4, null);
        }
        t4Var.f108367u1 = 0;
        t4Var.f3734d.animate().translationY(com.tencent.mm.ui.nk.b(r1.getContext()).y).setDuration(200L).setListener(new q4(t4Var, this.f108055e)).start();
        return oh5.f0.f319900a;
    }
}
