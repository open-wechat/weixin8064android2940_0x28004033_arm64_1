package com.tencent.mm.plugin.luckymoney.model;

import android.graphics.Bitmap;
import android.graphics.Rect;
import com.tencent.mm.R;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes10.dex */
public class o1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Bitmap f136816d;

    /* renamed from: e */
    public final /* synthetic */ int f136817e;

    /* renamed from: f */
    public final /* synthetic */ String f136818f;

    /* renamed from: g */
    public final /* synthetic */ p1 f136819g;

    public o1(p1 p1Var, Bitmap bitmap, int i16, String str) {
        this.f136819g = p1Var;
        this.f136816d = bitmap;
        this.f136817e = i16;
        this.f136818f = str;
    }

    @Override // java.lang.Runnable
    public void run() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Bitmap bitmapN;
        p1 p1Var = this.f136819g;
        r2 r2Var = p1Var.f136832g;
        Bitmap bitmap = this.f136816d;
        int i16 = p1Var.f136826a;
        int i17 = p1Var.f136827b;
        boolean z16 = p1Var.f136828c;
        ma5.i iVar = r2.f136855d;
        r2Var.getClass();
        int iB = i17 - is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 24);
        int iCeil = (int) Math.ceil(bitmap.getWidth() * (i16 / bitmap.getHeight()));
        bitmap.getWidth();
        bitmap.getHeight();
        if (iCeil <= 0 || i16 <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyEnvelopeLogic", "createChattingBubble error\uff0cwantedBitmapWidth\uff1a%s\uff0ctargetHeight\uff1a%s", Integer.valueOf(iCeil), Integer.valueOf(i16));
            bitmapN = null;
        } else {
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, iCeil, i16, true);
            int i18 = iCeil - iB;
            if (i18 < 0) {
                i18 = 0;
            }
            bitmapN = com.tencent.mm.sdk.platformtools.x.n(com.tencent.mm.sdk.platformtools.x.V(bitmapCreateScaledBitmap, new Rect(i18, 0, iCeil, i16), false), z16 ? R.drawable.bzs : R.drawable.bzy);
        }
        n1 n1Var = new n1(this, bitmapN);
        com.tencent.mm.sdk.platformtools.q3 q3Var = this.f136819g.f136831f;
        if (q3Var != null) {
            q3Var.post(n1Var);
        } else {
            ((rd5.t0) rd5.t0.f344539d).B(n1Var);
        }
    }
}
