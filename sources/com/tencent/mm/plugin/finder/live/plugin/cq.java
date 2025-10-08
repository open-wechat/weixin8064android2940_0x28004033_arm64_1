package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class cq extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nr f106268d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cq(nr nrVar) {
        super(0);
        this.f106268d = nrVar;
    }

    @Override // di5.a
    public Object invoke() {
        yt4.n0 n0Var = (yt4.n0) bv4.n0.c(yt4.n0.class);
        yt4.h0 h0Var = yt4.h0.LOCAION;
        yt4.g0 g0Var = yt4.g0.f439604o;
        nr nrVar = this.f106268d;
        if (!((yt4.e1) n0Var).ga(h0Var, g0Var, new aq(nrVar))) {
            int i16 = nr.C1;
            nrVar.getClass();
            nrVar.f107614p1 = null;
            ah0.v.K("Finder.LiveInputPlugin_requestLbs", true, new bq(nrVar));
        }
        return oh5.f0.f319900a;
    }
}
