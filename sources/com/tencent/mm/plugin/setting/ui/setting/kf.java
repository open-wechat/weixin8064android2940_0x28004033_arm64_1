package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;

/* loaded from: classes9.dex */
public class kf implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsManageFindMoreUI f151742d;

    public kf(SettingsManageFindMoreUI settingsManageFindMoreUI) {
        this.f151742d = settingsManageFindMoreUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f151742d.finish();
        return true;
    }
}
