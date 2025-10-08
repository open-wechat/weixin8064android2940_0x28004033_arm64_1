package com.tencent.mm.plugin.finder.view;

/* loaded from: classes7.dex */
public final class lg implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderProgressBar f124576d;

    public lg(FinderProgressBar finderProgressBar) {
        this.f124576d = finderProgressBar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderProgressBar finderProgressBar = this.f124576d;
        finderProgressBar.setAlpha(0.0f);
        finderProgressBar.setVisibility(0);
        finderProgressBar.f123620d = true;
    }
}
