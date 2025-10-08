package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;

/* loaded from: classes4.dex */
public class q5 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsAboutCamera f151924d;

    public q5(SettingsAboutCamera settingsAboutCamera) {
        this.f151924d = settingsAboutCamera;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SettingsAboutCamera settingsAboutCamera = this.f151924d;
        settingsAboutCamera.hideVKB();
        settingsAboutCamera.finish();
        return true;
    }
}
