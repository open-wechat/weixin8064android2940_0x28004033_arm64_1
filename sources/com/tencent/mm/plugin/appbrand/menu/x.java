package com.tencent.mm.plugin.appbrand.menu;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.sdk.platformtools.x8;
import tw4.g4;

/* loaded from: classes6.dex */
public class x extends ba1.a {
    public x() {
        super(25);
    }

    @Override // ba1.a
    public void a(Context context, p5 p5Var, g4 g4Var, String str) {
        if ("wxae8e93bbcb785195".equals(str)) {
            return;
        }
        g4Var.g(this.f13712a, context.getString(R.string.a2q), R.raw.appbrand_menu_growth_care);
    }

    @Override // ba1.a
    public void c(Context context, p5 p5Var, String str, t0 t0Var) {
        h7 h7Var = (h7) p5Var;
        j11.w0 w0Var = new j11.w0();
        w0Var.f275952b = "wxae8e93bbcb785195";
        w0Var.f275950a = "gh_32d0f14ab3c6@app";
        w0Var.f275967k = h7Var.T1().M1() ? 1085 : com.tencent.mm.plugin.appbrand.ad.jsapi.r.CTRL_INDEX;
        w0Var.f275956d = 0;
        w0Var.f275954c = 0;
        ((oc) ((b5) bv4.n0.c(b5.class))).Ia(context, w0Var);
        com.tencent.mm.plugin.appbrand.report.s0.e(h7Var.getAppId(), h7Var.e1(), 32, "", x8.i1(), 1, 0);
    }
}
