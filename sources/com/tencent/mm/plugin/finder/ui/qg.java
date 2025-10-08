package com.tencent.mm.plugin.finder.ui;

import android.view.MenuItem;

/* loaded from: classes9.dex */
public final class qg implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderSettingProtectUI f122022d;

    public qg(FinderSettingProtectUI finderSettingProtectUI) {
        this.f122022d = finderSettingProtectUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f122022d.finish();
        return true;
    }
}
