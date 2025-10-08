package com.tencent.mm.plugin.fav.ui;

/* loaded from: classes13.dex */
public class ja implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FavoriteIndexUI f95533d;

    public ja(FavoriteIndexUI favoriteIndexUI) {
        this.f95533d = favoriteIndexUI;
    }

    @Override // java.lang.Runnable
    public void run() throws NumberFormatException {
        a12.n nVar = this.f95533d.f94739s;
        if (nVar != null) {
            nVar.d();
        }
    }
}
