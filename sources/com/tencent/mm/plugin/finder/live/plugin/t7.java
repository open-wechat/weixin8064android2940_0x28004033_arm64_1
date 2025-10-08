package com.tencent.mm.plugin.finder.live.plugin;

import android.view.MenuItem;

/* loaded from: classes3.dex */
public final class t7 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z7 f108385d;

    public t7(z7 z7Var) {
        this.f108385d = z7Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        z7 z7Var = this.f108385d;
        z7Var.getClass();
        if (itemId == 0) {
            com.tencent.mm.ui.widget.dialog.i1 i1Var = z7Var.f109232y;
            if (i1Var != null) {
                i1Var.t();
            }
            aj0.c.e(z7Var.f109223p, aj0.b.f3843y3, null, 2, null);
            ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
            yc2.h0.f433913i.f433960o = true;
        }
    }
}
