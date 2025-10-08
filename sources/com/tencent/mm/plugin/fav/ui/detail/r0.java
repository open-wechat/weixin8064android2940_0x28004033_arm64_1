package com.tencent.mm.plugin.fav.ui.detail;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.fav.ui.fa;
import com.tencent.mm.sdk.platformtools.x3;
import java.security.NoSuchAlgorithmException;
import wq4.zk0;

/* loaded from: classes13.dex */
public class r0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ x0 f95185d;

    /* renamed from: e */
    public final /* synthetic */ FavoriteImgDetailUI f95186e;

    public r0(FavoriteImgDetailUI favoriteImgDetailUI, x0 x0Var) {
        this.f95186e = favoriteImgDetailUI;
        this.f95185d = x0Var;
    }

    @Override // java.lang.Runnable
    public void run() throws NoSuchAlgorithmException {
        x0 x0Var = this.f95185d;
        zk0 zk0Var = x0Var.f95209a;
        FavoriteImgDetailUI favoriteImgDetailUI = this.f95186e;
        Bitmap bitmapG = fa.g(zk0Var, favoriteImgDetailUI.f95043p, true);
        if (bitmapG == null) {
            bitmapG = favoriteImgDetailUI.P6(x0Var.f95209a);
        }
        x3.h(new q0(this, bitmapG));
    }
}
