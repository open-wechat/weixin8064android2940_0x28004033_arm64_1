package com.tencent.mm.plugin.teenmode.ui;

import android.view.MenuItem;

/* loaded from: classes.dex */
public class o5 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsTeenModeMainOther f163190d;

    public o5(SettingsTeenModeMainOther settingsTeenModeMainOther) {
        this.f163190d = settingsTeenModeMainOther;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f163190d.onBackPressed();
        return true;
    }
}
