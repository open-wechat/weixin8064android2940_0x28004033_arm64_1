package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class wv implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f108923d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ yw f108924e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f108925f;

    public wv(int i16, yw ywVar, int i17) {
        this.f108923d = i16;
        this.f108924e = ywVar;
        this.f108925f = i17;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        g4Var.clear();
        int i16 = this.f108925f;
        yw ywVar = this.f108924e;
        int i17 = this.f108923d;
        if (i17 == 0) {
            g4Var.f(ywVar.f109179t, ywVar.A.getString(i16));
        } else {
            g4Var.d(ywVar.f109179t, ywVar.A.getColor(i17), ywVar.A.getString(i16));
        }
    }
}
