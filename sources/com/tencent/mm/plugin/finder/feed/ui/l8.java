package com.tencent.mm.plugin.finder.feed.ui;

import android.view.MenuItem;

/* loaded from: classes6.dex */
public final class l8 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveBizPrepareUI f104501d;

    public l8(FinderLiveBizPrepareUI finderLiveBizPrepareUI) {
        this.f104501d = finderLiveBizPrepareUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f104501d.finish();
        return true;
    }
}
