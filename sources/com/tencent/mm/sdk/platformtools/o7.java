package com.tencent.mm.sdk.platformtools;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes6.dex */
public abstract class o7 {

    /* renamed from: a, reason: collision with root package name */
    public static final wk5.t f182408a;

    /* renamed from: b, reason: collision with root package name */
    public static final String[] f182409b;

    /* renamed from: c, reason: collision with root package name */
    public static final CopyOnWriteArrayList f182410c;

    /* renamed from: d, reason: collision with root package name */
    public static String f182411d;

    /* renamed from: e, reason: collision with root package name */
    public static final Handler f182412e;

    /* renamed from: f, reason: collision with root package name */
    public static final k7 f182413f;

    static {
        String string = MediaStore.Images.Media.EXTERNAL_CONTENT_URI.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        f182408a = new wk5.t(string);
        f182409b = Build.VERSION.SDK_INT >= 29 ? new String[]{"_display_name", "_data", "date_added", "is_pending"} : new String[]{"_display_name", "_data", "date_added"};
        f182410c = new CopyOnWriteArrayList();
        Handler handler = new Handler(Looper.getMainLooper());
        f182412e = handler;
        f182413f = new k7(handler);
    }

    public static final Bitmap a(Activity activity) {
        Bitmap bitmapCreateBitmap;
        View decorView;
        int width;
        int height;
        kotlin.jvm.internal.o.g(activity, "activity");
        try {
            decorView = activity.getWindow().getDecorView();
            kotlin.jvm.internal.o.f(decorView, "getDecorView(...)");
            width = decorView.getWidth();
            height = decorView.getHeight();
        } catch (Throwable th6) {
            m2.e("MicroMsg.ScreenShotUtil", "takeFullScreenShot, failed: " + th6.getMessage(), null);
        }
        if (width == 0 || height == 0) {
            bitmapCreateBitmap = null;
        } else {
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            ArrayList arrayList = new ArrayList();
            arrayList.add(config);
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(height));
            arrayList.add(Integer.valueOf(width));
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/sdk/platformtools/ScreenShotUtil", "takeFullScreenShot", "(Landroid/app/Activity;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
            ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/sdk/platformtools/ScreenShotUtil", "takeFullScreenShot", "(Landroid/app/Activity;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            kotlin.jvm.internal.o.f(bitmapCreateBitmap, "createBitmap(...)");
            decorView.draw(new Canvas(bitmapCreateBitmap));
        }
        if (bitmapCreateBitmap == null) {
            m2.e("MicroMsg.ScreenShotUtil", "takeScreenShot, failed", null);
            return null;
        }
        try {
            Rect rect = new Rect();
            activity.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
            int i16 = rect.top;
            int width2 = activity.getWindowManager().getDefaultDisplay().getWidth();
            int height2 = activity.getWindowManager().getDefaultDisplay().getHeight() - i16;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(Integer.valueOf(height2));
            arrayList2.add(Integer.valueOf(width2));
            arrayList2.add(Integer.valueOf(i16));
            arrayList2.add(0);
            arrayList2.add(bitmapCreateBitmap);
            Object obj2 = new Object();
            Collections.reverse(arrayList2);
            ie0.a.d(obj2, arrayList2.toArray(), "com/tencent/mm/sdk/platformtools/ScreenShotUtil", "takeScreenShot", "(Landroid/app/Activity;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap((Bitmap) arrayList2.get(0), ((Integer) arrayList2.get(1)).intValue(), ((Integer) arrayList2.get(2)).intValue(), ((Integer) arrayList2.get(3)).intValue(), ((Integer) arrayList2.get(4)).intValue());
            ie0.a.e(obj2, bitmapCreateBitmap2, "com/tencent/mm/sdk/platformtools/ScreenShotUtil", "takeScreenShot", "(Landroid/app/Activity;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
            kotlin.jvm.internal.o.f(bitmapCreateBitmap2, "createBitmap(...)");
            return bitmapCreateBitmap2;
        } catch (Throwable th7) {
            m2.s("MicroMsg.ScreenShotUtil", "takeScreenShot, fallback to takeFullScreenShot: " + th7.getMessage(), null);
            return bitmapCreateBitmap;
        }
    }
}
