package com.tencent.mm.plugin.finder.profile.widget;

import android.view.MenuItem;
import tw4.t4;

/* loaded from: classes3.dex */
public final class z3 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b4 f117965d;

    public z3(b4 b4Var) {
        this.f117965d = b4Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 0) {
            b4 b4Var = this.f117965d;
            b4Var.c(null, 4, -1);
            b4.b(b4Var);
            b4Var.e();
            com.tencent.mm.ui.widget.dialog.i1 i1Var = b4Var.f117649v;
            if (i1Var != null) {
                i1Var.t();
            }
        }
    }
}
