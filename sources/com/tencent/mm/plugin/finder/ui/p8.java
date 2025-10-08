package com.tencent.mm.plugin.finder.ui;

/* loaded from: classes.dex */
public final class p8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveShareProductUI f121914d;

    public p8(FinderLiveShareProductUI finderLiveShareProductUI) {
        this.f121914d = finderLiveShareProductUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f121914d.finish();
    }
}
