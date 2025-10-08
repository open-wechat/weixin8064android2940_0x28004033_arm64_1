package com.tencent.mm.plugin.finder.ui;

import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class l implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderActivityDescUI f121768d;

    public l(FinderActivityDescUI finderActivityDescUI) {
        this.f121768d = finderActivityDescUI;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        if (g4Var.z()) {
            FinderActivityDescUI finderActivityDescUI = this.f121768d;
            g4Var.d(finderActivityDescUI.A, finderActivityDescUI.getContext().getResources().getColor(R.color.Red_100), FinderActivityDescUI.T6(finderActivityDescUI));
        }
    }
}
