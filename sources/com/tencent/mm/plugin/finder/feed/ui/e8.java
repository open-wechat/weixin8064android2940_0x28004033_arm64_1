package com.tencent.mm.plugin.finder.feed.ui;

import android.view.MenuItem;

/* loaded from: classes9.dex */
public final class e8 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveBizListUI f104205d;

    public e8(FinderLiveBizListUI finderLiveBizListUI) {
        this.f104205d = finderLiveBizListUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f104205d.finish();
        return true;
    }
}
