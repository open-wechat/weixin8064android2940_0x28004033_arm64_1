package com.tencent.mm.plugin.appbrand.menu;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import tw4.g4;

/* loaded from: classes6.dex */
public class e0 extends ba1.a {
    public e0() {
        super(29);
    }

    @Override // ba1.a
    public void a(Context context, p5 p5Var, g4 g4Var, String str) {
        h7 h7Var = (h7) p5Var;
        if (k51.d.a("MicroMsg.MenuDelegate_SendHandoff", h7Var.getAppId(), h7Var.T1().a0().f28816z) == 0) {
            g4Var.h(29, context.getString(R.string.a2v), R.raw.icons_outlined_colorful_handoff, 0);
            com.tencent.mm.plugin.appbrand.report.s0.e(str, h7Var.e1(), 45, "", x8.i1(), 1, 0);
        }
    }

    @Override // ba1.a
    public void c(Context context, p5 p5Var, String str, t0 t0Var) {
        h7 h7Var = (h7) p5Var;
        m2.j("MicroMsg.MenuDelegate_SendHandoff", "performItemClick", null);
        d0 d0Var = new d0();
        d0Var.v((com.tencent.mm.plugin.appbrand.service.c0) h7Var.T1().f70473p, h7Var.getComponentId());
        d0Var.f76779f = "";
        d0Var.m();
        com.tencent.mm.plugin.appbrand.report.s0.e(str, h7Var.e1(), 46, "", x8.i1(), 1, 0);
    }
}
