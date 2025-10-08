package com.tencent.mm.plugin.magicbrush;

/* loaded from: classes5.dex */
public final class s5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final s5 f139383d = new s5();

    public s5() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        nk0.i iVar = (nk0.i) ((oh5.n) ((nk0.n) ((ok0.q) bv4.n0.c(ok0.q.class))).f312474e).getValue();
        kotlin.jvm.internal.o.e(iVar, "null cannot be cast to non-null type com.tencent.mm.plugin.magicbrush.api.IMBPluginProvider");
        oh5.l lVar = new oh5.l("MagicSclPublicService", iVar);
        fy.j jVar = (fy.j) ((oh5.n) ((fy.n) ((ey.m) bv4.n0.c(ey.m.class))).f234017d).getValue();
        kotlin.jvm.internal.o.e(jVar, "null cannot be cast to non-null type com.tencent.mm.plugin.magicbrush.api.IMBPluginProvider");
        return ph5.c1.h(lVar, new oh5.l("MagicEcsPublicService", jVar));
    }
}
