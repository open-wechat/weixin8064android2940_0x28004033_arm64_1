package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;

/* loaded from: classes9.dex */
public class co implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsUI f151462d;

    public co(SettingsUI settingsUI) {
        this.f151462d = settingsUI;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        SettingsUI settingsUI = this.f151462d;
        if (itemId != 1) {
            if (itemId != 2) {
                return;
            }
            int i17 = SettingsUI.C;
            settingsUI.T6();
            return;
        }
        String str = (String) rg0.j1.u().d().l(6, null);
        if (nt0.w1.s().startsWith("wxid") && com.tencent.mm.sdk.platformtools.x8.K0(nt0.w1.d()) && com.tencent.mm.sdk.platformtools.x8.K0(str) && !nt0.w1.y() && ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("EnableModAlias", 0) != 0) {
            int i18 = SettingsUI.C;
            settingsUI.W6();
        } else if (((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("EnableModAlias", 0) != 0 && nt0.w1.u() && com.tencent.mm.sdk.platformtools.x8.K0(nt0.w1.d()) && com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            int i19 = SettingsUI.C;
            settingsUI.V6();
        } else {
            int i26 = SettingsUI.C;
            settingsUI.U6();
        }
    }
}
