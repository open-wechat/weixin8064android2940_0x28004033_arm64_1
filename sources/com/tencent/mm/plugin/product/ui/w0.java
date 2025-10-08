package com.tencent.mm.plugin.product.ui;

import android.graphics.Bitmap;

/* loaded from: classes13.dex */
public class w0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Bitmap f144566d;

    /* renamed from: e */
    public final /* synthetic */ x0 f144567e;

    public w0(x0 x0Var, Bitmap bitmap) {
        this.f144567e = x0Var;
        this.f144566d = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f144567e.f144568d.setImageBitmap(this.f144566d);
    }
}
