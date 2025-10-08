package com.tencent.mm.plugin.fav.ui;

import android.os.SystemClock;

/* loaded from: classes13.dex */
public class c1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FavCleanUI f94970d;

    public c1(FavCleanUI favCleanUI) {
        this.f94970d = favCleanUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        FavCleanUI favCleanUI = this.f94970d;
        com.tencent.mm.plugin.fav.ui.adapter.c cVar = favCleanUI.f94768f;
        if (cVar == null) {
            return;
        }
        if (!cVar.isEmpty() && SystemClock.elapsedRealtime() - favCleanUI.f94782w < 1000) {
            SystemClock.elapsedRealtime();
            favCleanUI.f94773n.postDelayed(this, 500L);
        } else {
            favCleanUI.f94769g = false;
            favCleanUI.f94782w = SystemClock.elapsedRealtime();
            FavCleanUI.K6(favCleanUI);
        }
    }
}
