package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;

/* loaded from: classes9.dex */
public class jk implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsRingtoneUI f151713d;

    public jk(SettingsRingtoneUI settingsRingtoneUI) {
        this.f151713d = settingsRingtoneUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SettingsRingtoneUI settingsRingtoneUI = this.f151713d;
        settingsRingtoneUI.hideVKB();
        settingsRingtoneUI.finish();
        return true;
    }
}
