package com.tencent.mm.plugin.finder.live.plugin;

import android.view.MenuItem;

/* loaded from: classes3.dex */
public final class j50 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w50 f107049d;

    public j50(w50 w50Var) {
        this.f107049d = w50Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 0) {
            w50 w50Var = this.f107049d;
            com.tencent.mm.ui.widget.dialog.i1 i1Var = w50Var.f108813z;
            if (i1Var != null) {
                i1Var.t();
            }
            aj0.c.e(w50Var.f108803p, aj0.b.f3843y3, null, 2, null);
            ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
            yc2.h0.f433913i.f433960o = true;
        }
    }
}
