package cc2;

import com.tencent.mm.R;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class fa extends dc2.g {

    /* renamed from: h, reason: collision with root package name */
    public final int f22252h;

    /* renamed from: i, reason: collision with root package name */
    public final String f22253i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fa(p8 helper, int i16) {
        super(helper, i16);
        kotlin.jvm.internal.o.g(helper, "helper");
        this.f22252h = helper.B;
        this.f22253i = "";
    }

    @Override // dc2.e
    public String g() {
        return this.f22253i;
    }

    @Override // dc2.e
    public boolean l() {
        p8 p8Var = this.f209953a;
        zd2.f6 f6Var = (zd2.f6) p8Var.c(zd2.f6.class);
        return (f6Var.f443777f && f6Var.f443779h) && !md2.k4.f304092a.Y1(((zd2.x0) p8Var.c(zd2.x0.class)).f444318r);
    }

    @Override // dc2.g
    public void s(p8 p8Var, tw4.g4 menu) throws JSONException {
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        kotlin.jvm.internal.o.g(menu, "menu");
        boolean zD5 = ((zd2.v0) p8Var.c(zd2.v0.class)).d5();
        boolean zB = kotlin.jvm.internal.o.b(((zd2.f6) p8Var.c(zd2.f6.class)).f443778g.getValue(), Boolean.TRUE);
        p8 p8Var2 = this.f209953a;
        int i16 = this.f22252h;
        if (zB) {
            menu.l(i16, p8Var2.f22521d.getResources().getString(R.string.efu), R.raw.finder_subtitle_off, zD5);
        } else {
            menu.l(i16, p8Var2.f22521d.getResources().getString(R.string.efv), R.raw.finder_subtitle_on, zD5);
        }
        c7.f22139a.c(6, 1, null);
    }

    @Override // dc2.g
    public int u() {
        return this.f22252h;
    }

    @Override // dc2.g
    public void x(p8 p8Var) throws JSONException {
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        c7.f22139a.c(6, 2, null);
        boolean zB = kotlin.jvm.internal.o.b(((zd2.f6) p8Var.c(zd2.f6.class)).f443778g.getValue(), Boolean.TRUE);
        ((zd2.f6) p8Var.c(zd2.f6.class)).f443778g.postValue(Boolean.valueOf(!zB));
        tw4.u7.h(this.f209953a.f22521d, zB ? com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.dah) : com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.dai));
    }
}
