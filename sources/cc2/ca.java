package cc2;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class ca extends dc2.g {

    /* renamed from: j */
    public static final ba f22142j = new ba(null);

    /* renamed from: h */
    public final int f22143h;

    /* renamed from: i */
    public final String f22144i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ca(p8 helper, int i16) {
        super(helper, i16);
        kotlin.jvm.internal.o.g(helper, "helper");
        this.f22143h = helper.f22543o;
        this.f22144i = "";
    }

    @Override // dc2.e
    public String g() {
        return this.f22144i;
    }

    @Override // dc2.e
    public boolean l() {
        md2.k4 k4Var = md2.k4.f304092a;
        p8 p8Var = this.f209953a;
        tb2.e buContext = p8Var.f22517b;
        kotlin.jvm.internal.o.g(buContext, "buContext");
        boolean zY = ah0.v.y(((zd2.v0) buContext.a(zd2.v0.class)).G1, 67108864);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "[isDisableContactSwitch] isDisable = " + zY + ", flag = " + ((zd2.v0) buContext.a(zd2.v0.class)).G1, null);
        if (zY) {
            return false;
        }
        e8 e8Var = p8Var.f22525f;
        return e8Var != null && e8Var.f22201b;
    }

    @Override // dc2.g
    public void s(p8 p8Var, tw4.g4 menu) throws JSONException, Resources.NotFoundException {
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        kotlin.jvm.internal.o.g(menu, "menu");
        String string = ((zd2.v0) p8Var.c(zd2.v0.class)).x4().getString(0);
        if (string == null) {
            string = "";
        }
        String str = string;
        String string2 = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.eio, str);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        menu.g(this.f22143h, p8.b(p8Var, string2, str, 0, 4, null), R.raw.icons_outlined_exchange);
        c7.f22139a.c(2, 1, null);
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0 p0Var = (yc2.p0) mVarC;
        yc2.q3 q3Var = yc2.q3.f434381s2;
        lf0.g gVar = new lf0.g();
        gVar.h("type", "1");
        gVar.h(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "1");
        yc2.p0.Ma(p0Var, q3Var, gVar.toString(), 0L, null, null, null, null, null, 252, null);
    }

    @Override // dc2.g
    public int u() {
        return this.f22143h;
    }

    @Override // dc2.g
    public void x(p8 p8Var) throws JSONException, Resources.NotFoundException {
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        c7.f22139a.c(2, 2, null);
        f22142j.a(p8Var.f22521d, "onItemClicked");
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0 p0Var = (yc2.p0) mVarC;
        yc2.q3 q3Var = yc2.q3.f434381s2;
        lf0.g gVar = new lf0.g();
        gVar.h("type", "2");
        gVar.h(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "1");
        yc2.p0.Ma(p0Var, q3Var, gVar.toString(), 0L, null, null, null, null, null, 252, null);
    }
}
