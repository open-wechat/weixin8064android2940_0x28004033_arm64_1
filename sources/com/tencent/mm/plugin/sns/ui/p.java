package com.tencent.mm.plugin.sns.ui;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public abstract class p {
    public static byte[] a(byte[] bArr) {
        SnsMethodCalculate.markStartTimeMs("coverPngtoJpeg", "com.tencent.mm.plugin.sns.ui.AppBrandPng2JpegHelper");
        int length = bArr.length;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(length));
        arrayList.add(0);
        arrayList.add(bArr);
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/AppBrandPng2JpegHelper", "coverPngtoJpeg", "([B)[B", "android/graphics/BitmapFactory_EXEC_", "decodeByteArray", "([BII)Landroid/graphics/Bitmap;");
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray((byte[]) arrayList.get(0), ((Integer) arrayList.get(1)).intValue(), ((Integer) arrayList.get(2)).intValue());
        ie0.a.e(obj, bitmapDecodeByteArray, "com/tencent/mm/plugin/sns/ui/AppBrandPng2JpegHelper", "coverPngtoJpeg", "([B)[B", "android/graphics/BitmapFactory_EXEC_", "decodeByteArray", "([BII)Landroid/graphics/Bitmap;");
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Boolean.TRUE);
        arrayList2.add(config);
        Collections.reverse(arrayList2);
        ie0.a.d(bitmapDecodeByteArray, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/AppBrandPng2JpegHelper", "coverPngtoJpeg", "([B)[B", "android/graphics/Bitmap_EXEC_", "copy", "(Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;");
        Bitmap bitmapCopy = bitmapDecodeByteArray.copy((Bitmap.Config) arrayList2.get(0), ((Boolean) arrayList2.get(1)).booleanValue());
        ie0.a.e(bitmapDecodeByteArray, bitmapCopy, "com/tencent/mm/plugin/sns/ui/AppBrandPng2JpegHelper", "coverPngtoJpeg", "([B)[B", "android/graphics/Bitmap_EXEC_", "copy", "(Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;");
        Canvas canvas = new Canvas(bitmapCopy);
        canvas.drawColor(-1);
        canvas.drawBitmap(bitmapDecodeByteArray, 0.0f, 0.0f, (Paint) null);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmapCopy.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        SnsMethodCalculate.markEndTimeMs("coverPngtoJpeg", "com.tencent.mm.plugin.sns.ui.AppBrandPng2JpegHelper");
        return byteArray;
    }
}
