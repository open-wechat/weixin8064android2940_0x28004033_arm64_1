package com.tencent.mm.plugin.finder.viewmodel.component;

/* loaded from: classes2.dex */
public final class gm implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f126470d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderHorizontalVideoDrawerUIC f126471e;

    public gm(c75.s0 s0Var, FinderHorizontalVideoDrawerUIC finderHorizontalVideoDrawerUIC) {
        this.f126470d = s0Var;
        this.f126471e = finderHorizontalVideoDrawerUIC;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderHorizontalVideoDrawerUIC.C3(this.f126471e, this.f126470d);
    }
}
