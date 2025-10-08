package com.tencent.mm.plugin.fav.ui;

/* loaded from: classes13.dex */
public class j0 implements de5.h {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FavBaseUI f95523d;

    public j0(FavBaseUI favBaseUI) {
        this.f95523d = favBaseUI;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "MicroMsg.FavoriteBaseUI#notifyAdapterJob";
    }

    @Override // java.lang.Runnable
    public void run() {
        FavBaseUI favBaseUI = this.f95523d;
        com.tencent.mm.plugin.fav.ui.adapter.b bVarT6 = favBaseUI.T6();
        bVarT6.a();
        bVarT6.c();
        favBaseUI.d7();
    }
}
