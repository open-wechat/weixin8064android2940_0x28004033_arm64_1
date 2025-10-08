package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public class e7 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsAddMeUI f151522d;

    public e7(SettingsAddMeUI settingsAddMeUI) {
        this.f151522d = settingsAddMeUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SettingsAddMeUI settingsAddMeUI = this.f151522d;
        settingsAddMeUI.hideVKB();
        settingsAddMeUI.finish();
        return true;
    }
}
