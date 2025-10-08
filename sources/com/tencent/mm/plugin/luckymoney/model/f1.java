package com.tencent.mm.plugin.luckymoney.model;

import android.graphics.Bitmap;

/* loaded from: classes10.dex */
public class f1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f136605d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f136606e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g1 f136607f;

    public f1(g1 g1Var, Bitmap bitmap, String str) {
        this.f136607f = g1Var;
        this.f136605d = bitmap;
        this.f136606e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16;
        g1 g1Var = this.f136607f;
        int i17 = g1Var.f136664b;
        ((rd5.t0) rd5.t0.f344539d).B(new e1(this, (i17 <= 0 || (i16 = g1Var.f136665c) <= 0) ? this.f136605d : Bitmap.createScaledBitmap(this.f136605d, i17, i16, true)));
    }
}
