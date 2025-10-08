package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;

/* loaded from: classes9.dex */
public class hl implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsSpecialSceneNotificationUI f151646d;

    public hl(SettingsSpecialSceneNotificationUI settingsSpecialSceneNotificationUI) {
        this.f151646d = settingsSpecialSceneNotificationUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SettingsSpecialSceneNotificationUI settingsSpecialSceneNotificationUI = this.f151646d;
        settingsSpecialSceneNotificationUI.hideVKB();
        settingsSpecialSceneNotificationUI.finish();
        return true;
    }
}
