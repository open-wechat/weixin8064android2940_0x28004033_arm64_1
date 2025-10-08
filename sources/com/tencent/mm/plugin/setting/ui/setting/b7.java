package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;

/* loaded from: classes9.dex */
public class b7 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsAccountInfoUI f151412d;

    public b7(SettingsAccountInfoUI settingsAccountInfoUI) {
        this.f151412d = settingsAccountInfoUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SettingsAccountInfoUI settingsAccountInfoUI = this.f151412d;
        settingsAccountInfoUI.hideVKB();
        settingsAccountInfoUI.finish();
        return true;
    }
}
