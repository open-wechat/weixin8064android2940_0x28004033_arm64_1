package com.tencent.mm.plugin.teenmode.ui;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public class p3 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsTeenModeIntro f163197d;

    public p3(SettingsTeenModeIntro settingsTeenModeIntro) {
        this.f163197d = settingsTeenModeIntro;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f163197d.onBackPressed();
        return true;
    }
}
