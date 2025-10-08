package com.tencent.mm.plugin.offline.ui;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes4.dex */
public class a2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Integer f143785d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageView f143786e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Bitmap f143787f;

    public a2(WalletOfflineCoinPurseUI walletOfflineCoinPurseUI, Integer num, ImageView imageView, Bitmap bitmap) {
        this.f143785d = num;
        this.f143786e = imageView;
        this.f143787f = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        int iIntValue = this.f143785d.intValue();
        ImageView imageView = this.f143786e;
        if (imageView instanceof WeImageView) {
            ((WeImageView) imageView).setEnableColorFilter(false);
        }
        imageView.setImageBitmap(com.tencent.mm.sdk.platformtools.x.N(this.f143787f, iIntValue, iIntValue, true, false));
    }
}
