package com.tencent.mm.plugin.finder.live.plugin;

import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class i50 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w50 f106958d;

    public i50(w50 w50Var) {
        this.f106958d = w50Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        w50 w50Var = this.f106958d;
        com.tencent.mm.ui.widget.dialog.i1 i1Var = w50Var.f108813z;
        if (i1Var != null) {
            i1Var.o(null);
        }
        g4Var.clear();
        g4Var.d(0, w50Var.f3734d.getContext().getResources().getColor(R.color.f36152wd), w50Var.f3734d.getContext().getResources().getString(R.string.dmy));
    }
}
