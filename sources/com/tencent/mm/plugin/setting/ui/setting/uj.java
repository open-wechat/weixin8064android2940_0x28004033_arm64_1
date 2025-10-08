package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;

/* loaded from: classes3.dex */
public class uj implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsPersonalInfoUI f152070d;

    public uj(SettingsPersonalInfoUI settingsPersonalInfoUI) {
        this.f152070d = settingsPersonalInfoUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SettingsPersonalInfoUI settingsPersonalInfoUI = this.f152070d;
        settingsPersonalInfoUI.hideVKB();
        settingsPersonalInfoUI.finish();
        return true;
    }
}
