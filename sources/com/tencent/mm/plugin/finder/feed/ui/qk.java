package com.tencent.mm.plugin.finder.feed.ui;

import android.view.MenuItem;

/* loaded from: classes2.dex */
public final class qk implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderTimelineLbsUI f104667d;

    public qk(FinderTimelineLbsUI finderTimelineLbsUI) {
        this.f104667d = finderTimelineLbsUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f104667d.finish();
        return true;
    }
}
