package cc2;

import com.tencent.mm.R;
import org.json.JSONException;
import wq4.az2;
import wq4.gk1;

/* loaded from: classes.dex */
public final class o0 extends dc2.g {

    /* renamed from: h */
    public final String f22476h;

    /* renamed from: i */
    public final String f22477i;

    /* renamed from: j */
    public final int f22478j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(p8 helper, int i16) {
        super(helper, i16);
        kotlin.jvm.internal.o.g(helper, "helper");
        this.f22476h = "AnchorGameAngleOption";
        this.f22477i = "";
        this.f22478j = helper.Q;
    }

    @Override // dc2.e
    public String g() {
        return this.f22477i;
    }

    @Override // dc2.e
    public boolean l() throws JSONException {
        p8 p8Var = this.f209953a;
        boolean z16 = ((zd2.v0) p8Var.c(zd2.v0.class)).N2 && ((zd2.v0) p8Var.c(zd2.v0.class)).M2 != null && ((zd2.v0) p8Var.c(zd2.v0.class)).P4 && !((zd2.x0) p8Var.c(zd2.x0.class)).R3();
        com.tencent.mm.sdk.platformtools.m2.j(this.f22476h, "canshow3d: " + ((zd2.v0) p8Var.c(zd2.v0.class)).N2 + ", info: " + ((zd2.v0) p8Var.c(zd2.v0.class)).M2, null);
        if (z16) {
            gk1 gk1Var = ((zd2.v0) p8Var.c(zd2.v0.class)).f444216s2;
            com.tencent.mm.plugin.finder.assist.b3 b3Var = com.tencent.mm.plugin.finder.assist.b3.f96532a;
            tb2.e eVar = p8Var.f22517b;
            md2.k4 k4Var = md2.k4.f304092a;
            az2 az2Var = ((zd2.v0) p8Var.c(zd2.v0.class)).V5;
            b3Var.o(eVar, 1, k4Var.i3(az2Var != null ? az2Var.getInteger(2) : 0), gk1Var != null ? gk1Var.getString(2) : null);
        }
        return z16;
    }

    @Override // dc2.g
    public void s(p8 p8Var, tw4.g4 menu) {
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        kotlin.jvm.internal.o.g(menu, "menu");
        o(menu, this.f22478j, R.string.d21, R.raw.icons_outlined_perspective);
    }

    @Override // dc2.g
    public int u() {
        return this.f22478j;
    }

    @Override // dc2.g
    public void x(p8 p8Var) throws JSONException {
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        md2.k4 k4Var = md2.k4.f304092a;
        k4Var.d3();
        gk1 gk1Var = ((zd2.v0) p8Var.c(zd2.v0.class)).f444216s2;
        com.tencent.mm.plugin.finder.assist.b3 b3Var = com.tencent.mm.plugin.finder.assist.b3.f96532a;
        az2 az2Var = ((zd2.v0) p8Var.c(zd2.v0.class)).V5;
        b3Var.o(p8Var.f22517b, 2, k4Var.i3(az2Var != null ? az2Var.getInteger(2) : 0), gk1Var != null ? gk1Var.getString(2) : null);
    }
}
