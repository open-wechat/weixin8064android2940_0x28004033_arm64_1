package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;

/* loaded from: classes4.dex */
public class bi implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsModifyUserAuthUI f151425d;

    public bi(SettingsModifyUserAuthUI settingsModifyUserAuthUI) {
        this.f151425d = settingsModifyUserAuthUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f151425d.finish();
        return true;
    }
}
