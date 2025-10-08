package com.tencent.mm.plugin.luckymoney.model;

import android.graphics.Bitmap;

/* loaded from: classes10.dex */
public class l1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f136771d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f136772e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f136773f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ m1 f136774g;

    public l1(m1 m1Var, Bitmap bitmap, int i16, String str) {
        this.f136774g = m1Var;
        this.f136771d = bitmap;
        this.f136772e = i16;
        this.f136773f = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16;
        m1 m1Var = this.f136774g;
        int i17 = m1Var.f136792b;
        Bitmap bitmapCreateScaledBitmap = (i17 <= 0 || (i16 = m1Var.f136793c) <= 0) ? this.f136771d : Bitmap.createScaledBitmap(this.f136771d, i17, i16, true);
        int i18 = this.f136774g.f136792b;
        int i19 = this.f136774g.f136793c;
        this.f136771d.getWidth();
        this.f136771d.getHeight();
        bitmapCreateScaledBitmap.getWidth();
        bitmapCreateScaledBitmap.getHeight();
        ((rd5.t0) rd5.t0.f344539d).B(new k1(this, bitmapCreateScaledBitmap));
    }
}
