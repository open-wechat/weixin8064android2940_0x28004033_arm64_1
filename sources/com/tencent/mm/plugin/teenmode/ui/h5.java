package com.tencent.mm.plugin.teenmode.ui;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public class h5 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsTeenModeMainFinder f163119d;

    public h5(SettingsTeenModeMainFinder settingsTeenModeMainFinder) {
        this.f163119d = settingsTeenModeMainFinder;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f163119d.onBackPressed();
        return true;
    }
}
