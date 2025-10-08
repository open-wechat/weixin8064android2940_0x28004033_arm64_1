package com.tencent.mm.plugin.appbrand.menu;

import android.content.Context;
import com.tencent.luggage.sdk.launching.ActivityStarterIpcDelegate;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.config.AppBrandSysConfigWC;
import com.tencent.mm.plugin.appbrand.ipc.MMToClientEvent;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.ui.AppBrandProfileUI;
import com.tencent.mm.sdk.platformtools.x8;
import h21.f5;
import tw4.g4;

/* loaded from: classes8.dex */
public class a extends ba1.a {
    public a() {
        super(13);
    }

    @Override // ba1.a
    public void a(Context context, p5 p5Var, g4 g4Var, String str) {
        g4Var.g(13, context.getString(R.string.a2t), R.raw.icons_outlined_mini_program2);
    }

    @Override // ba1.a
    public void c(Context context, p5 p5Var, String str, t0 t0Var) {
        h7 h7Var = (h7) p5Var;
        AppBrandSysConfigWC appBrandSysConfigWCI0 = h7Var.T1().i0();
        AppBrandInitConfigWC appBrandInitConfigWCA0 = h7Var.T1().a0();
        if (appBrandSysConfigWCI0 == null) {
            return;
        }
        String str2 = h7Var.T1().H1() != null ? h7Var.T1().a0().f28806v : "";
        MMToClientEvent.x(h7Var.getAppId(), new h61.c(h7Var));
        f5 f5Var = new f5();
        f5Var.f258179a = appBrandSysConfigWCI0.f258267e;
        f5Var.f258188j = 3;
        f5Var.f258189k = h7Var.L != null ? h7Var.e1() : "";
        f5Var.f258186h = appBrandSysConfigWCI0.f258277r.f71036d;
        f5Var.f258185g = appBrandSysConfigWCI0.f258277r.pkgVersion;
        AppBrandProfileUI.M6(context, appBrandInitConfigWCA0.f28810x, 3, str2, true, f5Var.a(), null, ActivityStarterIpcDelegate.a(context));
        com.tencent.mm.plugin.appbrand.report.s0.e(str, h7Var.e1(), 6, "", x8.i1(), 1, 0);
    }
}
