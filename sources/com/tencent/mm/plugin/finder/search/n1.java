package com.tencent.mm.plugin.finder.search;

import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes2.dex */
public final class n1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFeedSearchUI f118347d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.recyclerview.widget.k2 f118348e;

    public n1(FinderFeedSearchUI finderFeedSearchUI, androidx.recyclerview.widget.k2 k2Var) {
        this.f118347d = finderFeedSearchUI;
        this.f118348e = k2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RecyclerView recyclerView = this.f118347d.L;
        if (recyclerView != null) {
            recyclerView.setItemAnimator(this.f118348e);
        } else {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
    }
}
