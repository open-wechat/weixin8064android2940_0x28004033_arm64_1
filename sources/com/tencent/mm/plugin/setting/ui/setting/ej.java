package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;

/* loaded from: classes4.dex */
public final class ej implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsPermissionIndexUI f151535d;

    public ej(SettingsPermissionIndexUI settingsPermissionIndexUI) {
        this.f151535d = settingsPermissionIndexUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f151535d.finish();
        return true;
    }
}
