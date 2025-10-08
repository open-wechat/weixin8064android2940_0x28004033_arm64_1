package com.tencent.mm.plugin.scanner.model;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.YuvImage;
import java.io.ByteArrayOutputStream;

/* loaded from: classes10.dex */
public final class o2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p2 f149676d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ byte[] f149677e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Point f149678f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f149679g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f149680h;

    public o2(p2 p2Var, byte[] bArr, Point point, int i16, long j16) {
        this.f149676d = p2Var;
        this.f149677e = bArr;
        this.f149678f = point;
        this.f149679g = i16;
        this.f149680h = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Point point;
        byte[] bArr = this.f149677e;
        int i16 = this.f149679g;
        long j16 = this.f149680h;
        p2 p2Var = this.f149676d;
        p2Var.getClass();
        try {
            if (!(!(bArr.length == 0)) || (point = this.f149678f) == null) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            YuvImage yuvImage = new YuvImage(bArr, 17, point.x, point.y, null);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            yuvImage.compressToJpeg(new Rect(0, 0, point.x, point.y), 100, byteArrayOutputStream);
            Bitmap bitmapC = com.tencent.mm.sdk.platformtools.x.C(byteArrayOutputStream.toByteArray());
            int iCurrentTimeMillis = (int) (System.currentTimeMillis() - jCurrentTimeMillis);
            if (bitmapC != null) {
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                Bitmap bitmapS0 = com.tencent.mm.sdk.platformtools.x.s0(bitmapC, i16);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslateHandler", "processFrame decode cost %d, rotate cost %d", Integer.valueOf(iCurrentTimeMillis), Integer.valueOf((int) (System.currentTimeMillis() - jCurrentTimeMillis2)));
                if (bitmapS0 != null) {
                    String strAa = ((com.tencent.mm.plugin.scanner.t0) ((com.tencent.mm.plugin.scanner.z) bv4.n0.c(com.tencent.mm.plugin.scanner.z.class))).aa("jpg");
                    kotlin.jvm.internal.o.d(strAa);
                    p2Var.e(strAa, 0, bitmapS0, j16);
                }
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ScanTranslateHandler", e16, "scanTranslate processFrame exception", new Object[0]);
        }
    }
}
