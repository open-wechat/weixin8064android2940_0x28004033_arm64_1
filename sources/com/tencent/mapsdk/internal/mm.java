package com.tencent.mapsdk.internal;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Point;

/* loaded from: classes3.dex */
public final class mm {

    /* renamed from: a, reason: collision with root package name */
    private static final int f31863a = 7;

    /* renamed from: b, reason: collision with root package name */
    private static Canvas f31864b;

    /* renamed from: c, reason: collision with root package name */
    private static int f31865c;

    /* renamed from: d, reason: collision with root package name */
    private static Bitmap[] f31866d;

    /* renamed from: e, reason: collision with root package name */
    private static Bitmap f31867e;

    static {
        Bitmap[] bitmapArr = new Bitmap[7];
        f31866d = bitmapArr;
        bitmapArr[0] = Bitmap.createBitmap(64, 32, Bitmap.Config.ARGB_8888);
        f31866d[1] = Bitmap.createBitmap(128, 32, Bitmap.Config.ARGB_8888);
        f31866d[2] = Bitmap.createBitmap(128, 64, Bitmap.Config.ARGB_8888);
        f31866d[3] = Bitmap.createBitmap(256, 32, Bitmap.Config.ARGB_8888);
        f31866d[4] = Bitmap.createBitmap(256, 128, Bitmap.Config.ARGB_8888);
        f31866d[5] = Bitmap.createBitmap(32, 128, Bitmap.Config.ARGB_8888);
        f31866d[6] = Bitmap.createBitmap(32, 256, Bitmap.Config.ARGB_8888);
        f31864b = new Canvas(f31866d[1]);
        f31865c = 1;
        f31867e = null;
    }

    private static Canvas a(float f16, float f17) {
        int i16 = 0;
        while (i16 < 7 && (f31866d[i16].getWidth() < f16 || f31866d[i16].getHeight() < f17)) {
            i16++;
        }
        if (i16 < 7) {
            f31865c = i16;
            f31864b.setBitmap(f31866d[i16]);
            f31866d[i16].eraseColor(0);
            return f31864b;
        }
        f31865c = f31866d.length;
        int i17 = 1;
        int i18 = 1;
        while (i18 < f16) {
            i18 <<= 1;
        }
        while (i17 < f17) {
            i17 <<= 1;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i18, i17, Bitmap.Config.ARGB_8888);
        f31867e = bitmapCreateBitmap;
        f31864b.setBitmap(bitmapCreateBitmap);
        f31867e.eraseColor(0);
        return f31864b;
    }

    private static Bitmap b() {
        int i16 = f31865c;
        return i16 < 7 ? f31866d[i16] : f31867e;
    }

    private static void a(float f16, float f17, Point point) {
        for (int i16 = 0; i16 < 7; i16++) {
            if (f31866d[i16].getWidth() >= f16 && f31866d[i16].getHeight() >= f17) {
                point.set(f31866d[i16].getWidth(), f31866d[i16].getHeight());
                return;
            }
        }
        int i17 = 1;
        int i18 = 1;
        while (i18 < f16) {
            i18 <<= 1;
        }
        while (i17 < f17) {
            i17 <<= 1;
        }
        point.set(i18, i17);
    }

    private static void a() {
        Bitmap bitmap = f31867e;
        if (bitmap != null) {
            bitmap.recycle();
            f31867e = null;
        }
    }
}
