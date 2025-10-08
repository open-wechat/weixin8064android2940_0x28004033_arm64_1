package cc2;

import com.tencent.mm.R;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class d4 extends dc2.g {

    /* renamed from: h */
    public final String f22156h;

    /* renamed from: i */
    public final int f22157i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d4(p8 helper, int i16) {
        super(helper, i16);
        kotlin.jvm.internal.o.g(helper, "helper");
        this.f22156h = "anchorlive.bottom.tools.vote";
        this.f22157i = helper.R;
    }

    @Override // dc2.e
    public String g() {
        return this.f22156h;
    }

    @Override // dc2.e
    public boolean l() throws JSONException {
        boolean z16 = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("FinderLiveVotingSwitch", 0) == 1;
        boolean zY = ah0.v.y(((zd2.v0) this.f209953a.c(zd2.v0.class)).G1, 131072);
        if (!z16 || zY) {
            return false;
        }
        xc2.e.f422337a.j(this.f22156h, false);
        return true;
    }

    @Override // dc2.g
    public void s(p8 p8Var, tw4.g4 menu) {
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        kotlin.jvm.internal.o.g(menu, "menu");
        o(menu, this.f22157i, R.string.ej_, R.raw.icons_outlined_live_vote);
    }

    @Override // dc2.g
    public int u() {
        return this.f22157i;
    }

    @Override // dc2.g
    public void x(p8 p8Var) {
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        if (((zd2.v0) this.f209953a.c(zd2.v0.class)).O5 != null) {
            aj0.c.e(p8Var.f22523e, aj0.b.f3785n2, null, 2, null);
        } else {
            zd2.x0 x0Var = (zd2.x0) p8Var.c(zd2.x0.class);
            md2.k4.f304092a.o1(p8Var.f22521d, x0Var.f444317q.getLong(0), x0Var.f444313m, x0Var.f444321u, ((zd2.v0) p8Var.c(zd2.v0.class)).f444185n);
        }
        xc2.e.b(xc2.e.f422337a, this.f22156h, false, false, 6, null);
    }
}
