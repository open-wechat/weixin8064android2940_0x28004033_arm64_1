package com.tencent.mm.plugin.fav.ui;

import java.lang.ref.WeakReference;

/* loaded from: classes13.dex */
public class m0 implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final WeakReference f95583d;

    public m0(FavBaseUI favBaseUI) {
        this.f95583d = new WeakReference(favBaseUI);
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavoriteBaseUI", "[doFavSync] sync finish", null);
        final FavBaseUI favBaseUI = (FavBaseUI) this.f95583d.get();
        if (favBaseUI != null) {
            favBaseUI.runOnUiThread(new Runnable() { // from class: com.tencent.mm.plugin.fav.ui.m0$$a
                @Override // java.lang.Runnable
                public final void run() {
                    boolean zB = w9.f95850a.b();
                    FavBaseUI favBaseUI2 = favBaseUI;
                    if (zB) {
                        favBaseUI2.N6(false);
                    }
                    favBaseUI2.b7();
                    favBaseUI2.T6().c();
                    favBaseUI2.d7();
                    FavBaseUI.L6(favBaseUI2);
                }
            });
        }
        return null;
    }
}
