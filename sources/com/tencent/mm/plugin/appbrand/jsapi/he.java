package com.tencent.mm.plugin.appbrand.jsapi;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/* loaded from: classes6.dex */
public abstract class he {
    public static String a(String str, com.tencent.mm.plugin.appbrand.service.c0 c0Var) {
        Bitmap bitmapB = com.tencent.mm.plugin.appbrand.page.m5.b(c0Var.I0(), str);
        if (bitmapB == null || bitmapB.isRecycled()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiUtils", "thumb image is null", null);
            return null;
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiUtils", "thumb image is not null ", null);
        int width = bitmapB.getWidth();
        int height = bitmapB.getHeight();
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(height));
        arrayList.add(Integer.valueOf(width));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/jsapi/JsApiUtils", "getImageTempPathFromPkg", "(Ljava/lang/String;Lcom/tencent/mm/plugin/appbrand/service/AppBrandServiceWC;)Ljava/lang/String;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/appbrand/jsapi/JsApiUtils", "getImageTempPathFromPkg", "(Ljava/lang/String;Lcom/tencent/mm/plugin/appbrand/service/AppBrandServiceWC;)Ljava/lang/String;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(-1);
        canvas.drawBitmap(bitmapB, 0.0f, 0.0f, (Paint) null);
        byte[] bArrA = com.tencent.mm.sdk.platformtools.x.a(bitmapCreateBitmap);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiUtils", "bitmap recycle %s", bitmapCreateBitmap);
        bitmapCreateBitmap.recycle();
        bitmapB.recycle();
        if (bArrA.length == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiUtils", "get pkg image data failed" + Arrays.toString(bArrA), null);
            return null;
        }
        com.tencent.mm.vfs.r6 r6VarAllocTempFile = c0Var.getFileSystem().allocTempFile("shareImageTimeline_" + System.currentTimeMillis());
        if (r6VarAllocTempFile == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiUtils", "allocTempFile fail", null);
            return null;
        }
        String strO = r6VarAllocTempFile.o();
        com.tencent.mm.vfs.w6.T(strO, bArrA, 0, bArrA.length);
        return strO;
    }
}
