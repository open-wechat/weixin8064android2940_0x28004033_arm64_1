package com.tencent.mm.plugin.fav.ui;

/* loaded from: classes13.dex */
public class b1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FavCleanUI f94943d;

    public b1(FavCleanUI favCleanUI) {
        this.f94943d = favCleanUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        FavCleanUI favCleanUI = this.f94943d;
        com.tencent.mm.plugin.fav.ui.adapter.c cVar = favCleanUI.f94768f;
        if (cVar != null) {
            cVar.a();
        }
        favCleanUI.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavCleanUI", "on storage change, try refresh job", null);
        com.tencent.mm.sdk.platformtools.q3 q3Var = favCleanUI.f94773n;
        Runnable runnable = favCleanUI.f94783x;
        q3Var.removeCallbacks(runnable);
        q3Var.post(runnable);
    }
}
