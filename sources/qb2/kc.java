package qb2;

/* loaded from: classes3.dex */
public final class kc extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final kc f334577d = new kc();

    public kc() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        oh5.f0 f0Var;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = nc.f334687d;
        com.tencent.mm.plugin.finder.live.view.t1 t1Var = k0Var instanceof com.tencent.mm.plugin.finder.live.view.t1 ? (com.tencent.mm.plugin.finder.live.view.t1) k0Var : null;
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        if (t1Var != null) {
            aj0.c.e(t1Var, aj0.b.O4, null, 2, null);
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderLiveService", "updateAnchorLinkList, curLiveLayout is null!", null);
        }
        return f0Var2;
    }
}
