package com.tencent.mm.plugin.mv.ui.uic;

import android.view.MenuItem;
import wq4.lh4;

/* loaded from: classes2.dex */
public final class v6 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x6 f142686d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ lh4 f142687e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f142688f;

    public v6(x6 x6Var, lh4 lh4Var, com.tencent.mm.ui.widget.dialog.i1 i1Var) {
        this.f142686d = x6Var;
        this.f142687e = lh4Var;
        this.f142688f = i1Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        x6 x6Var = this.f142686d;
        int i17 = x6Var.f142716e;
        lh4 lh4Var = this.f142687e;
        if (itemId == i17) {
            x6Var.f142720i = np2.c.e(x6Var.getContext()).length() == 0;
            x6Var.C3(true, true, lh4Var);
        } else if (itemId != x6Var.f142717f) {
            this.f142688f.t();
        } else {
            x6Var.f142720i = false;
            x6Var.C3(false, false, lh4Var);
        }
    }
}
