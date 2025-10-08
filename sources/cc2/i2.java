package cc2;

import android.content.res.Resources;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import pp2.qa;
import wq4.hu1;

/* loaded from: classes.dex */
public final class i2 extends dc2.g {

    /* renamed from: h */
    public final int f22310h;

    /* renamed from: i */
    public final String f22311i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i2(p8 helper, int i16) {
        super(helper, i16);
        kotlin.jvm.internal.o.g(helper, "helper");
        this.f22310h = helper.f22547q;
        this.f22311i = k() ? "anchorlive.more.silent" : "startlive.more.silent";
    }

    @Override // dc2.e
    public String g() {
        return this.f22311i;
    }

    @Override // dc2.e
    public boolean l() {
        return true;
    }

    @Override // dc2.g
    public void s(p8 p8Var, tw4.g4 menu) throws Resources.NotFoundException {
        String string;
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        kotlin.jvm.internal.o.g(menu, "menu");
        md2.k4 k4Var = md2.k4.f304092a;
        if (k4Var.A1() && !k4Var.B1()) {
            return;
        }
        boolean zK = k();
        int i16 = R.raw.icons_outlined_mic_on;
        if (!zK) {
            if (k4Var.T1((hu1) ((kotlinx.coroutines.flow.g3) ((zd2.z0) this.f209953a.c(zd2.z0.class)).f444362f).getValue())) {
                return;
            }
            tb2.e eVar = p8Var.f22517b;
            boolean z16 = eVar != null && ((zd2.v0) eVar.a(zd2.v0.class)).G4;
            MMActivity mMActivity = p8Var.f22521d;
            if (z16) {
                string = mMActivity.getResources().getString(R.string.dwx);
                kotlin.jvm.internal.o.f(string, "getString(...)");
                bv4.m mVarC = bv4.n0.c(yc2.h0.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                qa.w4((qa) mVarC, yc2.r1.C, ((yc2.h0) bv4.n0.c(yc2.h0.class)).Ia(yc2.p1.f434239e), null, null, null, null, false, 124, null);
            } else {
                string = mMActivity.getResources().getString(R.string.dxy);
                kotlin.jvm.internal.o.f(string, "getString(...)");
                bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
                kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                qa.w4((qa) mVarC2, yc2.r1.A, ((yc2.h0) bv4.n0.c(yc2.h0.class)).Ia(yc2.p1.f434239e), null, null, null, null, false, 124, null);
                i16 = R.raw.icons_outlined_mic_off;
            }
            p(menu, p8Var.f22547q, string, i16);
            return;
        }
        if (!((zd2.v0) p8Var.c(zd2.v0.class)).P4 || ((zd2.x0) p8Var.c(zd2.x0.class)).R3()) {
            if (di0.b.T1 != null) {
                return;
            }
            boolean z17 = ((zd2.v0) p8Var.c(zd2.v0.class)).G4;
            int i17 = this.f22310h;
            if (z17) {
                String string2 = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.dwx);
                kotlin.jvm.internal.o.f(string2, "getString(...)");
                p(menu, i17, string2, R.raw.icons_outlined_mic_on);
                bv4.m mVarC3 = bv4.n0.c(yc2.h0.class);
                kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
                qa.w4((qa) mVarC3, yc2.r1.C, ((yc2.h0) bv4.n0.c(yc2.h0.class)).Ia(yc2.p1.f434240f), null, null, null, null, false, 124, null);
                return;
            }
            String string3 = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.dxy);
            kotlin.jvm.internal.o.f(string3, "getString(...)");
            p(menu, i17, string3, R.raw.icons_outlined_mic_off);
            bv4.m mVarC4 = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC4, "getService(...)");
            qa.w4((qa) mVarC4, yc2.r1.A, ((yc2.h0) bv4.n0.c(yc2.h0.class)).Ia(yc2.p1.f434240f), null, null, null, null, false, 124, null);
        }
    }

    @Override // dc2.g
    public int u() {
        return this.f22310h;
    }

    @Override // dc2.g
    public void x(p8 p8Var) {
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        boolean zK = k();
        MMActivity mMActivity = p8Var.f22521d;
        if (zK) {
            if (((zd2.v0) p8Var.c(zd2.v0.class)).G4) {
                tw4.u7.h(mMActivity, mMActivity.getResources().getString(R.string.d4e));
                bv4.m mVarC = bv4.n0.c(yc2.h0.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                qa.j5((qa) mVarC, yc2.q1.f434331x, ((yc2.h0) bv4.n0.c(yc2.h0.class)).Ia(yc2.p1.f434240f), null, null, null, null, false, 124, null);
                bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
                kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                qa.L6((qa) mVarC2, yc2.i4.D, "2", null, 4, null);
            } else {
                bv4.m mVarC3 = bv4.n0.c(yc2.h0.class);
                kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
                qa.L6((qa) mVarC3, yc2.i4.D, "1", null, 4, null);
                tw4.u7.h(mMActivity, mMActivity.getResources().getString(R.string.d52));
                bv4.m mVarC4 = bv4.n0.c(yc2.h0.class);
                kotlin.jvm.internal.o.f(mVarC4, "getService(...)");
                qa.j5((qa) mVarC4, yc2.q1.f434328w, ((yc2.h0) bv4.n0.c(yc2.h0.class)).Ia(yc2.p1.f434240f), null, null, null, null, false, 124, null);
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean("PARAM_FINDER_LIVE_IS_MUTE_MIC", !((zd2.v0) p8Var.c(zd2.v0.class)).G4);
            p8Var.j(aj0.b.f3739a4, bundle);
            return;
        }
        md2.k4 k4Var = md2.k4.f304092a;
        tb2.e eVar = p8Var.f22517b;
        if (eVar != null && ((zd2.v0) eVar.a(zd2.v0.class)).G4) {
            bv4.m mVarC5 = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC5, "getService(...)");
            qa.j5((qa) mVarC5, yc2.q1.f434331x, ((yc2.h0) bv4.n0.c(yc2.h0.class)).Ia(yc2.p1.f434239e), null, null, null, null, false, 124, null);
            k4Var.A2(eVar, mMActivity, false);
            bv4.m mVarC6 = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC6, "getService(...)");
            qa qaVar = (qa) mVarC6;
            yc2.a1 a1Var = yc2.a1.f433727e;
            qa.wf(qaVar, 22L, "2", null, 4, null);
            return;
        }
        bv4.m mVarC7 = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC7, "getService(...)");
        qa.j5((qa) mVarC7, yc2.q1.f434328w, ((yc2.h0) bv4.n0.c(yc2.h0.class)).Ia(yc2.p1.f434239e), null, null, null, null, false, 124, null);
        k4Var.A2(eVar, mMActivity, true);
        bv4.m mVarC8 = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC8, "getService(...)");
        qa qaVar2 = (qa) mVarC8;
        yc2.a1 a1Var2 = yc2.a1.f433727e;
        qa.wf(qaVar2, 22L, "1", null, 4, null);
    }
}
