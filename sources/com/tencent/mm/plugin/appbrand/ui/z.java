package com.tencent.mm.plugin.appbrand.ui;

import android.graphics.Bitmap;

/* loaded from: classes13.dex */
public class z implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Bitmap f85130d;

    /* renamed from: e */
    public final /* synthetic */ a0 f85131e;

    public z(a0 a0Var, Bitmap bitmap) {
        this.f85131e = a0Var;
        this.f85130d = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        a0 a0Var = this.f85131e;
        a0Var.f84266d.Y(this.f85130d);
        a0Var.f84266d.a0(0);
        a0Var.f84266d.d0(0);
    }
}
