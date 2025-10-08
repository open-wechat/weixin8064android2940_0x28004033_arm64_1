package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;

/* loaded from: classes9.dex */
public final class qf implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsManageFindMoreV2UI f151935d;

    public qf(SettingsManageFindMoreV2UI settingsManageFindMoreV2UI) {
        this.f151935d = settingsManageFindMoreV2UI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f151935d.finish();
        return true;
    }
}
