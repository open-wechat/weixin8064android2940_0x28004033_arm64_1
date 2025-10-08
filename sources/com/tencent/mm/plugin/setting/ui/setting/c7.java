package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;

/* loaded from: classes9.dex */
public class c7 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsActiveTimeUI f151442d;

    public c7(SettingsActiveTimeUI settingsActiveTimeUI) {
        this.f151442d = settingsActiveTimeUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SettingsActiveTimeUI settingsActiveTimeUI = this.f151442d;
        settingsActiveTimeUI.hideVKB();
        settingsActiveTimeUI.finish();
        return true;
    }
}
