package cc2;

import android.content.res.Resources;
import android.os.Bundle;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class s8 extends dc2.g {

    /* renamed from: h, reason: collision with root package name */
    public final int f22636h;

    /* renamed from: i, reason: collision with root package name */
    public final String f22637i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s8(p8 helper, int i16) {
        super(helper, i16);
        kotlin.jvm.internal.o.g(helper, "helper");
        this.f22636h = helper.f22537l;
        this.f22637i = "";
    }

    @Override // dc2.e
    public String g() {
        return this.f22637i;
    }

    @Override // dc2.e
    public boolean l() {
        return !((zd2.v0) this.f209953a.c(zd2.v0.class)).D1;
    }

    @Override // dc2.g
    public void s(p8 p8Var, tw4.g4 menu) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        kotlin.jvm.internal.o.g(menu, "menu");
        String string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.dy5);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        menu.g(this.f22636h, string, R.raw.finder_icons_screen_clear);
    }

    @Override // dc2.g
    public int u() {
        return this.f22636h;
    }

    @Override // dc2.g
    public void x(p8 p8Var) {
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        ((zd2.v0) p8Var.c(zd2.v0.class)).D1 = true;
        Bundle bundle = new Bundle();
        bundle.putBoolean("PARAM_FINDER_LIVE_SCREEN_CLEAR", ((zd2.v0) p8Var.c(zd2.v0.class)).D1);
        p8Var.j(aj0.b.S2, bundle);
        if (p8Var.f22519c == 0) {
            ((yc2.p0) bv4.n0.c(yc2.p0.class)).Jb(((zd2.v0) p8Var.c(zd2.v0.class)).D1 ? yc2.k1.f434059g : yc2.k1.f434058f);
        }
    }
}
