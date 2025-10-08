package com.tencent.mm.plugin.finder.search;

import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes2.dex */
public final class g1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFeedSearchUI f118259d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.recyclerview.widget.k2 f118260e;

    public g1(FinderFeedSearchUI finderFeedSearchUI, androidx.recyclerview.widget.k2 k2Var) {
        this.f118259d = finderFeedSearchUI;
        this.f118260e = k2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RecyclerView recyclerView = this.f118259d.L;
        if (recyclerView != null) {
            recyclerView.setItemAnimator(this.f118260e);
        } else {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
    }
}
