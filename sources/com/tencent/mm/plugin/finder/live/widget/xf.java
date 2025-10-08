package com.tencent.mm.plugin.finder.live.widget;

/* loaded from: classes.dex */
public final class xf implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ eg f113631d;

    public xf(int i16, eg egVar, int i17) {
        this.f113631d = egVar;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        eg egVar = this.f113631d;
        g4Var.f(0, egVar.getAllFansCntDesc());
        g4Var.f(1, egVar.getSuperFansCntDesc());
    }
}
