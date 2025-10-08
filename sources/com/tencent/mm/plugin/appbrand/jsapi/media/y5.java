package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.graphics.BitmapFactory;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes12.dex */
public final class y5 implements z5 {
    public y5(x5 x5Var) {
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.media.z5
    public h65.j a(AppBrandRuntime appBrandRuntime, String str) {
        com.tencent.mm.vfs.r6 absoluteFile = appBrandRuntime.Z().getAbsoluteFile(str);
        if (absoluteFile == null) {
            return null;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        String strO = absoluteFile.o();
        ArrayList arrayList = new ArrayList();
        arrayList.add(options);
        arrayList.add(strO);
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/jsapi/media/JsApiGetImageInfo$FileStorageImpl", "getImageInfo", "(Lcom/tencent/mm/plugin/appbrand/AppBrandRuntime;Ljava/lang/String;)Lcom/tencent/mm/vending/tuple/Tuple;", "android/graphics/BitmapFactory_EXEC_", "decodeFile", "(Ljava/lang/String;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
        ie0.a.e(obj, BitmapFactory.decodeFile((String) arrayList.get(0), (BitmapFactory.Options) arrayList.get(1)), "com/tencent/mm/plugin/appbrand/jsapi/media/JsApiGetImageInfo$FileStorageImpl", "getImageInfo", "(Lcom/tencent/mm/plugin/appbrand/AppBrandRuntime;Ljava/lang/String;)Lcom/tencent/mm/vending/tuple/Tuple;", "android/graphics/BitmapFactory_EXEC_", "decodeFile", "(Ljava/lang/String;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
        a6 a6Var = new a6(null);
        a6Var.f76871a = options.outWidth;
        a6Var.f76872b = options.outHeight;
        a6Var.f76874d = qd.a.c(options);
        a6Var.f76873c = qd.a.d(options) ? qd.a.b(qd.a.a(absoluteFile.o())) : "up";
        return h65.j.c(c6.RESOLVED, a6Var);
    }
}
