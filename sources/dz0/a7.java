package dz0;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.c70;
import com.tencent.mm.plugin.finder.storage.g20;
import com.tencent.mm.plugin.finder.storage.l80;
import com.tencent.mm.plugin.finder.storage.lc0;
import com.tencent.mm.plugin.finder.storage.n80;
import com.tencent.mm.plugin.finder.storage.oc0;
import com.tencent.mm.plugin.finder.storage.r80;
import java.util.Map;

@cv4.b
/* loaded from: classes6.dex */
public final class a7 extends bv4.w implements m00.k0 {

    /* renamed from: d */
    public boolean f217060d;

    /* renamed from: e */
    public final Map f217061e;

    public a7() {
        m00.j0 j0Var = m00.j0.f301601d;
        oh5.g gVar = c70.f119444a;
        this.f217061e = ph5.c1.j(new oh5.l(j0Var, (o32.g) ((oh5.n) c70.f119462s).getValue()), new oh5.l(m00.j0.f301602e, (o32.g) ((oh5.n) c70.f119463t).getValue()), new oh5.l(m00.j0.f301603f, (o32.g) ((oh5.n) c70.f119464u).getValue()), new oh5.l(m00.j0.f301604g, (o32.g) ((oh5.n) c70.f119460q).getValue()), new oh5.l(m00.j0.f301605h, (o32.g) ((oh5.n) c70.f119461r).getValue()), new oh5.l(m00.j0.f301606i, (o32.g) ((oh5.n) c70.f119465v).getValue()), new oh5.l(m00.j0.f301607m, (o32.g) ((oh5.n) c70.f119466w).getValue()));
    }

    public int Ba() {
        a20 a20Var = a20.f118939a;
        String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("FinderFeedCompressPicLevel");
        if (strD == null || strD.length() == 0) {
            return 90;
        }
        kotlin.jvm.internal.o.d(strD);
        return com.tencent.mm.sdk.platformtools.x8.D1(wk5.n0.q0(strD).toString(), 0);
    }

    public boolean Ca(m00.j0 expType) {
        kotlin.jvm.internal.o.g(expType, "expType");
        o32.g gVar = (o32.g) this.f217061e.get(expType);
        return gVar instanceof q32.a ? ((Boolean) ((q32.a) gVar).p()).booleanValue() : (gVar instanceof r32.a) && ((Number) ((r32.a) gVar).p()).intValue() == 1;
    }

    public int Fa() {
        return a20.f118939a.S0();
    }

    public final boolean Ia() {
        oc0 oc0Var = oc0.f120146a;
        return ((Number) g20.f(g20.f119691a, a20.f118939a, "\u53d1\u73b0\u9875\u53f3\u4fa7\u7ea2\u70b9\u5b89\u5168\u8ddd\u79bb\u4e0d\u8ddf\u968f\u5b57\u4f53\u53d8\u5316_\u56fa\u5b9adp", iw1.c0.clicfg_finder_entrance_occupied_width_not_change_with_dp, 0, false, l80.f119969d, 8, null)).intValue() == 1;
    }

    public boolean Ka() {
        if (Ia()) {
            return false;
        }
        return (oc0.f120146a.D() ? ((Number) g20.f(g20.f119691a, a20.f118939a, "\u53d1\u73b0\u9875\u53f3\u4fa7\u7ea2\u70b9\u5b89\u5168\u8ddd\u79bb\u4e0d\u8ddf\u968f\u5b57\u4f53\u53d8\u5316", iw1.c0.clicfg_finder_entrance_occupied_width_not_change_with_font, 1, false, n80.f120087d, 8, null)).intValue() : ((Number) ((o32.g) ((oh5.n) oc0.W).getValue()).p()).intValue()) == 1;
    }

    public void Ma(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderConfigFeatureService", "setAutoScrollStatus = " + z16, null);
        this.f217060d = z16;
    }

    public boolean Na() {
        a20 a20Var = a20.f118939a;
        return ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_finder_use_daemon_record, 0) == 1;
    }

    public int aa() {
        oh5.g gVar = c70.f119444a;
        return ((Number) ((o32.g) ((oh5.n) c70.f119458o).getValue()).p()).intValue();
    }

    public float da(float f16) {
        int iIntValue;
        float f17;
        float f18;
        if (oc0.f120146a.D()) {
            g20 g20Var = g20.f119691a;
            a20 a20Var = a20.f118939a;
            iw1.c0 c0Var = iw1.c0.clicfg_finder_entrance_red_dot_occupied_width;
            lc0[] lc0VarArr = lc0.f119977d;
            iIntValue = ((Number) g20.f(g20Var, a20Var, "\u53d1\u73b0\u9875\u53f3\u4fa7\u7ea2\u70b9\u5b89\u5168\u8ddd\u79bb", c0Var, 1, false, r80.f120330d, 8, null)).intValue();
        } else {
            iIntValue = ((Number) ((o32.g) ((oh5.n) oc0.V).getValue()).p()).intValue();
        }
        lc0[] lc0VarArr2 = lc0.f119977d;
        if (iIntValue != 1) {
            lc0[] lc0VarArr3 = lc0.f119977d;
            if (iIntValue != 2) {
                return f16;
            }
            if (!Ia()) {
                return com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimension(R.dimen.d7);
            }
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            DisplayMetrics displayMetrics = new DisplayMetrics();
            Object systemService = context.getSystemService("window");
            kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
            if (defaultDisplay != null) {
                defaultDisplay.getMetrics(displayMetrics);
            }
            f17 = displayMetrics.density;
            f18 = 32.0f;
        } else {
            if (!Ia()) {
                return com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimension(R.dimen.cz);
            }
            Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            DisplayMetrics displayMetrics2 = new DisplayMetrics();
            Object systemService2 = context2.getSystemService("window");
            kotlin.jvm.internal.o.e(systemService2, "null cannot be cast to non-null type android.view.WindowManager");
            Display defaultDisplay2 = ((WindowManager) systemService2).getDefaultDisplay();
            if (defaultDisplay2 != null) {
                defaultDisplay2.getMetrics(displayMetrics2);
            }
            f17 = displayMetrics2.density;
            f18 = 24.0f;
        }
        return f17 * f18;
    }

    public oh5.l fa() {
        wm4.v2 v2Var = (wm4.v2) ((lc0.s) bv4.n0.c(lc0.s.class));
        com.tencent.mm.sdk.platformtools.r4 r4VarFa = v2Var.fa();
        wm4.p3 p3Var = wm4.p3.f393888a;
        return new oh5.l(Float.valueOf(r4VarFa.k("cpu_score")), Float.valueOf(v2Var.fa().k("gpu_score")));
    }

    public int ga() {
        a20 a20Var = a20.f118939a;
        return ((Number) ((o32.g) ((oh5.n) a20.f119002e2).getValue()).p()).intValue();
    }

    public int ma() {
        a20 a20Var = a20.f118939a;
        return ((Number) ((o32.g) ((oh5.n) a20.f119292x8).getValue()).p()).intValue();
    }

    public int sa() {
        a20 a20Var = a20.f118939a;
        return ((Number) ((o32.g) ((oh5.n) a20.f119262v8).getValue()).p()).intValue();
    }

    public int ya() {
        return a20.f118939a.Y0();
    }
}
