package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public class ec implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsFontUI f151527d;

    public ec(SettingsFontUI settingsFontUI) {
        this.f151527d = settingsFontUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        SettingsFontUI settingsFontUI = this.f151527d;
        g0Var.c(11609, Integer.valueOf(settingsFontUI.f150988e), Integer.valueOf(settingsFontUI.f150989f), 0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsFontUI", "choose font size kvReport logID:%s , changeFontSize: %s, curFontSize:%s", 11609, Integer.valueOf(settingsFontUI.f150988e), Integer.valueOf(settingsFontUI.f150989f));
        settingsFontUI.finish();
        return true;
    }
}
