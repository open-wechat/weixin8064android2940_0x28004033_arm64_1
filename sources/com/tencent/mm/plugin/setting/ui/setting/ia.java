package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;

/* loaded from: classes.dex */
public class ia implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsCreateAliasUI f151662d;

    public ia(SettingsCreateAliasUI settingsCreateAliasUI) {
        this.f151662d = settingsCreateAliasUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SettingsCreateAliasUI settingsCreateAliasUI = this.f151662d;
        settingsCreateAliasUI.hideVKB();
        settingsCreateAliasUI.finish();
        return true;
    }
}
