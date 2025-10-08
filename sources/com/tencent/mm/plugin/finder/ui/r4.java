package com.tencent.mm.plugin.finder.ui;

import android.view.MenuItem;

/* loaded from: classes3.dex */
public final class r4 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderCropAvatarUI f122038d;

    public r4(FinderCropAvatarUI finderCropAvatarUI) {
        this.f122038d = finderCropAvatarUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f122038d.finish();
        return true;
    }
}
