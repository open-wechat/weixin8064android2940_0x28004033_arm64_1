package cc2;

import com.tencent.mm.R;
import org.json.JSONException;
import wq4.ux1;

/* loaded from: classes.dex */
public final class q9 extends dc2.g {

    /* renamed from: h, reason: collision with root package name */
    public final int f22590h;

    /* renamed from: i, reason: collision with root package name */
    public final String f22591i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q9(p8 helper, int i16) {
        super(helper, i16);
        kotlin.jvm.internal.o.g(helper, "helper");
        this.f22590h = helper.I;
        this.f22591i = "";
    }

    @Override // dc2.e
    public String g() {
        return this.f22591i;
    }

    @Override // dc2.e
    public boolean l() {
        return md2.k4.f304092a.m2(((zd2.v0) this.f209953a.c(zd2.v0.class)).U);
    }

    @Override // dc2.g
    public void s(p8 p8Var, tw4.g4 menu) throws JSONException {
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        kotlin.jvm.internal.o.g(menu, "menu");
        menu.k(this.f22590h, com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.ei8), R.raw.icons_outlined_promotion_mini_app, com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.FG_0), md2.k4.f304092a.t(p8Var.f22517b), ((zd2.v0) p8Var.c(zd2.v0.class)).T);
        ((zd2.v0) p8Var.c(zd2.v0.class)).T = false;
        c7.f22139a.c(3, 1, null);
    }

    @Override // dc2.g
    public int u() {
        return this.f22590h;
    }

    @Override // dc2.g
    public void x(p8 p8Var) throws JSONException {
        d7 d7Var;
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        c7.f22139a.c(3, 2, null);
        if (!p8Var.h()) {
            ux1 ux1Var = ((zd2.v0) p8Var.c(zd2.v0.class)).U;
            if (ux1Var != null) {
                md2.k4.f304092a.q2(ux1Var, "clickVisitorPromotionMiniApp", p8Var.f22521d);
                return;
            }
            return;
        }
        e8 e8Var = p8Var.f22525f;
        if (e8Var == null || (d7Var = e8Var.f22200a) == null) {
            return;
        }
        ((m8) d7Var).b(new p9(p8Var));
    }
}
