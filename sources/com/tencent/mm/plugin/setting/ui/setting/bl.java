package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;

/* loaded from: classes.dex */
public class bl implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsSelectCreateAccount f151430d;

    public bl(SettingsSelectCreateAccount settingsSelectCreateAccount) {
        this.f151430d = settingsSelectCreateAccount;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f151430d.finish();
        return false;
    }
}
