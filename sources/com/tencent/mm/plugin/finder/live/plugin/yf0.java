package com.tencent.mm.plugin.finder.live.plugin;

import android.view.MenuItem;

/* loaded from: classes3.dex */
public final class yf0 implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ fg0 f109139d;

    public yf0(fg0 fg0Var) {
        this.f109139d = fg0Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        fg0 fg0Var = this.f109139d;
        fg0Var.getClass();
        if (itemId == 0) {
            com.tencent.mm.ui.widget.dialog.i1 i1Var = fg0Var.A;
            if (i1Var != null) {
                i1Var.t();
            }
            fg0Var.t1();
            ((yc2.p0) bv4.n0.c(yc2.p0.class)).f434228v1 = true;
            aj0.c.e(fg0Var.f106631p, aj0.b.f3843y3, null, 2, null);
        }
    }
}
