package com.tencent.mm.plugin.finder.feed.ui;

import android.view.MenuItem;

/* loaded from: classes6.dex */
public final class yb implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderLivePrecheckLicenseUI f104932d;

    public yb(FinderLivePrecheckLicenseUI finderLivePrecheckLicenseUI) {
        this.f104932d = finderLivePrecheckLicenseUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        int i16 = FinderLivePrecheckLicenseUI.F;
        this.f104932d.V6();
        return true;
    }
}
