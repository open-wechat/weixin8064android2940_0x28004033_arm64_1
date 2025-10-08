package com.tencent.mm.plugin.product.ui;

import android.graphics.Bitmap;

/* loaded from: classes13.dex */
public class e1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Bitmap f144480d;

    /* renamed from: e */
    public final /* synthetic */ MallProductSubmitUI f144481e;

    public e1(MallProductSubmitUI mallProductSubmitUI, Bitmap bitmap) {
        this.f144481e = mallProductSubmitUI;
        this.f144480d = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f144481e.f144430n.setImageBitmap(this.f144480d);
    }
}
