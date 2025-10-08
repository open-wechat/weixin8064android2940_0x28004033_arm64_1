package com.tencent.mm.plugin.finder.feed.ui;

/* loaded from: classes.dex */
public final class ad implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveVisitorWhiteListUI f103935d;

    public ad(FinderLiveVisitorWhiteListUI finderLiveVisitorWhiteListUI) {
        this.f103935d = finderLiveVisitorWhiteListUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        yc ycVar = FinderLiveVisitorWhiteListUI.C;
        this.f103935d.c7();
    }
}
