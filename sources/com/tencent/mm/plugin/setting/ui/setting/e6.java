package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;

/* loaded from: classes9.dex */
public class e6 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsAboutMicroMsgUI f151521d;

    public e6(SettingsAboutMicroMsgUI settingsAboutMicroMsgUI) {
        this.f151521d = settingsAboutMicroMsgUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SettingsAboutMicroMsgUI settingsAboutMicroMsgUI = this.f151521d;
        settingsAboutMicroMsgUI.hideVKB();
        settingsAboutMicroMsgUI.finish();
        return true;
    }
}
