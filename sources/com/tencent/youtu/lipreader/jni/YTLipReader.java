package com.tencent.youtu.lipreader.jni;

import android.graphics.Bitmap;
import java.io.ByteArrayOutputStream;

/* loaded from: classes9.dex */
public class YTLipReader {
    private static final String TAG = "YTLipReader";
    private long nativePtr;

    public YTLipReader() {
        NativeConstructor();
    }

    private native void NativeConstructor();

    private native void NativeDestructor();

    public static byte[] encodeJpeg(Bitmap bitmap, int i16) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, i16, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    public static byte[] encodePng(Bitmap bitmap, int i16) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, i16, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    public void destroy() {
        NativeDestructor();
    }

    public native String feature();

    public native void feed(float[] fArr, byte[] bArr, int i16, int i17, int i18, float f16, float f17, float f18);

    public void finalize() throws Throwable {
        super.finalize();
        NativeDestructor();
    }

    public native String getImageListJsonStr();

    public native String getVersion();

    public native void init();

    public native String lipReadingFeature();

    public native void reset();
}
