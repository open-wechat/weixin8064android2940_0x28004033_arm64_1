package com.tencent.mm.plugin.finder.live.plugin;

import android.view.MenuItem;

/* loaded from: classes3.dex */
public final class p4 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t4 f107783d;

    public p4(t4 t4Var) {
        this.f107783d = t4Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        t4 t4Var = this.f107783d;
        if (itemId == t4Var.f108356p0) {
            t4.s1(t4Var);
        }
    }
}
