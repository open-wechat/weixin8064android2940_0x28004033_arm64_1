package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public class ik implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsPrivacyUI f151672d;

    public ik(SettingsPrivacyUI settingsPrivacyUI) {
        this.f151672d = settingsPrivacyUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SettingsPrivacyUI settingsPrivacyUI = this.f151672d;
        settingsPrivacyUI.hideVKB();
        settingsPrivacyUI.finish();
        return true;
    }
}
