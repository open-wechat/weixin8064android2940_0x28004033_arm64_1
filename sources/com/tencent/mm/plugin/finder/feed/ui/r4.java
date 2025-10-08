package com.tencent.mm.plugin.finder.feed.ui;

import android.view.MenuItem;

/* loaded from: classes2.dex */
public final class r4 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderGalleryUI f104681d;

    public r4(FinderGalleryUI finderGalleryUI) {
        this.f104681d = finderGalleryUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        FinderGalleryUI finderGalleryUI = this.f104681d;
        finderGalleryUI.T6().j();
        finderGalleryUI.finish();
        return true;
    }
}
