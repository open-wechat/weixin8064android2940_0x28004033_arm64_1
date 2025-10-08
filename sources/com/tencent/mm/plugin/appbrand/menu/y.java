package com.tencent.mm.plugin.appbrand.menu;

import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.ad.ui.AppBrandAdUI;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import tw4.g4;
import tw4.h4;

/* loaded from: classes6.dex */
public class y extends ba1.a {
    public y() {
        super(22);
    }

    @Override // ba1.a
    public void a(Context context, p5 p5Var, g4 g4Var, String str) throws Resources.NotFoundException {
        k6 k6VarT1 = ((h7) p5Var).T1();
        com.tencent.mm.plugin.appbrand.floatball.u uVar = k6VarT1.f79166n2;
        if (uVar != null) {
            uVar.c(null);
        }
        com.tencent.mm.plugin.appbrand.floatball.u uVar2 = k6VarT1.f79166n2;
        if ((uVar2 != null ? uVar2.f73717d : null) != null && (!r0.f73690v.a0().U1)) {
            boolean zAa = ((vt.f0) ((wt.d0) bv4.n0.c(wt.d0.class))).aa(wt.c0.f416956g);
            String string = context.getResources().getString(R.string.a2p);
            int color = context.getResources().getColor(R.color.abw);
            Map map = g11.j.f235055a;
            h4 h4Var = new h4(g4Var.f367634f, this.f13712a, 0);
            h4Var.f367656i = string;
            h4Var.d(R.raw.floating_window_regular, color);
            h4Var.f367662r = context instanceof AppBrandAdUI;
            h4Var.f367651d = zAa;
            h4Var.f367652e = false;
            ((ArrayList) g4Var.f367632d).add(h4Var);
        }
        d("view_exp");
        ((vt.f0) ((wt.d0) bv4.n0.c(wt.d0.class))).ma(wt.c0.f416956g);
    }

    @Override // ba1.a
    public void c(Context context, p5 p5Var, String str, t0 t0Var) {
        h7 h7Var = (h7) p5Var;
        com.tencent.mm.plugin.appbrand.floatball.u uVar = h7Var.T1().f79166n2;
        (uVar != null ? uVar.f73717d : null).H1(true, 2);
        com.tencent.mm.plugin.appbrand.report.s0.e(h7Var.getAppId(), h7Var.e1(), 61, "", x8.i1(), 1, 0);
        d("view_clk");
        ((vt.f0) ((wt.d0) bv4.n0.c(wt.d0.class))).da(wt.c0.f416956g);
    }

    public final void d(String str) {
        HashMap map = new HashMap();
        map.put("btn_scene", 2);
        map.put("view_id", "float_win_btn");
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).lc(str, map, 33488);
    }
}
