package com.tencent.mm.plugin.fav.ui;

/* loaded from: classes13.dex */
public class l0 implements de5.h {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FavBaseUI f95559d;

    public l0(FavBaseUI favBaseUI) {
        this.f95559d = favBaseUI;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "MicroMsg.FavoriteBaseUI#dataSetChangedJob";
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f95559d.f94746z) {
            this.f95559d.b7();
            this.f95559d.T6().c();
            this.f95559d.d7();
        }
    }
}
