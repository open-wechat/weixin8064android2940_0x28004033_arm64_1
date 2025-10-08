package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;

/* loaded from: classes10.dex */
public class gi implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsNetStatUI f151613d;

    public gi(SettingsNetStatUI settingsNetStatUI) {
        this.f151613d = settingsNetStatUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SettingsNetStatUI settingsNetStatUI = this.f151613d;
        settingsNetStatUI.hideVKB();
        settingsNetStatUI.finish();
        return true;
    }
}
