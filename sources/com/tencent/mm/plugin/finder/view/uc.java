package com.tencent.mm.plugin.finder.view;

import android.graphics.Bitmap;

/* loaded from: classes3.dex */
public final class uc implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderLiveShoppingCouponView f125129a;

    public uc(FinderLiveShoppingCouponView finderLiveShoppingCouponView) {
        this.f125129a = finderLiveShoppingCouponView;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        FinderLiveShoppingCouponView finderLiveShoppingCouponView = this.f125129a;
        if (bitmap == null) {
            finderLiveShoppingCouponView.getBackgroundIv().setVisibility(8);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveShoppingCouponView", "on load coupon background, width = " + bitmap.getWidth() + ", height = " + bitmap.getHeight(), null);
        finderLiveShoppingCouponView.getBackgroundIv().post(new tc(bitmap, finderLiveShoppingCouponView));
    }
}
