package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class v1 implements x1 {
    @Override // com.tencent.mm.plugin.appbrand.jsapi.media.x1
    public Bitmap O9(InputStream inputStream, Rect rect, BitmapFactory.Options options) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(options);
        arrayList.add(rect);
        arrayList.add(inputStream);
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/jsapi/media/IBitmapFactory$1", "decodeStream", "(Ljava/io/InputStream;Landroid/graphics/Rect;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeStream", "(Ljava/io/InputStream;Landroid/graphics/Rect;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
        Bitmap bitmapDecodeStream = BitmapFactory.decodeStream((InputStream) arrayList.get(0), (Rect) arrayList.get(1), (BitmapFactory.Options) arrayList.get(2));
        ie0.a.e(obj, bitmapDecodeStream, "com/tencent/mm/plugin/appbrand/jsapi/media/IBitmapFactory$1", "decodeStream", "(Ljava/io/InputStream;Landroid/graphics/Rect;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeStream", "(Ljava/io/InputStream;Landroid/graphics/Rect;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
        return bitmapDecodeStream;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.media.x1
    public Bitmap fg(InputStream inputStream) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(inputStream);
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/jsapi/media/IBitmapFactory$1", "decodeStream", "(Ljava/io/InputStream;)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeStream", "(Ljava/io/InputStream;)Landroid/graphics/Bitmap;");
        Bitmap bitmapDecodeStream = BitmapFactory.decodeStream((InputStream) arrayList.get(0));
        ie0.a.e(obj, bitmapDecodeStream, "com/tencent/mm/plugin/appbrand/jsapi/media/IBitmapFactory$1", "decodeStream", "(Ljava/io/InputStream;)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeStream", "(Ljava/io/InputStream;)Landroid/graphics/Bitmap;");
        return bitmapDecodeStream;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.media.x1
    public Bitmap kb(String str, BitmapFactory.Options options) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(options);
        arrayList.add(str);
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/jsapi/media/IBitmapFactory$1", "decodeFile", "(Ljava/lang/String;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeFile", "(Ljava/lang/String;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile((String) arrayList.get(0), (BitmapFactory.Options) arrayList.get(1));
        ie0.a.e(obj, bitmapDecodeFile, "com/tencent/mm/plugin/appbrand/jsapi/media/IBitmapFactory$1", "decodeFile", "(Ljava/lang/String;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeFile", "(Ljava/lang/String;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
        return bitmapDecodeFile;
    }
}
