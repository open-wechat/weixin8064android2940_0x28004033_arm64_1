package com.tencent.mm.plugin.finder.ui.promotion;

/* loaded from: classes9.dex */
public final class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f121953d;

    public p(t tVar) {
        this.f121953d = tVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f121953d.getRecyclerView().requestLayout();
    }
}
