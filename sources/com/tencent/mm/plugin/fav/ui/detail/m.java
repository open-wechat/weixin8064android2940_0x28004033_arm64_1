package com.tencent.mm.plugin.fav.ui.detail;

import java.security.NoSuchAlgorithmException;

/* loaded from: classes13.dex */
public class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FavoriteFileDetailUI f95164d;

    public m(FavoriteFileDetailUI favoriteFileDetailUI) {
        this.f95164d = favoriteFileDetailUI;
    }

    @Override // java.lang.Runnable
    public void run() throws NoSuchAlgorithmException, ClassNotFoundException {
        int i16 = FavoriteFileDetailUI.f95022l1;
        this.f95164d.U6(true);
    }
}
