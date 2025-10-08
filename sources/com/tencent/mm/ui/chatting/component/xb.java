package com.tencent.mm.ui.chatting.component;

import android.content.Context;
import android.view.MenuItem;

/* loaded from: classes6.dex */
public class xb extends com.tencent.mm.ui.ub {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ tb f188336e;

    public xb(tb tbVar) {
        this.f188336e = tbVar;
    }

    @Override // com.tencent.mm.ui.ub
    public void c(MenuItem menuItem) {
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) this.f188336e.f186947d.g(), 1, true);
        i1Var.f198461i = new vb(this);
        i1Var.f198469q = new wb(this);
        i1Var.u();
    }
}
