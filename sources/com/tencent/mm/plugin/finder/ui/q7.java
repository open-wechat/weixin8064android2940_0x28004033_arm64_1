package com.tencent.mm.plugin.finder.ui;

import android.view.MenuItem;

/* loaded from: classes2.dex */
public final class q7 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderLikedFeedUI f121998d;

    public q7(FinderLikedFeedUI finderLikedFeedUI) {
        this.f121998d = finderLikedFeedUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        int i16 = FinderLikedFeedUI.B;
        this.f121998d.U6();
        return true;
    }
}
