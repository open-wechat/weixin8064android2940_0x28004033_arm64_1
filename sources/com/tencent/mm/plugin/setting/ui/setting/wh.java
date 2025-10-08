package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;

/* loaded from: classes.dex */
public class wh implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsModifyNameUI f152162d;

    public wh(SettingsModifyNameUI settingsModifyNameUI) {
        this.f152162d = settingsModifyNameUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SettingsModifyNameUI settingsModifyNameUI = this.f152162d;
        settingsModifyNameUI.hideVKB();
        settingsModifyNameUI.finish();
        return true;
    }
}
