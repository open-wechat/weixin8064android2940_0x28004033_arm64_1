package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;

/* loaded from: classes9.dex */
public class se implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsLanguageUI f152010d;

    public se(SettingsLanguageUI settingsLanguageUI) {
        this.f152010d = settingsLanguageUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SettingsLanguageUI settingsLanguageUI = this.f152010d;
        settingsLanguageUI.hideVKB();
        settingsLanguageUI.finish();
        return true;
    }
}
