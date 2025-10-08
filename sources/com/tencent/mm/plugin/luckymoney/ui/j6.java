package com.tencent.mm.plugin.luckymoney.ui;

import android.content.Context;
import android.view.MenuItem;

/* loaded from: classes10.dex */
public class j6 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyMyRecordUI f138426d;

    public j6(LuckyMoneyMyRecordUI luckyMoneyMyRecordUI) {
        this.f138426d = luckyMoneyMyRecordUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) this.f138426d.getContext(), 1, false);
        i1Var.f198461i = new h6(this);
        i1Var.f198469q = new i6(this);
        i1Var.u();
        return false;
    }
}
