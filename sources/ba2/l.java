package ba2;

import com.tencent.mm.sdk.platformtools.m2;
import i72.u1;
import qb2.h4;
import zd2.d4;
import zd2.p2;

/* loaded from: classes3.dex */
public final class l implements da2.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f13798a;

    public l(n nVar) {
        this.f13798a = nVar;
    }

    @Override // da2.b
    public com.tencent.mm.plugin.finder.live.plugin.i a() {
        return this.f13798a.f13811h.a();
    }

    @Override // da2.b
    public void c(qb2.m battleData, di5.l lVar) {
        Boolean boolValueOf;
        kotlin.jvm.internal.o.g(battleData, "battleData");
        n nVar = this.f13798a;
        h4 h4Var = ((d4) nVar.f13811h.m().a(d4.class)).Y;
        Boolean boolValueOf2 = h4Var != null ? Boolean.valueOf(h4Var.i()) : null;
        n92.c cVar = nVar.f13811h;
        h4 h4Var2 = ((d4) cVar.m().a(d4.class)).Y;
        int i16 = 1;
        boolean z16 = false;
        if (h4Var2 != null) {
            boolValueOf = Boolean.valueOf(h4Var2.f334438e == 7);
        } else {
            boolValueOf = null;
        }
        int i17 = uk.b.f373543a;
        m2.j("VisitorPkPanelWidget", "onLaunchVisitorBattle isBattleFinish: " + boolValueOf2 + " isBattlePublicityFinish: " + boolValueOf, null);
        h4 h4Var3 = ((d4) cVar.m().a(d4.class)).Y;
        if (h4Var3 != null && h4Var3.g()) {
            z16 = true;
        }
        if (!z16) {
            Boolean bool = Boolean.TRUE;
            if (kotlin.jvm.internal.o.b(boolValueOf2, bool) || kotlin.jvm.internal.o.b(boolValueOf, bool)) {
                cVar.c(battleData, new j(lVar, nVar));
                return;
            }
        }
        u1 u1Var = (u1) cVar.getController(u1.class);
        if (u1Var != null) {
            Boolean bool2 = Boolean.TRUE;
            if (!kotlin.jvm.internal.o.b(boolValueOf2, bool2) && !kotlin.jvm.internal.o.b(boolValueOf, bool2)) {
                i16 = 2;
            }
            k kVar = new k(lVar, nVar);
            ((p2) u1Var.business(p2.class)).f443991u = battleData;
            ld2.u.d(u1Var, null, null, new i72.j1(u1Var, battleData, i16, kVar, null), 3, null);
        }
    }
}
