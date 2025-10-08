package com.tencent.mm.plugin.finder.ui;

import android.view.MenuItem;
import wq4.gx0;
import wq4.k92;

/* loaded from: classes.dex */
public final class n1 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gx0 f121841d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderBlackListUI f121842e;

    public n1(gx0 gx0Var, FinderBlackListUI finderBlackListUI) {
        this.f121841d = gx0Var;
        this.f121842e = finderBlackListUI;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 1001) {
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            k32.w wVar = k32.w.f286066e;
            String string = this.f121841d.getString(2);
            if (string == null) {
                string = "";
            }
            FinderBlackListUI finderBlackListUI = this.f121842e;
            wVar.getClass();
            k92 k92Var = new k92();
            k92Var.set(4, string);
            k92Var.set(0, 2);
            k32.u0.r(wVar, k92Var, finderBlackListUI, false, false, null, null, 60, null);
            ah0.v.V(k32.v.f286063d);
        }
    }
}
