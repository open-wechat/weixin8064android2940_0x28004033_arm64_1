package com.tencent.mm.plugin.aa.ui;

import android.content.Context;
import android.view.MenuItem;

/* loaded from: classes10.dex */
public class d7 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ wq4.d0 f68423d;

    /* renamed from: e */
    public final /* synthetic */ PaylistAAUI f68424e;

    public d7(PaylistAAUI paylistAAUI, wq4.d0 d0Var) {
        this.f68424e = paylistAAUI;
        this.f68423d = d0Var;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) this.f68424e, 1, false);
        i1Var.f198461i = new z6(this);
        i1Var.f198469q = new c7(this);
        i1Var.u();
        return true;
    }
}
