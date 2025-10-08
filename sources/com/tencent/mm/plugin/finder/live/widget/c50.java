package com.tencent.mm.plugin.finder.live.widget;

import android.view.MenuItem;

/* loaded from: classes.dex */
public final class c50 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g50 f111406d;

    public c50(g50 g50Var) {
        this.f111406d = g50Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        g50 g50Var = this.f111406d;
        if (itemId == g50Var.f111878J) {
            g50Var.f111879p0 = true;
            g50Var.S();
        } else if (itemId == g50Var.K) {
            g50Var.f111879p0 = false;
            g50Var.S();
        }
    }
}
