package com.tencent.mm.plugin.finder.live.widget;

import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class e1 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f111640d;

    public e1(i1 i1Var) {
        this.f111640d = i1Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        if (g4Var.z()) {
            i1 i1Var = this.f111640d;
            g4Var.f(1, i1Var.f112032d.getResources().getString(R.string.f47652e62));
            g4Var.f(2, i1Var.f112032d.getResources().getString(R.string.f47651e61));
            g4Var.f(3, i1Var.f112032d.getResources().getString(R.string.f47653e63));
        }
    }
}
