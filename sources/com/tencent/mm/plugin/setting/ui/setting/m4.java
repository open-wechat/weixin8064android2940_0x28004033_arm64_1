package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;

/* loaded from: classes.dex */
public class m4 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingDeleteAccountUI f151801d;

    public m4(SettingDeleteAccountUI settingDeleteAccountUI) {
        this.f151801d = settingDeleteAccountUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SettingDeleteAccountUI settingDeleteAccountUI = this.f151801d;
        settingDeleteAccountUI.hideVKB();
        settingDeleteAccountUI.finish();
        return true;
    }
}
