package com.tencent.mm.plugin.finder.ui;

import android.view.MenuItem;

/* loaded from: classes.dex */
public final class x5 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFinderMsgUI f122236d;

    public x5(FinderFinderMsgUI finderFinderMsgUI) {
        this.f122236d = finderFinderMsgUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f122236d.finish();
        return true;
    }
}
