package cc2;

import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.live.api.LiveConfig;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.ui;
import com.tencent.mm.ui.vd;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class a7 extends dc2.g {

    /* renamed from: h */
    public final int f22069h;

    /* renamed from: i */
    public final String f22070i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a7(p8 helper, int i16) {
        super(helper, i16);
        kotlin.jvm.internal.o.g(helper, "helper");
        this.f22069h = helper.f22551s;
        this.f22070i = "";
    }

    @Override // dc2.e
    public String g() {
        return this.f22070i;
    }

    @Override // dc2.e
    public boolean l() {
        return oj.s0() && (oj.N(this.f209953a.f22521d.getTaskId()) || oj.t0());
    }

    @Override // dc2.g
    public void s(p8 p8Var, tw4.g4 menu) {
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        kotlin.jvm.internal.o.g(menu, "menu");
        MMActivity mMActivity = p8Var.f22521d;
        boolean z16 = oj.z(mMActivity.getTaskId());
        int i16 = this.f22069h;
        if (z16 || ui.b(mMActivity)) {
            menu.g(i16, com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.b9c), R.raw.icons_outlined_merge);
        } else {
            menu.g(i16, com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.jjg), R.raw.icons_outlined_sperated);
        }
    }

    @Override // dc2.g
    public int u() {
        return this.f22069h;
    }

    @Override // dc2.g
    public void x(p8 p8Var) {
        ArrayList arrayList;
        Intent intent;
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        MMActivity mMActivity = this.f209953a.f22521d;
        MMActivity mMActivity2 = p8Var.f22521d;
        Intent intent2 = mMActivity2.getIntent();
        String str = p8Var.f22515a;
        if (intent2 == null) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "checkAnchorSplitScreen intent null", null);
        } else if (md2.k4.f304092a.B1()) {
            qb2.j4 j4Var = qb2.k4.A;
            qb2.k4 k4VarA = j4Var.a(intent2);
            LiveConfig liveConfig = (k4VarA == null || (arrayList = k4VarA.f334544j) == null) ? null : (LiveConfig) ph5.n0.X(arrayList);
            if (liveConfig != null) {
                liveConfig.f64540e = ((zd2.x0) p8Var.c(zd2.x0.class)).f444317q.getLong(0);
            }
            j4Var.c(intent2, k4VarA);
        }
        ((zd2.v0) p8Var.c(zd2.v0.class)).E1 = false;
        ((zd2.v0) p8Var.c(zd2.v0.class)).T4 = true;
        vd.f(mMActivity.getTaskId(), null);
        if (oj.t0()) {
            Intent intent3 = mMActivity2.getIntent();
            if (intent3 == null) {
                com.tencent.mm.sdk.platformtools.m2.j(str, "checkVisitorSplitScreen intent null", null);
            } else {
                tb2.e eVar = tb2.e.f363001m;
                if (eVar != null) {
                    zd2.x0 x0Var = (zd2.x0) eVar.a(zd2.x0.class);
                    ph0.g gVar = new ph0.g();
                    gVar.f327125a = 1;
                    gVar.f327127c = x0Var.f444317q.getLong(0);
                    gVar.f327140p = x0Var.f444321u;
                    gVar.f327135k = x0Var.f444313m;
                    gVar.f327130f = ((zd2.v0) x0Var.business(zd2.v0.class)).f444185n;
                    gVar.f327136l = ((zd2.v0) x0Var.business(zd2.v0.class)).L1;
                    LiveConfig liveConfigA = gVar.a();
                    qb2.k4 k4Var = new qb2.k4();
                    k4Var.f334544j.add(liveConfigA);
                    qb2.k4.A.c(intent3, k4Var);
                }
            }
        }
        ui.f(mMActivity, true);
        if (!oj.t0() || (intent = mMActivity.getIntent()) == null) {
            return;
        }
        intent.putExtra("KEY_PARAMS_FROM_SPLIT_SCREEN", true);
    }
}
