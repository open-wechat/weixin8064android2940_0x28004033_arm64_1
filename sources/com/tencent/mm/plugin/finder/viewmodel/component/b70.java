package com.tencent.mm.plugin.finder.viewmodel.component;

/* loaded from: classes2.dex */
public final class b70 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderTabUIC f125824d;

    public b70(FinderTabUIC finderTabUIC) {
        this.f125824d = finderTabUIC;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f125824d.getActiveFragment().X();
    }
}
