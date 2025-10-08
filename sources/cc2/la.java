package cc2;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.oj;
import org.json.JSONException;
import pp2.qa;
import qb2.nc;

/* loaded from: classes.dex */
public final class la extends dc2.g {

    /* renamed from: h, reason: collision with root package name */
    public final int f22432h;

    /* renamed from: i, reason: collision with root package name */
    public final String f22433i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public la(p8 helper, int i16) {
        super(helper, i16);
        kotlin.jvm.internal.o.g(helper, "helper");
        this.f22432h = helper.f22561x;
        this.f22433i = "";
    }

    @Override // dc2.e
    public String g() {
        return this.f22433i;
    }

    @Override // dc2.e
    public boolean l() {
        return true;
    }

    @Override // dc2.g
    public void s(p8 p8Var, tw4.g4 menu) throws JSONException, Resources.NotFoundException {
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        kotlin.jvm.internal.o.g(menu, "menu");
        menu.g(this.f22432h, com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.gyz), R.raw.finder_live_dislike);
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa.w4((qa) mVarC, yc2.r1.L1, ph5.c1.k(new oh5.l("liveId", String.valueOf(((zd2.x0) p8Var.c(zd2.x0.class)).f444317q.getLong(0))), new oh5.l("feedId", String.valueOf(((zd2.x0) p8Var.c(zd2.x0.class)).f444313m)), new oh5.l("panel_sence", "3")), null, null, null, null, false, 124, null);
        c7.f22139a.c(5, 1, null);
    }

    @Override // dc2.g
    public int u() {
        return this.f22432h;
    }

    @Override // dc2.g
    public void x(p8 p8Var) {
        d7 d7Var;
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        com.tencent.mm.sdk.platformtools.m2.j(p8Var.f22515a, "share2Friend isLandscape:" + p8Var.h(), null);
        if (!p8Var.h() || (oj.A() && !oj.Q())) {
            z(p8Var);
            p8Var.j(aj0.b.V2, null);
            return;
        }
        p8Var.j(aj0.b.V2, null);
        e8 e8Var = p8Var.f22525f;
        if (e8Var == null || (d7Var = e8Var.f22200a) == null) {
            return;
        }
        ((m8) d7Var).b(new ia(this, p8Var));
    }

    public final void z(p8 p8Var) {
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        c7.f22139a.c(5, 2, null);
        nc ncVar = nc.f334681a;
        ei0.v0 v0Var = nc.f334685c;
        if (v0Var != null && v0Var.V()) {
            tw4.u7.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, R.string.e2h, 1).show();
            return;
        }
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa.j5((qa) mVarC, yc2.q1.S1, ph5.c1.k(new oh5.l("liveId", String.valueOf(((zd2.x0) p8Var.c(zd2.x0.class)).f444317q.getLong(0))), new oh5.l("feedId", String.valueOf(((zd2.x0) p8Var.c(zd2.x0.class)).f444313m)), new oh5.l("panel_sence", "3")), null, null, null, null, false, 124, null);
        zd2.x0 x0Var = (zd2.x0) p8Var.c(zd2.x0.class);
        long j16 = x0Var.f444313m;
        String str = x0Var.f444321u;
        MMActivity activity = p8Var.f22521d;
        kotlin.jvm.internal.o.g(activity, "activity");
        ma5.g gVarJ = new rb2.m0(j16, str, 1, 0, ((jz) ((pp2.k9) d05.z.f207384a.a(activity).c(pp2.k9.class))).J3(), 1).j();
        gVarJ.K(new ka(p8Var));
        gVarJ.m(activity);
    }
}
