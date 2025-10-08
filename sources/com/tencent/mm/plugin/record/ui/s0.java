package com.tencent.mm.plugin.record.ui;

import android.content.Context;
import android.view.MenuItem;

/* loaded from: classes7.dex */
public class s0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f146256d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RecordMsgDetailUI f146257e;

    public s0(RecordMsgDetailUI recordMsgDetailUI, boolean z16) {
        this.f146257e = recordMsgDetailUI;
        this.f146256d = z16;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        RecordMsgDetailUI recordMsgDetailUI = this.f146257e;
        com.tencent.mm.modelstat.b.b(recordMsgDetailUI.f146059x, 1);
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) recordMsgDetailUI.getContext(), 1, false);
        i1Var.f198461i = new o0(this);
        i1Var.A = new p0(this);
        i1Var.f198469q = new r0(this);
        i1Var.u();
        return true;
    }
}
