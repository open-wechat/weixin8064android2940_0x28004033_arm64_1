package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;

/* loaded from: classes6.dex */
public class yg implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsModifyEmailAddrUI f152238d;

    public yg(SettingsModifyEmailAddrUI settingsModifyEmailAddrUI) {
        this.f152238d = settingsModifyEmailAddrUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        int i16 = SettingsModifyEmailAddrUI.f151140r;
        SettingsModifyEmailAddrUI settingsModifyEmailAddrUI = this.f152238d;
        settingsModifyEmailAddrUI.hideVKB();
        settingsModifyEmailAddrUI.finish();
        if (settingsModifyEmailAddrUI.f151150q) {
            settingsModifyEmailAddrUI.setResult(-1);
            return true;
        }
        settingsModifyEmailAddrUI.setResult(0);
        return true;
    }
}
