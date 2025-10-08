package com.tencent.mm.plugin.finder.ui;

import android.view.MenuItem;

/* loaded from: classes2.dex */
public final class cb implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderPostAtUI f121312d;

    public cb(FinderPostAtUI finderPostAtUI) {
        this.f121312d = finderPostAtUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f121312d.finish();
        return true;
    }
}
