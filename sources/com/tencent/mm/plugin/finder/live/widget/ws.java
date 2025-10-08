package com.tencent.mm.plugin.finder.live.widget;

import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class ws implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zs f113558d;

    public ws(zs zsVar) {
        this.f113558d = zsVar;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        if (g4Var.z()) {
            zs zsVar = this.f113558d;
            g4Var.d(zsVar.T, zsVar.f111497e.getResources().getColor(R.color.f35373ac), zsVar.f111497e.getResources().getString(R.string.nmd));
        }
    }
}
