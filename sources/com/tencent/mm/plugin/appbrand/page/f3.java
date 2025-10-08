package com.tencent.mm.plugin.appbrand.page;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.config.AppBrandSysConfigWC;
import java.util.List;
import java.util.Locale;

/* loaded from: classes6.dex */
public class f3 extends b3 {
    public f3(h7 h7Var, List list) {
        super(h7Var, list, true);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.b3
    public void e(com.tencent.mm.ui.widget.dialog.i1 i1Var) {
        super.e(i1Var);
        p5 p5Var = this.f81376f;
        Context f139119d = p5Var.getF139119d();
        h7 h7Var = p5Var instanceof h7 ? (h7) p5Var : null;
        if (f139119d == null || h7Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandPageActionSheetWC", "trySupportRecentForward, context or pageViewWC is null", null);
        } else {
            new re(f139119d, h7Var, i1Var, this);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.page.b3
    public void f(com.tencent.mm.ui.widget.dialog.i1 i1Var) {
        int i16;
        int i17;
        AppBrandSysConfigWC appBrandSysConfigWCI0;
        p5 p5Var = this.f81376f;
        h7 h7Var = (h7) p5Var;
        if (h7Var.T1().L1()) {
            i1Var.K1 = h7Var.k1() || h7Var.y();
            i1Var.O1 = h7Var.k1() || h7Var.y();
        } else {
            i1Var.K1 = h7Var.k1();
            i1Var.O1 = h7Var.k1();
        }
        i1Var.p(new c3(this, h7Var));
        i1Var.A = new d3(this, h7Var);
        i1Var.f198483x = new e3(this, h7Var);
        h7 h7Var2 = (h7) p5Var;
        cb1.f fVarA = cb1.c.a(h7Var2.T1());
        boolean zE = com.tencent.mm.plugin.appbrand.menu.k0.e(h7Var2);
        if (h7Var2.T1().a0().f()) {
            i16 = 2;
        } else {
            com.tencent.mm.plugin.appbrand.k6 k6Var = (com.tencent.mm.plugin.appbrand.k6) h7Var2.getRuntime();
            i16 = k6Var.L1() ? false : h7Var2.f1().startsWith(k6Var.P().b()) ? 1 : 0;
        }
        int iOrdinal = com.tencent.mm.plugin.appbrand.menu.h.d(h7Var2, h7Var2.getF139119d()).ordinal();
        int i18 = iOrdinal != 0 ? iOrdinal != 2 ? 1 : 0 : 2;
        if (fVarA.k() == 1) {
            i17 = 1;
        } else {
            i17 = 3;
            if (fVarA.k() != 3) {
                i17 = fVarA.k() == 2 ? 2 : 0;
            }
        }
        boolean zD = com.tencent.mm.plugin.appbrand.menu.m0.d(h7Var2);
        int i19 = jb1.c.a(h7Var2.T1()) ? 1 : 2;
        com.tencent.mm.plugin.appbrand.menu.u0 u0Var = com.tencent.mm.plugin.appbrand.menu.u0.SHOW_CLICKABLE;
        com.tencent.mm.plugin.appbrand.k6 k6VarT1 = h7Var2.T1();
        int iB = (k6VarT1 == null || (appBrandSysConfigWCI0 = k6VarT1.i0()) == null) ? 0 : h21.a.b(h21.a.f258091h, appBrandSysConfigWCI0, 0, 2, null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.MenuDelegate_TradeComplaint", "getState, controlByte: " + iB, null);
        com.tencent.mm.plugin.appbrand.report.s0.e(h7Var2.getAppId(), h7Var2.e1(), 28, String.format(Locale.US, "%d_%d_%d_%d_%d_%d_%d_%d", Integer.valueOf(zE ? 1 : 0), Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(zD ? 1 : 0), 1, Integer.valueOf(i18), Integer.valueOf(i19), Integer.valueOf(u0Var == (iB == 1 ? u0Var : com.tencent.mm.plugin.appbrand.menu.u0.HIDDEN) ? 1 : 0)), com.tencent.mm.sdk.platformtools.x8.i1(), 1, 0);
    }
}
