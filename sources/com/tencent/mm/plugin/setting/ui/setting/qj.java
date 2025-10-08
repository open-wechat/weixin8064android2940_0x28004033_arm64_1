package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;

/* loaded from: classes.dex */
public final class qj implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsPersonalInfoPreviewUI f151938d;

    public qj(SettingsPersonalInfoPreviewUI settingsPersonalInfoPreviewUI) {
        this.f151938d = settingsPersonalInfoPreviewUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f151938d.finish();
        return true;
    }
}
