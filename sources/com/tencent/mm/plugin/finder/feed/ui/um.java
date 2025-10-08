package com.tencent.mm.plugin.finder.feed.ui;

import android.view.MenuItem;

/* loaded from: classes.dex */
public final class um implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ OccupyFinderUI32 f104800d;

    public um(OccupyFinderUI32 occupyFinderUI32) {
        this.f104800d = occupyFinderUI32;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f104800d.finish();
        return true;
    }
}
