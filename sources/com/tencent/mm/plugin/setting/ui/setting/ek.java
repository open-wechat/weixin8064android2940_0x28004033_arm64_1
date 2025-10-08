package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public class ek implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsPluginsUI f151536d;

    public ek(SettingsPluginsUI settingsPluginsUI) {
        this.f151536d = settingsPluginsUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SettingsPluginsUI settingsPluginsUI = this.f151536d;
        settingsPluginsUI.hideVKB();
        settingsPluginsUI.finish();
        return true;
    }
}
