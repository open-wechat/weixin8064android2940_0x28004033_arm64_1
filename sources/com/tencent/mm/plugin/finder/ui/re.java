package com.tencent.mm.plugin.finder.ui;

import android.view.MenuItem;

/* loaded from: classes9.dex */
public final class re implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderSelectDistrictUI f122048d;

    public re(FinderSelectDistrictUI finderSelectDistrictUI) {
        this.f122048d = finderSelectDistrictUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f122048d.finish();
        return true;
    }
}
