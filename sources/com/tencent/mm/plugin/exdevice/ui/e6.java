package com.tencent.mm.plugin.exdevice.ui;

import android.content.Context;
import android.view.MenuItem;

/* loaded from: classes7.dex */
public class e6 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f6 f93901d;

    public e6(f6 f6Var) {
        this.f93901d = f6Var;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        m14.g.a(11);
        ExdeviceRankInfoUI exdeviceRankInfoUI = this.f93901d.f93912d.f94025a;
        int i16 = ExdeviceRankInfoUI.W;
        exdeviceRankInfoUI.getClass();
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) exdeviceRankInfoUI.getContext(), 1, false);
        i1Var.f198461i = new p6(exdeviceRankInfoUI);
        i1Var.f198469q = new q6(exdeviceRankInfoUI);
        i1Var.u();
        return true;
    }
}
