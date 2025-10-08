package com.tencent.mm.plugin.appbrand.menu;

import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.ad.ui.AppBrandAdUI;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import java.util.Map;
import tw4.g4;

/* loaded from: classes6.dex */
public class o0 extends ba1.a {
    public o0() {
        super(39);
    }

    @Override // ba1.a
    public void a(Context context, p5 p5Var, g4 g4Var, String str) throws Resources.NotFoundException {
        fa1.c cVarO2 = ((h7) p5Var).T1().o2();
        if (cVarO2 != null) {
            if (!cVarO2.f227595x.a0().U1) {
                com.tencent.mm.plugin.multitask.i1 i1Var = (com.tencent.mm.plugin.multitask.i1) ((com.tencent.mm.plugin.multitask.j0) bv4.n0.c(com.tencent.mm.plugin.multitask.j0.class));
                if (!i1Var.ga()) {
                    String string = context.getResources().getString(R.string.a2p);
                    Map map = g11.j.f235055a;
                    g4Var.l(this.f13712a, string, R.raw.icons_outlined_multitask, context instanceof AppBrandAdUI);
                    return;
                }
                MultiTaskInfo multiTaskInfo = cVarO2.f13397a;
                if (multiTaskInfo != null && i1Var.Ka(multiTaskInfo)) {
                    int i16 = this.f13712a;
                    String string2 = context.getResources().getString(R.string.mk9);
                    int color = context.getResources().getColor(R.color.agk);
                    Map map2 = g11.j.f235055a;
                    g4Var.j(i16, string2, R.raw.star_filled, color, context instanceof AppBrandAdUI);
                    return;
                }
                int i17 = this.f13712a;
                String string3 = context.getResources().getString(R.string.mk8);
                int color2 = context.getResources().getColor(R.color.agk);
                Map map3 = g11.j.f235055a;
                g4Var.j(i17, string3, R.raw.star_heavy, color2, context instanceof AppBrandAdUI);
            }
        }
    }

    @Override // ba1.a
    public void c(Context context, p5 p5Var, String str, t0 t0Var) {
        h7 h7Var = (h7) p5Var;
        n0 n0Var = new n0(this, h7Var.T1(), h7Var);
        if (h7Var.T1().f79177y2.a(h7Var.T1(), true, n0Var)) {
            return;
        }
        n0Var.run();
    }
}
