package com.tencent.mm.plugin.fav.ui;

/* loaded from: classes13.dex */
public final class o2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FavFinderFilterUI f95623d;

    public o2(FavFinderFilterUI favFinderFilterUI) {
        this.f95623d = favFinderFilterUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f95623d.finish();
    }
}
