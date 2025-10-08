package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;

/* loaded from: classes3.dex */
public class hc implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsForgetPwdUI f151635d;

    public hc(SettingsForgetPwdUI settingsForgetPwdUI) {
        this.f151635d = settingsForgetPwdUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f151635d.onBackPressed();
        return true;
    }
}
