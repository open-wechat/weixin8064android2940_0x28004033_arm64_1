package com.tencent.mm.plugin.finder.ui;

/* loaded from: classes2.dex */
public final class di implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderShareFeedRelUI f121393d;

    public di(FinderShareFeedRelUI finderShareFeedRelUI) {
        this.f121393d = finderShareFeedRelUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.plugin.finder.feed.v8 v8Var = this.f121393d.B;
        if (v8Var != null) {
            v8Var.getRecyclerView().setItemAnimator(new pn2.i0());
        } else {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
    }
}
