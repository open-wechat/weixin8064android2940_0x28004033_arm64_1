package com.tencent.mm.plugin.luckymoney.model;

import android.graphics.Bitmap;

/* loaded from: classes10.dex */
public class i1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Bitmap f136691d;

    /* renamed from: e */
    public final /* synthetic */ int f136692e;

    /* renamed from: f */
    public final /* synthetic */ String f136693f;

    /* renamed from: g */
    public final /* synthetic */ j1 f136694g;

    public i1(j1 j1Var, Bitmap bitmap, int i16, String str) {
        this.f136694g = j1Var;
        this.f136691d = bitmap;
        this.f136692e = i16;
        this.f136693f = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16;
        j1 j1Var = this.f136694g;
        int i17 = j1Var.f136714b;
        Bitmap bitmapCreateScaledBitmap = (i17 <= 0 || (i16 = j1Var.f136715c) <= 0) ? this.f136691d : Bitmap.createScaledBitmap(this.f136691d, i17, i16, true);
        int i18 = this.f136694g.f136716d;
        Bitmap bitmapO0 = i18 > 0 ? com.tencent.mm.sdk.platformtools.x.o0(bitmapCreateScaledBitmap, false, i18) : com.tencent.mm.sdk.platformtools.x.o0(bitmapCreateScaledBitmap, false, is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 8));
        int i19 = this.f136694g.f136714b;
        int i26 = this.f136694g.f136715c;
        this.f136691d.getWidth();
        this.f136691d.getHeight();
        bitmapO0.getWidth();
        bitmapO0.getHeight();
        ((rd5.t0) rd5.t0.f344539d).B(new h1(this, bitmapO0));
    }
}
