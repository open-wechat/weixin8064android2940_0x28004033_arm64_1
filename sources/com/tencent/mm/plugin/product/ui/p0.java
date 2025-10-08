package com.tencent.mm.plugin.product.ui;

import android.graphics.Bitmap;

/* loaded from: classes13.dex */
public class p0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f144522d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MallProductSelectSkuUI f144523e;

    public p0(MallProductSelectSkuUI mallProductSelectSkuUI, Bitmap bitmap) {
        this.f144523e = mallProductSelectSkuUI;
        this.f144522d = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f144523e.f144413f.setImageBitmap(this.f144522d);
    }
}
