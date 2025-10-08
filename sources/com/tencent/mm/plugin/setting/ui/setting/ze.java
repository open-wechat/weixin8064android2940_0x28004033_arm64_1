package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;

/* loaded from: classes4.dex */
public class ze implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsManageAuthUI f152268d;

    public ze(SettingsManageAuthUI settingsManageAuthUI) {
        this.f152268d = settingsManageAuthUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        if (menuItem.getItemId() == 700) {
            SettingsManageAuthUI settingsManageAuthUI = this.f152268d;
            settingsManageAuthUI.f151101m = true;
            settingsManageAuthUI.f151098g.notifyDataSetChanged();
            settingsManageAuthUI.K6();
        }
        return true;
    }
}
