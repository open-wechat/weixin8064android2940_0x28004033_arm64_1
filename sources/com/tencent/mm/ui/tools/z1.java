package com.tencent.mm.ui.tools;

import android.content.Context;
import android.view.MenuItem;

/* loaded from: classes3.dex */
public class z1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CropImageNewUI f197540d;

    public z1(CropImageNewUI cropImageNewUI) {
        this.f197540d = cropImageNewUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) this.f197540d, 1, false);
        i1Var.f198461i = new x1(this);
        i1Var.f198469q = new y1(this);
        i1Var.u();
        return true;
    }
}
