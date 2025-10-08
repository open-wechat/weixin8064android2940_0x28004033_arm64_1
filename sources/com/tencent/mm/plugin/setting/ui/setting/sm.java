package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;

/* loaded from: classes10.dex */
public class sm implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsTrustFriendUI f152018d;

    public sm(SettingsTrustFriendUI settingsTrustFriendUI) {
        this.f152018d = settingsTrustFriendUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        int i16 = SettingsTrustFriendUI.f151321o;
        this.f152018d.L6();
        return true;
    }
}
