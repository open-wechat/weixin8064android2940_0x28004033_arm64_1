package com.tencent.mm.plugin.finder.live.plugin;

import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class xf0 implements tw4.o4 {

    /* renamed from: d */
    public final /* synthetic */ fg0 f108998d;

    public xf0(fg0 fg0Var) {
        this.f108998d = fg0Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        fg0 fg0Var = this.f108998d;
        com.tencent.mm.ui.widget.dialog.i1 i1Var = fg0Var.A;
        if (i1Var != null) {
            i1Var.o(null);
        }
        g4Var.clear();
        fg0Var.getClass();
        g4Var.d(0, fg0Var.f3734d.getContext().getResources().getColor(R.color.wd), fg0Var.f3734d.getContext().getResources().getString(R.string.dmg));
    }
}
