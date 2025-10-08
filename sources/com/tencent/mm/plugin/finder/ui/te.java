package com.tencent.mm.plugin.finder.ui;

import android.view.MenuItem;

/* loaded from: classes9.dex */
public final class te implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderSelectSexUI f122119d;

    public te(FinderSelectSexUI finderSelectSexUI) {
        this.f122119d = finderSelectSexUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f122119d.finish();
        return false;
    }
}
