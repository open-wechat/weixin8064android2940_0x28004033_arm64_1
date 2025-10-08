package com.tencent.mm.plugin.record.ui;

import android.content.Context;
import android.view.MenuItem;

/* loaded from: classes7.dex */
public class h1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ RecordMsgFileUI f146190d;

    public h1(RecordMsgFileUI recordMsgFileUI) {
        this.f146190d = recordMsgFileUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) this.f146190d.getContext(), 1, false);
        i1Var.f198461i = new f1(this);
        i1Var.f198469q = new g1(this);
        i1Var.u();
        return true;
    }
}
