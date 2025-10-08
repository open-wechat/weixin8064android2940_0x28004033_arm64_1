package com.tencent.mm.plugin.finder.feed.ui;

import android.view.MenuItem;

/* loaded from: classes9.dex */
public final class mm implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ OccupyFinderUI28 f104546d;

    public mm(OccupyFinderUI28 occupyFinderUI28) {
        this.f104546d = occupyFinderUI28;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f104546d.finish();
        return false;
    }
}
