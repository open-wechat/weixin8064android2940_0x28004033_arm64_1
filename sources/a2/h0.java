package a2;

import android.graphics.Bitmap;
import android.os.Build;
import android.util.DisplayMetrics;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes12.dex */
public abstract class h0 {
    public static g0 a(int i16, int i17, int i18, boolean z16, b2.d dVar, int i19, Object obj) {
        b2.d colorSpace;
        Bitmap bitmapCreateBitmap;
        int i26 = (i19 & 4) != 0 ? 0 : i18;
        boolean z17 = (i19 & 8) != 0 ? true : z16;
        if ((i19 & 16) != 0) {
            b2.h hVar = b2.h.f11156a;
            colorSpace = b2.h.f11159d;
        } else {
            colorSpace = dVar;
        }
        kotlin.jvm.internal.o.g(colorSpace, "colorSpace");
        Bitmap.Config configC = e.c(i26);
        if (Build.VERSION.SDK_INT >= 26) {
            bitmapCreateBitmap = l.c(i16, i17, i26, z17, colorSpace);
        } else {
            ArrayList arrayList = new ArrayList();
            arrayList.add(configC);
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i17));
            arrayList.add(Integer.valueOf(i16));
            arrayList.add(null);
            Object obj2 = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj2, arrayList.toArray(), "androidx/compose/ui/graphics/AndroidImageBitmap_androidKt", "ActualImageBitmap-x__-hDU", "(IIIZLandroidx/compose/ui/graphics/colorspace/ColorSpace;)Landroidx/compose/ui/graphics/ImageBitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/util/DisplayMetrics;IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            bitmapCreateBitmap = Bitmap.createBitmap((DisplayMetrics) arrayList.get(0), ((Integer) arrayList.get(1)).intValue(), ((Integer) arrayList.get(2)).intValue(), (Bitmap.Config) arrayList.get(3));
            ie0.a.e(obj2, bitmapCreateBitmap, "androidx/compose/ui/graphics/AndroidImageBitmap_androidKt", "ActualImageBitmap-x__-hDU", "(IIIZLandroidx/compose/ui/graphics/colorspace/ColorSpace;)Landroidx/compose/ui/graphics/ImageBitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/util/DisplayMetrics;IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            kotlin.jvm.internal.o.f(bitmapCreateBitmap, "createBitmap(\n          \u2026   bitmapConfig\n        )");
            bitmapCreateBitmap.setHasAlpha(z17);
        }
        return new d(bitmapCreateBitmap);
    }
}
