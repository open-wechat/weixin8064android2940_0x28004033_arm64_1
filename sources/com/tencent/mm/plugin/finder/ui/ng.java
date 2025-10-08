package com.tencent.mm.plugin.finder.ui;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public final class ng implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderSettingPrivacyUI f121859d;

    public ng(FinderSettingPrivacyUI finderSettingPrivacyUI) {
        this.f121859d = finderSettingPrivacyUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f121859d.finish();
        return true;
    }
}
