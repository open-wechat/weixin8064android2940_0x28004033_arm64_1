package com.tencent.mm.plugin.fav.ui;

import android.view.MenuItem;

/* loaded from: classes3.dex */
public final class q0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FavChangeTagUI f95665d;

    public q0(FavChangeTagUI favChangeTagUI) {
        this.f95665d = favChangeTagUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f95665d.finish();
        return true;
    }
}
