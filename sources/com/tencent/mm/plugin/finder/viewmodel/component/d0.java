package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.MenuItem;

/* loaded from: classes9.dex */
public final class d0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ r0 f126052d;

    public d0(r0 r0Var) {
        this.f126052d = r0Var;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f126052d.onBackPressed();
        return true;
    }
}
