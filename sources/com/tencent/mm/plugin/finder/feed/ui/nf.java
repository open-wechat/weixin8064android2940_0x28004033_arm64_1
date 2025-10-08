package com.tencent.mm.plugin.finder.feed.ui;

import android.view.MenuItem;

/* loaded from: classes.dex */
public final class nf implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderOriginalRequestUI f104566d;

    public nf(FinderOriginalRequestUI finderOriginalRequestUI) {
        this.f104566d = finderOriginalRequestUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f104566d.finish();
        return true;
    }
}
