package com.tencent.mm.plugin.teenmode.ui;

import android.view.MenuItem;

/* loaded from: classes6.dex */
public final class b5 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsTeenModeMainEmoticon f163039d;

    public b5(SettingsTeenModeMainEmoticon settingsTeenModeMainEmoticon) {
        this.f163039d = settingsTeenModeMainEmoticon;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f163039d.onBackPressed();
        return true;
    }
}
