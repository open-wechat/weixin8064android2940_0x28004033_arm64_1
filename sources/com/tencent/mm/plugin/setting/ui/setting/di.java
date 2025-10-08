package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;

/* loaded from: classes9.dex */
public class di implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsMoreSafeUI f151499d;

    public di(SettingsMoreSafeUI settingsMoreSafeUI) {
        this.f151499d = settingsMoreSafeUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SettingsMoreSafeUI settingsMoreSafeUI = this.f151499d;
        settingsMoreSafeUI.hideVKB();
        settingsMoreSafeUI.finish();
        return true;
    }
}
