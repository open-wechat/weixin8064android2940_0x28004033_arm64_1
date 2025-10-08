package com.tencent.mm.plugin.product.ui;

import android.graphics.Bitmap;

/* loaded from: classes12.dex */
public class z implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Bitmap f144573d;

    /* renamed from: e */
    public final /* synthetic */ a0 f144574e;

    public z(a0 a0Var, Bitmap bitmap) {
        this.f144574e = a0Var;
        this.f144573d = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f144574e.f144462d.setImageBitmap(this.f144573d);
    }
}
