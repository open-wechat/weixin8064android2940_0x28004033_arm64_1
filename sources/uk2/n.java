package uk2;

import com.tencent.mm.plugin.finder.live.view.FinderLiveVisitorPluginLayout;
import dz0.pa;
import md2.k4;
import qb2.ge;

/* loaded from: classes3.dex */
public final class n extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f373785d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(h1 h1Var) {
        super(2);
        this.f373785d = h1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        j11.w0 bundle = (j11.w0) obj2;
        kotlin.jvm.internal.o.g(bundle, "bundle");
        h1 h1Var = this.f373785d;
        h1Var.q();
        com.tencent.mm.plugin.finder.live.plugin.i iVar = h1Var.f373700h;
        boolean z16 = iVar != null && iVar.v0();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveShoppingListPlugin", "openHalfScreenMiniprogram isLandscape:" + z16, null);
        if (!z16 || k4.f304092a.B1()) {
            h1Var.E(bundle);
        } else if (iVar != null) {
            com.tencent.mm.plugin.finder.live.plugin.i.q1(iVar, "PORTRAIT_ACTION_HALF_SCREEN_MINIPRO", bundle, 0, 4, null);
        }
        j11.p0 p0Var = bundle.f275965i;
        ge geVar = p0Var instanceof ge ? (ge) p0Var : null;
        String strT = ah0.v.t(geVar != null ? geVar.f334400e : 0L);
        if (iIntValue == 1) {
            pa paVar = (pa) bv4.n0.c(pa.class);
            com.tencent.mm.plugin.finder.live.view.k0 k0VarR0 = iVar != null ? iVar.R0() : null;
            FinderLiveVisitorPluginLayout finderLiveVisitorPluginLayout = k0VarR0 instanceof FinderLiveVisitorPluginLayout ? (FinderLiveVisitorPluginLayout) k0VarR0 : null;
            ((dz0.d2) paVar).yc(finderLiveVisitorPluginLayout != null ? finderLiveVisitorPluginLayout.getReportObj() : null, 18054, k4.m0(k4.f304092a, h1Var.f373698f, 28, strT, 0, 8, null));
        } else if (iIntValue == 2) {
            pa paVar2 = (pa) bv4.n0.c(pa.class);
            com.tencent.mm.plugin.finder.live.view.k0 k0VarR02 = iVar != null ? iVar.R0() : null;
            FinderLiveVisitorPluginLayout finderLiveVisitorPluginLayout2 = k0VarR02 instanceof FinderLiveVisitorPluginLayout ? (FinderLiveVisitorPluginLayout) k0VarR02 : null;
            ((dz0.d2) paVar2).yc(finderLiveVisitorPluginLayout2 != null ? finderLiveVisitorPluginLayout2.getReportObj() : null, 18054, k4.m0(k4.f304092a, h1Var.f373698f, 27, strT, 0, 8, null));
        }
        return oh5.f0.f319900a;
    }
}
