package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;

/* loaded from: classes6.dex */
public class si implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsNotificationUI f152013d;

    public si(SettingsNotificationUI settingsNotificationUI) {
        this.f152013d = settingsNotificationUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SettingsNotificationUI settingsNotificationUI = this.f152013d;
        settingsNotificationUI.hideVKB();
        settingsNotificationUI.finish();
        return true;
    }
}
