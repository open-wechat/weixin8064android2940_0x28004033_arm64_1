package com.tencent.mm.plugin.appbrand.ui;

import android.graphics.Bitmap;

/* loaded from: classes13.dex */
public class c0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Bitmap f84385d;

    /* renamed from: e */
    public final /* synthetic */ d0 f84386e;

    public c0(d0 d0Var, Bitmap bitmap) {
        this.f84386e = d0Var;
        this.f84385d = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        d0 d0Var = this.f84386e;
        d0Var.f84420d.Y(this.f84385d);
        d0Var.f84420d.a0(0);
        d0Var.f84420d.d0(0);
    }
}
