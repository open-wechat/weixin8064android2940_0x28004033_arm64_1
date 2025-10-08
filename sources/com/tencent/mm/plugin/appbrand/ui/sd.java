package com.tencent.mm.plugin.appbrand.ui;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import com.tencent.mm.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public abstract class sd {

    /* renamed from: a, reason: collision with root package name */
    public static volatile WeakReference f84989a;

    public static Drawable a() {
        Bitmap bitmap;
        if (f84989a == null || (bitmap = (Bitmap) f84989a.get()) == null || bitmap.isRecycled()) {
            Resources resources = com.tencent.mm.sdk.platformtools.a3.f181964e;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(R.drawable.cbh));
            arrayList.add(resources);
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/ui/WxaDefaultIcon", "get", "()Landroid/graphics/drawable/Drawable;", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
            Bitmap bitmapDecodeResource = BitmapFactory.decodeResource((Resources) arrayList.get(0), ((Integer) arrayList.get(1)).intValue());
            ie0.a.e(obj, bitmapDecodeResource, "com/tencent/mm/plugin/appbrand/ui/WxaDefaultIcon", "get", "()Landroid/graphics/drawable/Drawable;", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
            f84989a = new WeakReference(bitmapDecodeResource);
        }
        y3.i iVar = new y3.i(com.tencent.mm.sdk.platformtools.a3.f181964e, (Bitmap) f84989a.get());
        iVar.b(true);
        return iVar;
    }
}
