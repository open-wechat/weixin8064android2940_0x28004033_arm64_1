package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.view.MenuItem;
import com.tencent.mm.R;
import wq4.to1;

/* loaded from: classes.dex */
public final class is implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zs f112114d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ to1 f112115e;

    public is(zs zsVar, to1 to1Var) {
        this.f112114d = zsVar;
        this.f112115e = to1Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 1000) {
            zs zsVar = this.f112114d;
            zs.S(zsVar).a();
            to1 to1Var = this.f112115e;
            if (to1Var.getInteger(2) == 1 || to1Var.getInteger(2) == 2) {
                Context context = zsVar.f111497e;
                tw4.u7.m(context, context.getResources().getString(R.string.not));
                return;
            }
            hs hsVar = new hs(zsVar, to1Var);
            if (zsVar.S == null) {
                Context context2 = zsVar.f111497e;
                com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(context2, 1, true);
                i1Var.q(context2.getResources().getString(R.string.nme), 17, context2.getResources().getDimensionPixelSize(R.dimen.f36742ja));
                i1Var.f198461i = new ws(zsVar);
                i1Var.f198469q = new xs(zsVar, hsVar);
                i1Var.f198453d = new ys(zsVar);
                zsVar.S = i1Var;
            }
            com.tencent.mm.ui.widget.dialog.i1 i1Var2 = zsVar.S;
            if (i1Var2 == null || i1Var2.i()) {
                return;
            }
            i1Var2.u();
        }
    }
}
