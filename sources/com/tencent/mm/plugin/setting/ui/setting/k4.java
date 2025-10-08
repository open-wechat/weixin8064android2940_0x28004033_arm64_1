package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;

/* loaded from: classes.dex */
public class k4 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingDeleteAccountInputPassUI f151728d;

    public k4(SettingDeleteAccountInputPassUI settingDeleteAccountInputPassUI) {
        this.f151728d = settingDeleteAccountInputPassUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SettingDeleteAccountInputPassUI settingDeleteAccountInputPassUI = this.f151728d;
        settingDeleteAccountInputPassUI.hideVKB();
        settingDeleteAccountInputPassUI.finish();
        return true;
    }
}
