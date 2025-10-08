package com.tencent.mm.plugin.record.ui;

import android.content.Context;
import android.view.MenuItem;

/* loaded from: classes7.dex */
public class m implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FavRecordDetailUI f146226d;

    public m(FavRecordDetailUI favRecordDetailUI) {
        this.f146226d = favRecordDetailUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) this.f146226d.getContext(), 1, false);
        i1Var.f198461i = new i(this);
        i1Var.f198469q = new l(this);
        i1Var.u();
        return true;
    }
}
