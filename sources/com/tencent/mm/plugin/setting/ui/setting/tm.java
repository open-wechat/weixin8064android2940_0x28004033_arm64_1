package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;

/* loaded from: classes10.dex */
public class tm implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsTrustFriendUI f152046d;

    public tm(SettingsTrustFriendUI settingsTrustFriendUI) {
        this.f152046d = settingsTrustFriendUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SettingsTrustFriendUI.K6(this.f152046d);
        return true;
    }
}
