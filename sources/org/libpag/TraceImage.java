package org.libpag;

import android.graphics.Bitmap;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class TraceImage {
    private byte _hellAccFlag_;

    public static void Trace(String str, ByteBuffer byteBuffer, int i16, int i17) {
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i17));
        arrayList.add(Integer.valueOf(i16));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "org/libpag/TraceImage", "Trace", "(Ljava/lang/String;Ljava/nio/ByteBuffer;II)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj, bitmapCreateBitmap, "org/libpag/TraceImage", "Trace", "(Ljava/lang/String;Ljava/nio/ByteBuffer;II)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        bitmapCreateBitmap.copyPixelsFromBuffer(byteBuffer);
        bitmapCreateBitmap.getWidth();
        bitmapCreateBitmap.getHeight();
    }
}
