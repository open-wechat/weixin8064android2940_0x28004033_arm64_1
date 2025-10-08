package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;

/* loaded from: classes9.dex */
public class il implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsSwitchAccountUI f151673d;

    public il(SettingsSwitchAccountUI settingsSwitchAccountUI) {
        this.f151673d = settingsSwitchAccountUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SettingsSwitchAccountUI settingsSwitchAccountUI = this.f151673d;
        settingsSwitchAccountUI.f151277g = false;
        settingsSwitchAccountUI.f151286s = false;
        settingsSwitchAccountUI.f151276f.setDeleteState(false);
        settingsSwitchAccountUI.f151276f.b();
        settingsSwitchAccountUI.P6();
        return false;
    }
}
