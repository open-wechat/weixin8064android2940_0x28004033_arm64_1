package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public class ga implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsChattingUI f151606d;

    public ga(SettingsChattingUI settingsChattingUI) {
        this.f151606d = settingsChattingUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SettingsChattingUI settingsChattingUI = this.f151606d;
        settingsChattingUI.hideVKB();
        settingsChattingUI.finish();
        return true;
    }
}
