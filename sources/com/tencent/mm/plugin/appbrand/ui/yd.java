package com.tencent.mm.plugin.appbrand.ui;

import android.content.res.Resources;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.config.AppBrandGlobalSystemConfig;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes8.dex */
public abstract class yd {
    public static void a(ImageView imageView) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaRelievedBuyIconApply", "applyBigIcon", null);
        b(imageView, R.drawable.bvq, AppBrandGlobalSystemConfig.b().Z.f72839m, AppBrandGlobalSystemConfig.b().Z.f72840n, AppBrandGlobalSystemConfig.b().Z.f72841o);
    }

    public static void b(ImageView imageView, int i16, String str, int i17, int i18) {
        int i19;
        if (imageView == null || imageView.getLayoutParams() == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        int i26 = layoutParams.height;
        if (!TextUtils.isEmpty(str) && i17 > 0 && i18 > 0) {
            layoutParams.width = (int) ((i26 * i17) / i18);
            imageView.setLayoutParams(layoutParams);
            wt0.d0.f417016a.a(imageView, str, i16, null);
            return;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        Resources resources = com.tencent.mm.sdk.platformtools.a3.f181964e;
        ArrayList arrayList = new ArrayList();
        arrayList.add(options);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(resources);
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/ui/WxaRelievedBuyIconApply", "applyIcon", "(Landroid/widget/ImageView;ILjava/lang/String;II)V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;ILandroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
        ie0.a.e(obj, BitmapFactory.decodeResource((Resources) arrayList.get(0), ((Integer) arrayList.get(1)).intValue(), (BitmapFactory.Options) arrayList.get(2)), "com/tencent/mm/plugin/appbrand/ui/WxaRelievedBuyIconApply", "applyIcon", "(Landroid/widget/ImageView;ILjava/lang/String;II)V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;ILandroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
        if (options.outWidth > 0 && (i19 = options.outHeight) > 0) {
            layoutParams.width = (int) ((i26 * r6) / i19);
        } else if (i17 > 0 && i18 > 0) {
            layoutParams.width = (int) ((i26 * i17) / i18);
        }
        imageView.setLayoutParams(layoutParams);
        imageView.setImageResource(i16);
    }
}
