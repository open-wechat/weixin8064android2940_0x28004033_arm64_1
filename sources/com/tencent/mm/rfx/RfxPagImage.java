package com.tencent.mm.rfx;

import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.os.Build;
import java.util.ArrayList;
import java.util.Collections;
import qa5.k;

/* loaded from: classes9.dex */
public class RfxPagImage {
    private byte _hellAccFlag_;
    long nativeContext;

    static {
        k.a("xlabeffect");
        nativeInit();
    }

    public RfxPagImage(long j16) {
        this.nativeContext = j16;
    }

    public static RfxPagImage FromAssets(AssetManager assetManager, String str) {
        long jLoadFromAssets = LoadFromAssets(assetManager, str);
        if (jLoadFromAssets == 0) {
            return null;
        }
        return new RfxPagImage(jLoadFromAssets);
    }

    public static RfxPagImage FromBitmap(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        Bitmap.Config config = bitmap.getConfig();
        if (Build.VERSION.SDK_INT >= 26 && config == Bitmap.Config.HARDWARE) {
            return null;
        }
        if (config != Bitmap.Config.ALPHA_8 && (config != Bitmap.Config.ARGB_8888 || !bitmap.isPremultiplied())) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
            ArrayList arrayList = new ArrayList();
            arrayList.add(config2);
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(height));
            arrayList.add(Integer.valueOf(width));
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/rfx/RfxPagImage", "FromBitmap", "(Landroid/graphics/Bitmap;)Lcom/tencent/mm/rfx/RfxPagImage;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
            ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/rfx/RfxPagImage", "FromBitmap", "(Landroid/graphics/Bitmap;)Lcom/tencent/mm/rfx/RfxPagImage;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            new Canvas(bitmapCreateBitmap).drawBitmap(bitmap, 0.0f, 0.0f, new Paint());
            bitmap = bitmapCreateBitmap;
        }
        long jLoadFromBitmap = LoadFromBitmap(bitmap);
        if (jLoadFromBitmap == 0) {
            return null;
        }
        return new RfxPagImage(jLoadFromBitmap);
    }

    public static RfxPagImage FromBytes(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        long jLoadFromBytes = LoadFromBytes(bArr, bArr.length);
        if (jLoadFromBytes == 0) {
            return null;
        }
        return new RfxPagImage(jLoadFromBytes);
    }

    public static RfxPagImage FromPath(String str) {
        long jLoadFromPath = LoadFromPath(str);
        if (jLoadFromPath == 0) {
            return null;
        }
        return new RfxPagImage(jLoadFromPath);
    }

    private static native long LoadFromAssets(AssetManager assetManager, String str);

    private static native long LoadFromBitmap(Bitmap bitmap);

    private static native long LoadFromBytes(byte[] bArr, int i16);

    private static native long LoadFromPath(String str);

    private native void nativeFinalize();

    private native void nativeGetMatrix(float[] fArr);

    private static final native void nativeInit();

    private final native void nativeRelease();

    private native void nativeSetMatrix(float f16, float f17, float f18, float f19, float f26, float f27);

    public void finalize() {
        nativeFinalize();
    }

    public native int height();

    public Matrix matrix() {
        float[] fArr = new float[9];
        nativeGetMatrix(fArr);
        Matrix matrix = new Matrix();
        matrix.setValues(fArr);
        return matrix;
    }

    public void release() {
        nativeRelease();
    }

    public native int scaleMode();

    public void setMatrix(Matrix matrix) {
        float[] fArr = new float[9];
        matrix.getValues(fArr);
        nativeSetMatrix(fArr[0], fArr[3], fArr[1], fArr[4], fArr[2], fArr[5]);
    }

    public native void setScaleMode(int i16);

    public native int width();
}
