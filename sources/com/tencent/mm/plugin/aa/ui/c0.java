package com.tencent.mm.plugin.aa.ui;

import android.content.Context;
import android.view.MenuItem;

/* loaded from: classes8.dex */
public class c0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AAQueryListUI f68396d;

    public c0(AAQueryListUI aAQueryListUI) {
        this.f68396d = aAQueryListUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) this.f68396d, 1, false);
        i1Var.f198461i = new a0(this);
        i1Var.f198469q = new b0(this);
        i1Var.u();
        return true;
    }
}
