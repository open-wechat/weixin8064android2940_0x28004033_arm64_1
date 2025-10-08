package com.tencent.mm.plugin.appbrand.menu;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.Pair;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.app.PluginAppBrand;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.config.AppBrandSysConfigWC;
import com.tencent.mm.plugin.appbrand.j9;
import com.tencent.mm.plugin.appbrand.k9;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.concurrent.atomic.AtomicBoolean;
import tw4.g4;

/* loaded from: classes8.dex */
public class i0 extends ba1.a {
    public i0() {
        super(11);
    }

    @Override // ba1.a
    public void a(Context context, p5 p5Var, g4 g4Var, String str) {
        if (((h7) p5Var).T1().H1().f82713f != 1023) {
            g4Var.h(this.f13712a, context.getString(R.string.qj), R.raw.appbrand_menu_send_to_desktop, 0);
        }
    }

    @Override // ba1.a
    public void c(Context context, p5 p5Var, String str, t0 t0Var) throws Resources.NotFoundException {
        h7 h7Var = (h7) p5Var;
        AppBrandInitConfigWC appBrandInitConfigWCA0 = h7Var.T1().a0();
        String str2 = appBrandInitConfigWCA0.f28810x;
        if (context == null || TextUtils.isEmpty(str2)) {
            m2.j("MicroMsg.MenuDelegate_SendToDesktop", "performItemClick failed, context or username is null or nil.", null);
            return;
        }
        if (!h7Var.isRunning() || h7Var.T1().q0()) {
            m2.j("MicroMsg.MenuDelegate_SendToDesktop", "performItemClick failed, pageView destroyed", null);
            return;
        }
        AppBrandSysConfigWC appBrandSysConfigWC = (AppBrandSysConfigWC) h7Var.b(AppBrandSysConfigWC.class);
        j9 j9Var = new j9(appBrandInitConfigWCA0.f28811x0, appBrandSysConfigWC.Z, appBrandInitConfigWCA0.f72849e, appBrandSysConfigWC.f258267e, str2);
        boolean z16 = PluginAppBrand.getProcessSharedPrefs().getBoolean("key_sendtodesktop_no_more_show_permission_notify_dialog", false);
        m90.h hVar = (m90.h) bv4.n0.c(m90.h.class);
        f0 f0Var = new f0(this);
        ((l90.e) hVar).getClass();
        Pair pairI = qi1.d.i(context, str, z16, true, f0Var);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15782, pairI.second, 0, str);
        int i16 = appBrandSysConfigWC.f258277r.f71036d;
        int iIntValue = ((Integer) pairI.first).intValue();
        int iIntValue2 = ((Integer) pairI.second).intValue();
        k9.f(context, j9Var, i16);
        x3.h(new g0(this, new AtomicBoolean(false), context, j9Var, i16, iIntValue, iIntValue2, z16));
        com.tencent.mm.plugin.appbrand.report.s0.e(str, h7Var.e1(), 14, "", x8.i1(), 1, 0);
    }
}
