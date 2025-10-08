package com.tencent.thumbplayer.caputure;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import com.tencent.thumbplayer.core.common.TPVideoFrame;
import ie0.a;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;

/* loaded from: classes11.dex */
public class TPCaptureUtils {
    private byte _hellAccFlag_;

    private static Bitmap byte2Bitmap(byte[] bArr, int i16, int i17, int i18) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        Bitmap.Config config = Bitmap.Config.RGB_565;
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(Integer.valueOf(i17));
        arrayList.add(Integer.valueOf(i16));
        Object obj = new Object();
        Collections.reverse(arrayList);
        a.d(obj, arrayList.toArray(), "com/tencent/thumbplayer/caputure/TPCaptureUtils", "byte2Bitmap", "([BIII)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        a.e(obj, bitmapCreateBitmap, "com/tencent/thumbplayer/caputure/TPCaptureUtils", "byte2Bitmap", "([BIII)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        bitmapCreateBitmap.copyPixelsFromBuffer(byteBufferWrap);
        if (i18 == 0) {
            return bitmapCreateBitmap;
        }
        Matrix matrix = new Matrix();
        matrix.postRotate(i18);
        int width = bitmapCreateBitmap.getWidth();
        int height = bitmapCreateBitmap.getHeight();
        je0.a aVar = new je0.a();
        aVar.c(Boolean.TRUE);
        aVar.c(matrix);
        aVar.c(Integer.valueOf(height));
        aVar.c(Integer.valueOf(width));
        aVar.c(0);
        aVar.c(0);
        aVar.c(bitmapCreateBitmap);
        Object obj2 = new Object();
        a.d(obj2, aVar.b(), "com/tencent/thumbplayer/caputure/TPCaptureUtils", "byte2Bitmap", "([BIII)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap((Bitmap) aVar.a(0), ((Integer) aVar.a(1)).intValue(), ((Integer) aVar.a(2)).intValue(), ((Integer) aVar.a(3)).intValue(), ((Integer) aVar.a(4)).intValue(), (Matrix) aVar.a(5), ((Boolean) aVar.a(6)).booleanValue());
        a.e(obj2, bitmapCreateBitmap2, "com/tencent/thumbplayer/caputure/TPCaptureUtils", "byte2Bitmap", "([BIII)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
        return bitmapCreateBitmap2;
    }

    public static Bitmap frame2Bitmap(TPVideoFrame tPVideoFrame) {
        int i16;
        int i17;
        byte[][] bArr = tPVideoFrame.data;
        if (bArr.length <= 0 || (i16 = tPVideoFrame.height) == 0 || (i17 = tPVideoFrame.width) == 0) {
            return null;
        }
        return byte2Bitmap(bArr[0], i17, i16, tPVideoFrame.rotation);
    }

    public static Bitmap[] frame2Bitmaps(TPVideoFrame tPVideoFrame) {
        byte[][] bArr = tPVideoFrame.data;
        if (bArr.length <= 0 || tPVideoFrame.height == 0 || tPVideoFrame.width == 0) {
            return null;
        }
        Bitmap[] bitmapArr = new Bitmap[bArr.length];
        int i16 = 0;
        while (true) {
            byte[][] bArr2 = tPVideoFrame.data;
            if (i16 >= bArr2.length) {
                return bitmapArr;
            }
            bitmapArr[i16] = byte2Bitmap(bArr2[i16], tPVideoFrame.width, tPVideoFrame.height, tPVideoFrame.rotation);
            i16++;
        }
    }
}
