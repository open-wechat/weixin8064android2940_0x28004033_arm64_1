package com.tencent.mm.plugin.textstatus.ui;

import android.view.MenuItem;

/* loaded from: classes3.dex */
public final class gf implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ TextStatusSquareActivity f164010d;

    public gf(TextStatusSquareActivity textStatusSquareActivity) {
        this.f164010d = textStatusSquareActivity;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f164010d.onBackPressed();
        return true;
    }
}
