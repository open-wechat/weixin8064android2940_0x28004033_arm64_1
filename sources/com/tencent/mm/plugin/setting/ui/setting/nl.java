package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;

/* loaded from: classes9.dex */
public class nl implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsSwitchAccountUI f151855d;

    public nl(SettingsSwitchAccountUI settingsSwitchAccountUI) {
        this.f151855d = settingsSwitchAccountUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        int i16 = SettingsSwitchAccountUI.f151274w;
        this.f151855d.M6();
        return false;
    }
}
