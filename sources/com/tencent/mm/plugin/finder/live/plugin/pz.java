package com.tencent.mm.plugin.finder.live.plugin;

import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class pz implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i00 f107907d;

    public pz(i00 i00Var) {
        this.f107907d = i00Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        if (g4Var.z()) {
            i00 i00Var = this.f107907d;
            g4Var.d(4, i00Var.f106933m.getContext().getResources().getColor(R.color.f35373ac), i00Var.f106933m.getContext().getResources().getString(R.string.f47617e22));
        }
    }
}
