package com.tencent.mm.plugin.product.ui;

import android.graphics.Bitmap;

/* loaded from: classes13.dex */
public class p1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Bitmap f144524d;

    /* renamed from: e */
    public final /* synthetic */ MallProductUI f144525e;

    public p1(MallProductUI mallProductUI, Bitmap bitmap) {
        this.f144525e = mallProductUI;
        this.f144524d = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f144525e.f144445h.setImageBitmap(this.f144524d);
    }
}
