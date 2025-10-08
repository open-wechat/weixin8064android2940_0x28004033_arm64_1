package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;

/* loaded from: classes.dex */
public class ck implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsPersonalMoreUI f151458d;

    public ck(SettingsPersonalMoreUI settingsPersonalMoreUI) {
        this.f151458d = settingsPersonalMoreUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SettingsPersonalMoreUI settingsPersonalMoreUI = this.f151458d;
        settingsPersonalMoreUI.hideVKB();
        settingsPersonalMoreUI.finish();
        return true;
    }
}
