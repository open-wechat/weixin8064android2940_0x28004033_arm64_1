package com.tencent.mm.plugin.finder.viewmodel.component;

/* loaded from: classes2.dex */
public final class ml implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderHomeUIC f127114d;

    public ml(FinderHomeUIC finderHomeUIC) {
        this.f127114d = finderHomeUIC;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zO = rg0.j1.u().d().o(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_HAS_GET_REWARD_BOOLEAN_SYNC, false);
        dz0.qa qaVar = (dz0.qa) bv4.n0.c(dz0.qa.class);
        b32.s1 s1VarB = b32.h.f11556a.b(np2.c.e(this.f127114d.getContext()));
        long j16 = s1VarB != null ? s1VarB.field_liveSwitchFlag : 0L;
        ((f12.a1) qaVar).getClass();
        md2.k4 k4Var = md2.k4.f304092a;
        boolean zY = ah0.v.y((int) j16, 1);
        if (!zO && zY && ((Number) ((o32.g) ((oh5.n) com.tencent.mm.plugin.finder.storage.a20.f119108l4).getValue()).p()).intValue() == 1) {
            ((dz0.w6) bv4.n0.c(dz0.w6.class)).xf();
        }
    }
}
