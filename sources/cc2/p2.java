package cc2;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.view.kc;
import pp2.qa;
import qb2.dd;
import qb2.nc;

/* loaded from: classes.dex */
public final class p2 extends dc2.g {

    /* renamed from: h */
    public final int f22502h;

    /* renamed from: i */
    public final String f22503i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p2(p8 helper, int i16) {
        super(helper, i16);
        kotlin.jvm.internal.o.g(helper, "helper");
        this.f22502h = helper.f22549r;
        this.f22503i = "anchorlive.more.pauselive";
    }

    @Override // dc2.e
    public String g() {
        return this.f22503i;
    }

    @Override // dc2.e
    public boolean l() {
        if (((zd2.v0) this.f209953a.c(zd2.v0.class)).P4) {
            return false;
        }
        return th0.q.Q1 != null;
    }

    @Override // dc2.g
    public void s(p8 p8Var, tw4.g4 menu) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        kotlin.jvm.internal.o.g(menu, "menu");
        String string = p8Var.f22521d.getResources().getString(R.string.e3t);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        p(menu, this.f22502h, string, R.raw.finder_icons_filled_pause);
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa.w4((qa) mVarC, yc2.r1.D, ((yc2.h0) bv4.n0.c(yc2.h0.class)).Ia(yc2.p1.f434240f), null, null, null, null, false, 124, null);
    }

    @Override // dc2.g
    public int u() {
        return this.f22502h;
    }

    @Override // dc2.g
    public void x(p8 p8Var) throws Resources.NotFoundException {
        d7 d7Var;
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa.j5((qa) mVarC, yc2.q1.f434335y, ((yc2.h0) bv4.n0.c(yc2.h0.class)).Ia(yc2.p1.f434240f), null, null, null, null, false, 124, null);
        th0.q qVarE = nc.f334681a.e();
        String str = p8Var.f22515a;
        if (qVarE == null) {
            com.tencent.mm.sdk.platformtools.m2.e(str, "pauseLive wasn't anchor!", null);
            return;
        }
        kotlin.jvm.internal.o.f(((zd2.d4) p8Var.c(zd2.d4.class)).f443714w, "<get-audienceLinkMicUserList>(...)");
        if (!(!r3.isEmpty()) && ((zd2.d4) p8Var.c(zd2.d4.class)).f443706s.size() <= 0) {
            dd ddVarF = p8Var.f();
            if (ddVarF != null) {
                ((qb2.e4) ddVarF).Y(1, 0, new o2(p8Var));
                return;
            }
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j(str, "pauseLive mick linking!", null);
        e8 e8Var = p8Var.f22525f;
        if (e8Var == null || (d7Var = e8Var.f22200a) == null) {
            return;
        }
        kc kcVar = ((m8) d7Var).f22446a.f208501e;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = kcVar instanceof com.tencent.mm.plugin.finder.live.view.k0 ? (com.tencent.mm.plugin.finder.live.view.k0) kcVar : null;
        if (k0Var != null) {
            k0Var.showAlertDialog(p8Var.f22521d, "", com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.e3q), "");
        }
    }
}
