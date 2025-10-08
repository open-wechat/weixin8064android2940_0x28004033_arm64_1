package com.tencent.mm.plugin.finder.view;

/* loaded from: classes2.dex */
public final class c4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderColumnFrameLayout f123908d;

    public c4(FinderColumnFrameLayout finderColumnFrameLayout) {
        this.f123908d = finderColumnFrameLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f123908d.getColumnFeedSelectorAdapter().d(false);
    }
}
