package cc2;

import com.tencent.mm.R;
import org.json.JSONException;
import wq4.ox3;

/* loaded from: classes.dex */
public final class ha extends dc2.g {

    /* renamed from: h, reason: collision with root package name */
    public final int f22300h;

    /* renamed from: i, reason: collision with root package name */
    public final String f22301i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ha(p8 helper, int i16) {
        super(helper, i16);
        kotlin.jvm.internal.o.g(helper, "helper");
        this.f22300h = helper.A;
        this.f22301i = "";
    }

    @Override // dc2.e
    public String g() {
        return this.f22301i;
    }

    @Override // dc2.e
    public boolean l() {
        p8 p8Var = this.f209953a;
        if (((zd2.w0) p8Var.c(zd2.w0.class)).B3()) {
            md2.k4 k4Var = md2.k4.f304092a;
            if (!k4Var.A1() && !k4Var.Y1(((zd2.x0) p8Var.c(zd2.x0.class)).f444318r)) {
                return true;
            }
        }
        return false;
    }

    @Override // dc2.g
    public void s(p8 p8Var, tw4.g4 menu) throws JSONException {
        String string;
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        kotlin.jvm.internal.o.g(menu, "menu");
        menu.b(this.f22300h, R.string.egf, R.raw.finder_live_ticket_icon_in_live);
        ox3 ox3Var = (ox3) ((zd2.x0) p8Var.c(zd2.x0.class)).f444317q.getCustom(47);
        if (ox3Var == null || (string = ox3Var.getString(1)) == null) {
            string = "";
        }
        ((yc2.p0) bv4.n0.c(yc2.p0.class)).Zd(3, string);
    }

    @Override // dc2.g
    public int u() {
        return this.f22300h;
    }

    @Override // dc2.g
    public void x(p8 p8Var) {
        d7 d7Var;
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        e8 e8Var = p8Var.f22525f;
        if (e8Var == null || (d7Var = e8Var.f22200a) == null) {
            return;
        }
        d7.a(d7Var, null, null, new ga(p8Var, this, null), 3, null);
    }
}
