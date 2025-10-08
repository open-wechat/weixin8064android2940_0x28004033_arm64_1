package com.tencent.mm.plugin.fav.ui;

/* loaded from: classes13.dex */
public class j5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FavSelectUI f95528d;

    public j5(FavSelectUI favSelectUI) {
        this.f95528d = favSelectUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        FavSelectUI favSelectUI = this.f95528d;
        favSelectUI.Q.c();
        favSelectUI.d7();
    }
}
