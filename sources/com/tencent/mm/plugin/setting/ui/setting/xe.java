package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;

/* loaded from: classes4.dex */
public class xe implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsManageAuthUI f152191d;

    public xe(SettingsManageAuthUI settingsManageAuthUI) {
        this.f152191d = settingsManageAuthUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f152191d.finish();
        return true;
    }
}
