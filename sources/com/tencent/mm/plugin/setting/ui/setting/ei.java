package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;

/* loaded from: classes6.dex */
public final class ei implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsMusicUI f151534d;

    public ei(SettingsMusicUI settingsMusicUI) {
        this.f151534d = settingsMusicUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        SettingsMusicUI settingsMusicUI = this.f151534d;
        settingsMusicUI.hideVKB();
        settingsMusicUI.finish();
        return true;
    }
}
