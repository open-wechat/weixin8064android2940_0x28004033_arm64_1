package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class qs implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f108010d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ bu f108011e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f108012f;

    public qs(int i16, bu buVar, int i17) {
        this.f108010d = i16;
        this.f108011e = buVar;
        this.f108012f = i17;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        g4Var.clear();
        int i16 = this.f108012f;
        bu buVar = this.f108011e;
        int i17 = this.f108010d;
        if (i17 == 0) {
            g4Var.f(buVar.f106159u, buVar.B.getString(i16));
        } else {
            g4Var.d(buVar.f106159u, buVar.B.getColor(i17), buVar.B.getString(i16));
        }
    }
}
