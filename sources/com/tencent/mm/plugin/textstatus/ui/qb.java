package com.tencent.mm.plugin.textstatus.ui;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public final class qb implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusLikeListActivity f164271d;

    public qb(TextStatusLikeListActivity textStatusLikeListActivity) {
        this.f164271d = textStatusLikeListActivity;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f164271d.onBackPressed();
        return true;
    }
}
