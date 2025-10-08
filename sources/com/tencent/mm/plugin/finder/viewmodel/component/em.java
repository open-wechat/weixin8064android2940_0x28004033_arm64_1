package com.tencent.mm.plugin.finder.viewmodel.component;

/* loaded from: classes2.dex */
public final class em implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f126249d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderHorizontalVideoDrawerUIC f126250e;

    public em(c75.s0 s0Var, FinderHorizontalVideoDrawerUIC finderHorizontalVideoDrawerUIC) {
        this.f126249d = s0Var;
        this.f126250e = finderHorizontalVideoDrawerUIC;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderHorizontalVideoDrawerUIC.B3(this.f126250e, this.f126249d);
    }
}
