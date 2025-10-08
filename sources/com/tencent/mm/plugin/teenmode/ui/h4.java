package com.tencent.mm.plugin.teenmode.ui;

import android.view.MenuItem;

/* loaded from: classes.dex */
public class h4 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsTeenModeMain f163118d;

    public h4(SettingsTeenModeMain settingsTeenModeMain) {
        this.f163118d = settingsTeenModeMain;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f163118d.onBackPressed();
        return true;
    }
}
