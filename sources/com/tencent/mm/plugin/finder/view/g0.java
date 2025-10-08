package com.tencent.mm.plugin.finder.view;

import android.view.MenuItem;

/* loaded from: classes2.dex */
public final class g0 implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ h0 f124223d;

    public g0(h0 h0Var) {
        this.f124223d = h0Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        i0 i0Var;
        int itemId = menuItem.getItemId();
        h0 h0Var = this.f124223d;
        if (itemId == 9) {
            i0 i0Var2 = h0Var.f124290h;
            if (i0Var2 != null) {
                i0Var2.e(h0Var.f124288f, false);
                return;
            }
            return;
        }
        if (itemId != 10 || (i0Var = h0Var.f124290h) == null) {
            return;
        }
        i0Var.e(h0Var.f124288f, true);
    }
}
