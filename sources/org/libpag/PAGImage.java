package org.libpag;

import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public class PAGImage {
    private byte _hellAccFlag_;
    long nativeContext;

    static {
        fn5.a.a("pag");
        nativeInit();
    }

    public PAGImage(long j16) {
        this.nativeContext = j16;
    }

    public static PAGImage FromAssets(AssetManager assetManager, String str) {
        long jLoadFromAssets = LoadFromAssets(assetManager, str);
        if (jLoadFromAssets == 0) {
            return null;
        }
        return new PAGImage(jLoadFromAssets);
    }

    public static PAGImage FromBitmap(Bitmap bitmap) {
        if (bitmap != null && bitmap.getConfig() == Bitmap.Config.ARGB_4444) {
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Boolean.FALSE);
            arrayList.add(config);
            Collections.reverse(arrayList);
            ie0.a.d(bitmap, arrayList.toArray(), "org/libpag/PAGImage", "FromBitmap", "(Landroid/graphics/Bitmap;)Lorg/libpag/PAGImage;", "android/graphics/Bitmap_EXEC_", "copy", "(Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;");
            Bitmap bitmapCopy = bitmap.copy((Bitmap.Config) arrayList.get(0), ((Boolean) arrayList.get(1)).booleanValue());
            ie0.a.e(bitmap, bitmapCopy, "org/libpag/PAGImage", "FromBitmap", "(Landroid/graphics/Bitmap;)Lorg/libpag/PAGImage;", "android/graphics/Bitmap_EXEC_", "copy", "(Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;");
            bitmap = bitmapCopy;
        }
        long jLoadFromBitmap = LoadFromBitmap(bitmap);
        if (jLoadFromBitmap == 0) {
            return null;
        }
        return new PAGImage(jLoadFromBitmap);
    }

    public static PAGImage FromBytes(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        long jLoadFromBytes = LoadFromBytes(bArr, bArr.length);
        if (jLoadFromBytes == 0) {
            return null;
        }
        return new PAGImage(jLoadFromBytes);
    }

    public static PAGImage FromPath(String str) {
        long jLoadFromPath = LoadFromPath(str);
        if (jLoadFromPath == 0) {
            return null;
        }
        return new PAGImage(jLoadFromPath);
    }

    public static PAGImage FromTexture(int i16, int i17, int i18, int i19) {
        return FromTexture(i16, i17, i18, i19, false);
    }

    private static native long LoadFromAssets(AssetManager assetManager, String str);

    private static native long LoadFromBitmap(Bitmap bitmap);

    private static native long LoadFromBytes(byte[] bArr, int i16);

    private static native long LoadFromPath(String str);

    private static native long LoadFromTexture(int i16, int i17, int i18, int i19, boolean z16);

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

    public static PAGImage FromTexture(int i16, int i17, int i18, int i19, boolean z16) {
        long jLoadFromTexture = LoadFromTexture(i16, i17, i18, i19, z16);
        if (jLoadFromTexture == 0) {
            return null;
        }
        return new PAGImage(jLoadFromTexture);
    }
}
