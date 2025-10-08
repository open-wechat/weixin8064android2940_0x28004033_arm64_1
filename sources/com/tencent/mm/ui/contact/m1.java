package com.tencent.mm.ui.contact;

import android.content.Context;
import android.view.MenuItem;

/* loaded from: classes13.dex */
public class m1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ ContactRemarkImagePreviewUI f194075d;

    public m1(ContactRemarkImagePreviewUI contactRemarkImagePreviewUI) {
        this.f194075d = contactRemarkImagePreviewUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) this.f194075d, 1, false);
        i1Var.f198461i = new k1(this);
        i1Var.f198469q = new l1(this);
        i1Var.u();
        return true;
    }
}
