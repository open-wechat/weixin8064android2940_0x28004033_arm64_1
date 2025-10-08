package cc2;

import android.os.Bundle;
import com.tencent.mm.R;
import qb2.nc;

/* loaded from: classes.dex */
public final class j9 extends dc2.g {

    /* renamed from: h, reason: collision with root package name */
    public final int f22365h;

    /* renamed from: i, reason: collision with root package name */
    public final String f22366i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j9(p8 helper, int i16) {
        super(helper, i16);
        kotlin.jvm.internal.o.g(helper, "helper");
        this.f22365h = helper.O;
        this.f22366i = "";
    }

    @Override // dc2.e
    public String g() {
        return this.f22366i;
    }

    @Override // dc2.e
    public boolean l() {
        p8 p8Var = this.f209953a;
        return (!((zd2.v0) p8Var.c(zd2.v0.class)).R3() || ((zd2.x0) p8Var.c(zd2.x0.class)).S3() || md2.k4.f304092a.Y1(((zd2.x0) p8Var.c(zd2.x0.class)).f444318r)) ? false : true;
    }

    @Override // dc2.g
    public void s(p8 p8Var, tw4.g4 menu) {
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        kotlin.jvm.internal.o.g(menu, "menu");
        StringBuilder sb6 = new StringBuilder("link mic state ");
        p8 p8Var2 = this.f209953a;
        sb6.append(((zd2.d4) p8Var2.c(zd2.d4.class)).C);
        com.tencent.mm.sdk.platformtools.m2.j(p8Var.f22515a, sb6.toString(), null);
        nc ncVar = nc.f334681a;
        ei0.v0 v0Var = nc.f334685c;
        boolean z16 = true;
        if (!(v0Var != null && v0Var.V())) {
            zd2.g0 g0Var = (zd2.g0) p8Var2.c(zd2.g0.class);
            if (!(((zd2.v0) g0Var.business(zd2.v0.class)).c5() && !((zd2.g0) g0Var.business(zd2.g0.class)).B3()) && !((zd2.d4) p8Var2.c(zd2.d4.class)).p4()) {
                z16 = false;
            }
        }
        boolean zD5 = ((zd2.v0) p8Var.c(zd2.v0.class)).d5();
        int i16 = this.f22365h;
        if (zD5) {
            menu.l(i16, p8Var2.f22521d.getResources().getString(R.string.dyb), R.raw.icons_outlined_eyes_on, z16);
        } else {
            menu.l(i16, p8Var2.f22521d.getResources().getString(R.string.f47583dy0), R.raw.icons_outlined_listen_mode, z16);
        }
    }

    @Override // dc2.g
    public int u() {
        return this.f22365h;
    }

    @Override // dc2.g
    public void x(p8 p8Var) {
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        aj0.b bVar = aj0.b.V3;
        Bundle bundle = new Bundle();
        if (((zd2.v0) p8Var.c(zd2.v0.class)).d5()) {
            bv4.m mVarC = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            yc2.p0 p0Var = (yc2.p0) mVarC;
            yc2.q3 q3Var = yc2.q3.R1;
            lf0.g gVar = new lf0.g();
            gVar.h("type", "2");
            gVar.h("operate_way", "1");
            String string = gVar.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            yc2.p0.Ma(p0Var, q3Var, wk5.i0.r(string, ",", ";", false), 0L, null, null, null, null, null, 252, null);
            bundle.putBoolean("PARAM_FINDER_LIVE_ONLY_AUDIO_MODE_SWITCH", false);
        } else {
            bv4.m mVarC2 = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            yc2.p0 p0Var2 = (yc2.p0) mVarC2;
            yc2.q3 q3Var2 = yc2.q3.R1;
            lf0.g gVar2 = new lf0.g();
            gVar2.h("type", "1");
            gVar2.h("operate_way", "1");
            String string2 = gVar2.toString();
            kotlin.jvm.internal.o.f(string2, "toString(...)");
            yc2.p0.Ma(p0Var2, q3Var2, wk5.i0.r(string2, ",", ";", false), 0L, null, null, null, null, null, 252, null);
            bundle.putBoolean("PARAM_FINDER_LIVE_ONLY_AUDIO_MODE_SWITCH", true);
        }
        p8Var.j(bVar, bundle);
    }
}
