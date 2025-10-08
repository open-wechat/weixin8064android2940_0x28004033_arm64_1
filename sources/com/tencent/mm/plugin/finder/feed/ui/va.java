package com.tencent.mm.plugin.finder.feed.ui;

import android.view.MenuItem;

/* loaded from: classes.dex */
public final class va implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveNormalOccupyUI3 f104817d;

    public va(FinderLiveNormalOccupyUI3 finderLiveNormalOccupyUI3) {
        this.f104817d = finderLiveNormalOccupyUI3;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f104817d.onBackPressed();
        return true;
    }
}
