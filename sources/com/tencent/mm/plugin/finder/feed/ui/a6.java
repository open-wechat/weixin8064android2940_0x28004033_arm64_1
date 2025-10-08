package com.tencent.mm.plugin.finder.feed.ui;

/* loaded from: classes2.dex */
public final class a6 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderHotSearchUI f103924d;

    public a6(FinderHotSearchUI finderHotSearchUI) {
        this.f103924d = finderHotSearchUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.plugin.finder.search.a4 a4Var = this.f103924d.f103493r;
        if (a4Var != null) {
            a4Var.b();
        }
    }
}
