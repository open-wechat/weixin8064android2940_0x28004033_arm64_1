package com.tencent.mm.plugin.appbrand.menu;

import com.tencent.mm.plugin.appbrand.app.PluginAppBrand;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.sdk.platformtools.m2;
import nt0.s7;

/* loaded from: classes4.dex */
public final class h0 extends s7 {
    @Override // nt0.s7
    public String a() {
        return "MicroMsg.MenuDelegate_SendToDesktop.ConfigMigration";
    }

    @Override // nt0.s7
    public boolean b(int i16) {
        return true;
    }

    @Override // nt0.s7
    public void c(int i16) {
        if (PluginAppBrand.getProcessSharedPrefs().contains("key_sendtodesktop_no_more_show_permission_notify_dialog")) {
            return;
        }
        try {
            PluginAppBrand.getProcessSharedPrefs().edit().putBoolean("key_sendtodesktop_no_more_show_permission_notify_dialog", h9.ya().G0("key_sendtodesktop_no_more_show_permission_notify_dialog", "0").equals("1")).apply();
        } catch (Throwable th6) {
            m2.e("MicroMsg.MenuDelegate_SendToDesktop", "SendToDesktopConfigToMMKVMigration.transfer() error=%s", th6);
        }
    }
}
