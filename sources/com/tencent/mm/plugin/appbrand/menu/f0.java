package com.tencent.mm.plugin.appbrand.menu;

import com.tencent.mm.plugin.appbrand.app.PluginAppBrand;

/* loaded from: classes8.dex */
public class f0 implements m90.f {
    public f0(i0 i0Var) {
    }

    @Override // m90.f
    public void a(boolean z16, String str, int i16) {
        if (z16) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15789, Integer.valueOf(i16), 0, str);
            PluginAppBrand.getProcessSharedPrefs().edit().putBoolean("key_sendtodesktop_no_more_show_permission_notify_dialog", true).apply();
        }
    }
}
