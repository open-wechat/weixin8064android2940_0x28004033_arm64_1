package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;

/* loaded from: classes.dex */
public final class em implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsSystemPermissionUI f151538d;

    public em(SettingsSystemPermissionUI settingsSystemPermissionUI) {
        this.f151538d = settingsSystemPermissionUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f151538d.finish();
        return true;
    }
}
