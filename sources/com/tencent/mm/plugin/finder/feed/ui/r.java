package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Context;
import android.view.MenuItem;

/* loaded from: classes2.dex */
public final class r implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderAlbumTimelineUI f104674d;

    public r(FinderAlbumTimelineUI finderAlbumTimelineUI) {
        this.f104674d = finderAlbumTimelineUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        int i16 = FinderAlbumTimelineUI.I;
        FinderAlbumTimelineUI finderAlbumTimelineUI = this.f104674d;
        finderAlbumTimelineUI.getClass();
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) finderAlbumTimelineUI, 0, false);
        i1Var.f198461i = new k(finderAlbumTimelineUI);
        i1Var.f198469q = new l(finderAlbumTimelineUI);
        i1Var.f198453d = new m(finderAlbumTimelineUI);
        i1Var.u();
        return true;
    }
}
