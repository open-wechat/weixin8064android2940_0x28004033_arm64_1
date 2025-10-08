package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.graphics.BitmapFactory;
import android.graphics.Rect;
import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.appcache.u9;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes12.dex */
public final class b6 implements z5 {
    public b6(x5 x5Var) {
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.media.z5
    public h65.j a(AppBrandRuntime appBrandRuntime, String str) throws IOException {
        String strB;
        InputStream inputStreamQ = u9.q(appBrandRuntime, str);
        if (inputStreamQ == null) {
            return h65.j.b(c6.FILE_NOT_FOUND);
        }
        int attributeInt = 0;
        inputStreamQ.mark(0);
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        Rect rect = new Rect();
        ArrayList arrayList = new ArrayList();
        arrayList.add(options);
        arrayList.add(rect);
        arrayList.add(inputStreamQ);
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/jsapi/media/JsApiGetImageInfo$LocalPathImpl", "getImageInfo", "(Lcom/tencent/mm/plugin/appbrand/AppBrandRuntime;Ljava/lang/String;)Lcom/tencent/mm/vending/tuple/Tuple;", "android/graphics/BitmapFactory_EXEC_", "decodeStream", "(Ljava/io/InputStream;Landroid/graphics/Rect;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
        ie0.a.e(obj, BitmapFactory.decodeStream((InputStream) arrayList.get(0), (Rect) arrayList.get(1), (BitmapFactory.Options) arrayList.get(2)), "com/tencent/mm/plugin/appbrand/jsapi/media/JsApiGetImageInfo$LocalPathImpl", "getImageInfo", "(Lcom/tencent/mm/plugin/appbrand/AppBrandRuntime;Ljava/lang/String;)Lcom/tencent/mm/vending/tuple/Tuple;", "android/graphics/BitmapFactory_EXEC_", "decodeStream", "(Ljava/io/InputStream;Landroid/graphics/Rect;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
        a6 a6Var = new a6(null);
        a6Var.f76871a = options.outWidth;
        a6Var.f76872b = options.outHeight;
        a6Var.f76874d = qd.a.c(options);
        boolean zD = qd.a.d(options);
        try {
            inputStreamQ.reset();
        } catch (IOException unused) {
        }
        if (zD) {
            try {
                attributeInt = new ExifInterface(inputStreamQ).getAttributeInt(ExifInterface.TAG_ORIENTATION, 1);
            } catch (Error | Exception unused2) {
            }
            strB = qd.a.b(attributeInt);
        } else {
            strB = "up";
        }
        a6Var.f76873c = strB;
        x8.v1(inputStreamQ);
        return h65.j.c(c6.RESOLVED, a6Var);
    }
}
