package com.tencent.mm.plugin.finder.feed.ui;

import android.view.MenuItem;

/* loaded from: classes2.dex */
public final class ah implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileTimeLineUI f103940d;

    public ah(FinderProfileTimeLineUI finderProfileTimeLineUI) {
        this.f103940d = finderProfileTimeLineUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        int i16 = FinderProfileTimeLineUI.L;
        this.f103940d.V6();
        return true;
    }
}
