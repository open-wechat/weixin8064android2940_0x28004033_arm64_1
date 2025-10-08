package com.tencent.mm.plugin.finder.search;

/* loaded from: classes2.dex */
public final class d2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderFeedSearchUI f118216d;

    public d2(FinderFeedSearchUI finderFeedSearchUI) {
        this.f118216d = finderFeedSearchUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderFeedSearchUI finderFeedSearchUI = this.f118216d;
        finderFeedSearchUI.F1.put(0, finderFeedSearchUI.f118103s);
        finderFeedSearchUI.f7(finderFeedSearchUI.f118108u1, finderFeedSearchUI.U);
    }
}
