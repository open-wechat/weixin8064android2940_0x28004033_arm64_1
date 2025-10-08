package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;

/* loaded from: classes8.dex */
public class wk implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsSelectBgUI f152165d;

    public wk(SettingsSelectBgUI settingsSelectBgUI) {
        this.f152165d = settingsSelectBgUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f152165d.finish();
        return true;
    }
}
