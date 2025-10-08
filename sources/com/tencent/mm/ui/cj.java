package com.tencent.mm.ui;

import android.view.MenuItem;

/* loaded from: classes.dex */
public final class cj implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ TipUseDuplicateGroupUI f193362d;

    public cj(TipUseDuplicateGroupUI tipUseDuplicateGroupUI) {
        this.f193362d = tipUseDuplicateGroupUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f193362d.finish();
        return false;
    }
}
