package com.tencent.mm.plugin.luckymoney.model;

import android.graphics.Bitmap;

/* loaded from: classes10.dex */
public class r1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Bitmap f136851d;

    /* renamed from: e */
    public final /* synthetic */ int f136852e;

    /* renamed from: f */
    public final /* synthetic */ String f136853f;

    /* renamed from: g */
    public final /* synthetic */ s1 f136854g;

    public r1(s1 s1Var, Bitmap bitmap, int i16, String str) {
        this.f136854g = s1Var;
        this.f136851d = bitmap;
        this.f136852e = i16;
        this.f136853f = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        Bitmap bitmapCreateScaledBitmap;
        s1 s1Var = this.f136854g;
        r2 r2Var = s1Var.f136869f;
        Bitmap bitmap = this.f136851d;
        int i16 = s1Var.f136864a;
        int i17 = s1Var.f136865b;
        boolean z16 = s1Var.f136866c;
        ma5.i iVar = r2.f136855d;
        r2Var.getClass();
        if (z16) {
            is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 6);
        }
        int iCeil = (int) Math.ceil(bitmap.getWidth() * (i16 / bitmap.getHeight()));
        if (iCeil <= 0 || i16 <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyEnvelopeLogic", "createChattingWidgtBubble error\uff0cwantedBitmapWidth\uff1a%s\uff0ctargetHeight\uff1a%s", Integer.valueOf(iCeil), Integer.valueOf(i16));
            bitmapCreateScaledBitmap = null;
        } else {
            bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, iCeil, i16, true);
        }
        q1 q1Var = new q1(this, bitmapCreateScaledBitmap);
        com.tencent.mm.sdk.platformtools.w1 w1Var = this.f136854g.f136868e;
        if (w1Var != null) {
            ((com.tencent.mm.sdk.platformtools.f4) w1Var).a(q1Var);
        } else {
            ((rd5.t0) rd5.t0.f344539d).B(q1Var);
        }
    }
}
