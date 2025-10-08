package com.tencent.mm.plugin.finder.ui;

/* loaded from: classes2.dex */
public final class xh implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderShareFeedRelUI f122255d;

    public xh(FinderShareFeedRelUI finderShareFeedRelUI) {
        this.f122255d = finderShareFeedRelUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zk zkVar = this.f122255d.A;
        if (zkVar != null) {
            zkVar.s0();
        } else {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
    }
}
