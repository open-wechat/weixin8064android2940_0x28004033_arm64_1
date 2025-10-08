package com.tencent.mm.plugin.finder.feed.ui;

import android.view.MenuItem;

/* loaded from: classes.dex */
public final class wf implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderPoiAddGuideUI f104857d;

    public wf(FinderPoiAddGuideUI finderPoiAddGuideUI) {
        this.f104857d = finderPoiAddGuideUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f104857d.finish();
        return true;
    }
}
