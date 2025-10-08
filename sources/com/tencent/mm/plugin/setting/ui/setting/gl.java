package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public class gl implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsSnsPrivacyUI f151616d;

    public gl(SettingsSnsPrivacyUI settingsSnsPrivacyUI) {
        this.f151616d = settingsSnsPrivacyUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SettingsSnsPrivacyUI settingsSnsPrivacyUI = this.f151616d;
        settingsSnsPrivacyUI.hideVKB();
        settingsSnsPrivacyUI.finish();
        return true;
    }
}
