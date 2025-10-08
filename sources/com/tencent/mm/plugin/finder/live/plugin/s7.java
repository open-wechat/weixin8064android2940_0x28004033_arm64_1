package com.tencent.mm.plugin.finder.live.plugin;

import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class s7 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z7 f108225d;

    public s7(z7 z7Var) {
        this.f108225d = z7Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        z7 z7Var = this.f108225d;
        com.tencent.mm.ui.widget.dialog.i1 i1Var = z7Var.f109232y;
        if (i1Var != null) {
            i1Var.o(null);
        }
        g4Var.clear();
        z7Var.getClass();
        g4Var.d(0, z7Var.f3734d.getContext().getResources().getColor(R.color.f36152wd), z7Var.f3734d.getContext().getResources().getString(R.string.f47498dn1));
    }
}
