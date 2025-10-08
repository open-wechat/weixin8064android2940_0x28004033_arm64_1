package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;

/* loaded from: classes4.dex */
public class ye implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsManageAuthUI f152236d;

    public ye(SettingsManageAuthUI settingsManageAuthUI) {
        this.f152236d = settingsManageAuthUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        if (menuItem.getItemId() != 700) {
            return true;
        }
        SettingsManageAuthUI settingsManageAuthUI = this.f152236d;
        settingsManageAuthUI.f151101m = false;
        settingsManageAuthUI.f151098g.notifyDataSetChanged();
        settingsManageAuthUI.K6();
        return true;
    }
}
