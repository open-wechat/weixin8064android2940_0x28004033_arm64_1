package com.tencent.mm.plugin.finder.view;

import android.graphics.Bitmap;

/* loaded from: classes3.dex */
public final class tc implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f125078d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderLiveShoppingCouponView f125079e;

    public tc(Bitmap bitmap, FinderLiveShoppingCouponView finderLiveShoppingCouponView) {
        this.f125078d = bitmap;
        this.f125079e = finderLiveShoppingCouponView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmap = this.f125078d;
        FinderLiveShoppingCouponView finderLiveShoppingCouponView = this.f125079e;
        finderLiveShoppingCouponView.getBackgroundIv().setVisibility(0);
        finderLiveShoppingCouponView.getBackgroundIv().getLayoutParams().width = (int) (finderLiveShoppingCouponView.getBackgroundIv().getHeight() * (bitmap.getWidth() / bitmap.getHeight()));
        finderLiveShoppingCouponView.getBackgroundIv().setImageBitmap(bitmap);
    }
}
