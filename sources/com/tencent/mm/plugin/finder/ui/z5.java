package com.tencent.mm.plugin.finder.ui;

import android.view.MenuItem;

/* loaded from: classes2.dex */
public final class z5 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderFinderSysMsgUI f122307d;

    public z5(FinderFinderSysMsgUI finderFinderSysMsgUI) {
        this.f122307d = finderFinderSysMsgUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f122307d.finish();
        return true;
    }
}
