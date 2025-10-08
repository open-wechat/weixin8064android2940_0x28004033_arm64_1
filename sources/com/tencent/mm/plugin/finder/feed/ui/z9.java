package com.tencent.mm.plugin.finder.feed.ui;

import android.view.MenuItem;

/* loaded from: classes.dex */
public final class z9 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveGiftPkgUI f104957d;

    public z9(FinderLiveGiftPkgUI finderLiveGiftPkgUI) {
        this.f104957d = finderLiveGiftPkgUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f104957d.finish();
        return true;
    }
}
