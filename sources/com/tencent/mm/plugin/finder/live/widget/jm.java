package com.tencent.mm.plugin.finder.live.widget;

import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class jm implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zm f112222d;

    public jm(zm zmVar) {
        this.f112222d = zmVar;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        zm zmVar = this.f112222d;
        com.tencent.mm.ui.widget.dialog.i1 i1Var = zmVar.M1;
        if (i1Var != null) {
            i1Var.o(null);
        }
        g4Var.clear();
        g4Var.d(0, zmVar.f111497e.getResources().getColor(R.color.f36152wd), zmVar.f111497e.getResources().getString(R.string.f47967f92));
    }
}
