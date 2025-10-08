package com.tencent.mm.plugin.teenmode.ui;

import android.view.MenuItem;

/* loaded from: classes6.dex */
public class n5 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsTeenModeMainMiniProgram f163177d;

    public n5(SettingsTeenModeMainMiniProgram settingsTeenModeMainMiniProgram) {
        this.f163177d = settingsTeenModeMainMiniProgram;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f163177d.onBackPressed();
        return true;
    }
}
