package com.tencent.mm.plugin.finder.live.viewmodel;

import android.view.MenuItem;
import nt0.kc;

/* loaded from: classes.dex */
public final class k9 implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ o9 f110749d;

    public k9(o9 o9Var) {
        this.f110749d = o9Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        o9 o9Var = this.f110749d;
        if (itemId == 10001) {
            new i62.l(o9Var.f110864y, kc.a() - o9Var.f110865z, new j9(o9Var)).j();
        }
        com.tencent.mm.ui.widget.dialog.i1 i1Var = o9Var.f110852m;
        if (i1Var != null) {
            i1Var.t();
        }
    }
}
