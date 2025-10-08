package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;

/* loaded from: classes3.dex */
public final class uh extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ wh f108550d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uh(wh whVar) {
        super(0);
        this.f108550d = whVar;
    }

    @Override // di5.a
    public Object invoke() {
        qo4.a aVar = new qo4.a();
        aVar.f338454b = 215;
        aVar.f338458f = 2;
        aVar.f338459g = false;
        wh whVar = this.f108550d;
        aVar.f338455c = String.valueOf(((zd2.x0) whVar.P0(zd2.x0.class)).f444317q.getLong(0));
        qo4.m1 m1Var = (qo4.m1) bv4.n0.c(qo4.m1.class);
        Context context = whVar.f3734d.getContext();
        String str = ((zd2.d) whVar.S0().a(zd2.d.class)).f443677g;
        th thVar = th.f108420a;
        ((xp4.p) m1Var).getClass();
        new xp4.o(context, str, 215, thVar, aVar, true).f();
        whVar.K0(8);
        whVar.f108871p.statusChange(aj0.b.f3797p4, null);
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa.j5((pp2.qa) mVarC, yc2.q1.f434291h, null, null, null, null, null, false, 126, null);
        return oh5.f0.f319900a;
    }
}
