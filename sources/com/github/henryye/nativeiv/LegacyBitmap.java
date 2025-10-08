package com.github.henryye.nativeiv;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.SystemClock;
import com.github.henryye.nativeiv.bitmap.BitmapType;
import com.github.henryye.nativeiv.bitmap.IBitmap;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import v7.c;
import w7.g;

/* loaded from: classes8.dex */
public class LegacyBitmap implements IBitmap<Bitmap> {

    /* renamed from: a, reason: collision with root package name */
    public Bitmap f25697a = null;

    /* renamed from: b, reason: collision with root package name */
    public long f25698b = -1;

    public Bitmap a(InputStream inputStream, ImageDecodeConfig imageDecodeConfig, c cVar) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inPreferredConfig = imageDecodeConfig.mConfig;
        options.inPremultiplied = imageDecodeConfig.mPremultiplyAlpha;
        ArrayList arrayList = new ArrayList();
        arrayList.add(options);
        arrayList.add(null);
        arrayList.add(inputStream);
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/github/henryye/nativeiv/LegacyBitmap", "decodeInputStreamImp", "(Ljava/io/InputStream;Lcom/github/henryye/nativeiv/ImageDecodeConfig;Lcom/github/henryye/nativeiv/bitmap/PictureFormat;)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeStream", "(Ljava/io/InputStream;Landroid/graphics/Rect;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
        Bitmap bitmapDecodeStream = BitmapFactory.decodeStream((InputStream) arrayList.get(0), (Rect) arrayList.get(1), (BitmapFactory.Options) arrayList.get(2));
        ie0.a.e(obj, bitmapDecodeStream, "com/github/henryye/nativeiv/LegacyBitmap", "decodeInputStreamImp", "(Ljava/io/InputStream;Lcom/github/henryye/nativeiv/ImageDecodeConfig;Lcom/github/henryye/nativeiv/bitmap/PictureFormat;)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeStream", "(Ljava/io/InputStream;Landroid/graphics/Rect;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
        if (bitmapDecodeStream == null || bitmapDecodeStream.getConfig() == Bitmap.Config.ARGB_8888) {
            return bitmapDecodeStream;
        }
        g.f389486a.w("Ni.LegacyBitmap", "hy: config not argb-8888", new Object[0]);
        int width = bitmapDecodeStream.getWidth();
        int height = bitmapDecodeStream.getHeight();
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(config);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(Integer.valueOf(height));
        arrayList2.add(Integer.valueOf(width));
        Object obj2 = new Object();
        Collections.reverse(arrayList2);
        ie0.a.d(obj2, arrayList2.toArray(), "com/github/henryye/nativeiv/LegacyBitmap", "decodeInputStreamImp", "(Ljava/io/InputStream;Lcom/github/henryye/nativeiv/ImageDecodeConfig;Lcom/github/henryye/nativeiv/bitmap/PictureFormat;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList2.get(0)).intValue(), ((Integer) arrayList2.get(1)).intValue(), (Bitmap.Config) arrayList2.get(2));
        ie0.a.e(obj2, bitmapCreateBitmap, "com/github/henryye/nativeiv/LegacyBitmap", "decodeInputStreamImp", "(Ljava/io/InputStream;Lcom/github/henryye/nativeiv/ImageDecodeConfig;Lcom/github/henryye/nativeiv/bitmap/PictureFormat;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        new Canvas(bitmapCreateBitmap).drawBitmap(bitmapDecodeStream, 0.0f, 0.0f, (Paint) null);
        bitmapDecodeStream.recycle();
        return bitmapCreateBitmap;
    }

    @Override // com.github.henryye.nativeiv.bitmap.IBitmap
    public void decodeInputStream(InputStream inputStream, ImageDecodeConfig imageDecodeConfig, c cVar) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.f25697a = a(inputStream, imageDecodeConfig, cVar);
        this.f25698b = SystemClock.elapsedRealtime() - jElapsedRealtime;
    }

    @Override // com.github.henryye.nativeiv.bitmap.IBitmap
    public long getDecodeTime() {
        return this.f25698b;
    }

    @Override // com.github.henryye.nativeiv.bitmap.IBitmap
    public BitmapType getType() {
        return BitmapType.Legacy;
    }

    @Override // com.github.henryye.nativeiv.bitmap.IBitmap
    public void recycle() {
        Bitmap bitmap = this.f25697a;
        if (bitmap != null) {
            bitmap.recycle();
        }
    }

    @Override // com.github.henryye.nativeiv.bitmap.IBitmap
    public Bitmap provide() {
        return this.f25697a;
    }
}
