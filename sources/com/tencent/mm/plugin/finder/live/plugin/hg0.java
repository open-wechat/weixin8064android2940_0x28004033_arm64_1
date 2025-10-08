package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class hg0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ mg0 f106874d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hg0(mg0 mg0Var) {
        super(0);
        this.f106874d = mg0Var;
    }

    @Override // di5.a
    public Object invoke() {
        mg0 mg0Var = this.f106874d;
        ((zd2.v0) mg0Var.P0(zd2.v0.class)).C5 = 2;
        mg0Var.u1();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorMiniWindowPlugin", "miniWindow click!", null);
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa.j5((pp2.qa) mVarC, yc2.q1.f434316s, null, null, null, null, null, false, 126, null);
        return oh5.f0.f319900a;
    }
}
