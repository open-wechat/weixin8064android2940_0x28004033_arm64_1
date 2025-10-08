package com.tencent.mm.plugin.finder.live.widget;

import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class i2 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z2 f112046d;

    public i2(z2 z2Var) {
        this.f112046d = z2Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        if (g4Var.z()) {
            z2 z2Var = this.f112046d;
            g4Var.d(4, z2Var.f113749a.getContext().getResources().getColor(R.color.f35373ac), z2Var.f113749a.getContext().getResources().getString(R.string.f47617e22));
        }
    }
}
