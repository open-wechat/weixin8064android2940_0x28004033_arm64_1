package ba2;

import com.tencent.mm.sdk.platformtools.m2;
import i72.y2;
import qb2.h4;
import qb2.yc;
import zd2.d4;

/* loaded from: classes3.dex */
public final class h1 implements da2.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j1 f13761a;

    public h1(j1 j1Var) {
        this.f13761a = j1Var;
    }

    @Override // da2.b
    public com.tencent.mm.plugin.finder.live.plugin.i a() {
        return this.f13761a.f13769h.a();
    }

    @Override // da2.b
    public void d(yc battleData, di5.l lVar) {
        Boolean boolValueOf;
        kotlin.jvm.internal.o.g(battleData, "battleData");
        j1 j1Var = this.f13761a;
        h4 h4Var = ((d4) j1Var.f13769h.m().a(d4.class)).Y;
        Boolean boolValueOf2 = h4Var != null ? Boolean.valueOf(h4Var.i()) : null;
        n92.c cVar = j1Var.f13769h;
        h4 h4Var2 = ((d4) cVar.m().a(d4.class)).Y;
        int i16 = 1;
        if (h4Var2 != null) {
            boolValueOf = Boolean.valueOf(h4Var2.f334438e == 7);
        } else {
            boolValueOf = null;
        }
        int i17 = uk.b.f373543a;
        m2.j("VisitorPkPanelWidget", "onLaunchVisitorBattle isBattleFinish: " + boolValueOf2 + " isBattlePublicityFinish: " + boolValueOf, null);
        y2 y2Var = (y2) cVar.getController(y2.class);
        if (y2Var != null) {
            Boolean bool = Boolean.TRUE;
            if (!kotlin.jvm.internal.o.b(boolValueOf2, bool) && !kotlin.jvm.internal.o.b(boolValueOf, bool)) {
                i16 = 2;
            }
            y2Var.Q3(i16, battleData, new g1(lVar, j1Var));
        }
    }
}
