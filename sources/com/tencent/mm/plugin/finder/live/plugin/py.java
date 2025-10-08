package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class py implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f107904d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ cz f107905e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f107906f;

    public py(int i16, cz czVar, int i17) {
        this.f107904d = i16;
        this.f107905e = czVar;
        this.f107906f = i17;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        g4Var.clear();
        int i16 = this.f107906f;
        cz czVar = this.f107905e;
        int i17 = this.f107904d;
        if (i17 == 0) {
            g4Var.f(czVar.f106288r, czVar.f3734d.getContext().getResources().getString(i16));
        } else {
            g4Var.d(czVar.f106288r, czVar.f3734d.getContext().getResources().getColor(i17), czVar.f3734d.getContext().getResources().getString(i16));
        }
    }
}
