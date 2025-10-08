package com.tencent.mm.plugin.finder.live.widget;

import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class zf implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ eg f113796d;

    public zf(int i16, eg egVar, int i17) {
        this.f113796d = egVar;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        eg egVar = this.f113796d;
        g4Var.f(0, egVar.getContext().getString(R.string.f47428lu2));
        g4Var.f(1, egVar.getContext().getString(R.string.luo));
    }
}
