package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;

/* loaded from: classes6.dex */
public class o6 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsAboutSystemUI f151868d;

    public o6(SettingsAboutSystemUI settingsAboutSystemUI) {
        this.f151868d = settingsAboutSystemUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SettingsAboutSystemUI settingsAboutSystemUI = this.f151868d;
        settingsAboutSystemUI.hideVKB();
        settingsAboutSystemUI.finish();
        return true;
    }
}
