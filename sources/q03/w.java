package q03;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.HandlerThread;
import android.view.PixelCopy;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import io.flutter.embedding.android.FlutterSurfaceView;
import io.flutter.embedding.engine.renderer.FlutterRenderer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import rd5.t0;
import rd5.u0;

/* loaded from: classes8.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public static final w f332088a = new w();

    /* renamed from: b, reason: collision with root package name */
    public static HandlerThread f332089b;

    /* renamed from: c, reason: collision with root package name */
    public static long f332090c;

    public static Bitmap b(w wVar, View view, Integer num, Integer num2, Bitmap.Config config, int i16, Object obj) throws InterruptedException {
        Bitmap bitmap;
        Integer num3 = (i16 & 2) != 0 ? null : num;
        Integer num4 = (i16 & 4) != 0 ? null : num2;
        Bitmap.Config config2 = (i16 & 8) != 0 ? Bitmap.Config.ARGB_8888 : config;
        wVar.getClass();
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(config2, "config");
        int iIntValue = num3 != null ? num3.intValue() : view.getWidth();
        int iIntValue2 = num4 != null ? num4.intValue() : view.getHeight();
        ArrayList arrayList = new ArrayList();
        arrayList.add(config2);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(iIntValue2));
        arrayList.add(Integer.valueOf(iIntValue));
        Object obj2 = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj2, arrayList.toArray(), "com/tencent/mm/plugin/lite/tasks/SnapShotUtilKt", "getBitmapFromSurfaceView", "(Landroid/view/View;Ljava/lang/Integer;Ljava/lang/Integer;Landroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj2, bitmapCreateBitmap, "com/tencent/mm/plugin/lite/tasks/SnapShotUtilKt", "getBitmapFromSurfaceView", "(Landroid/view/View;Ljava/lang/Integer;Ljava/lang/Integer;Landroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        kotlin.jvm.internal.o.f(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Drawable background = view.getBackground();
        if (background != null) {
            background.draw(canvas);
        }
        if (f332089b == null) {
            int i17 = wd5.i.f391268b;
            HandlerThread handlerThreadA = wd5.f.a("SnapShotUtil", 0);
            f332089b = handlerThreadA;
            handlerThreadA.start();
            m2.j("MicroMsg.SnapShotUtilKt", "start thread SnapShotUtil", null);
        }
        List listA = wVar.a(view, (int) view.getX(), (int) view.getY());
        view.draw(canvas);
        ArrayList arrayList2 = (ArrayList) listA;
        if (!arrayList2.isEmpty()) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                SurfaceView surfaceView = ((t) it.next()).f332083a;
                if (surfaceView instanceof FlutterSurfaceView) {
                    FlutterRenderer attachedRenderer = ((FlutterSurfaceView) surfaceView).getAttachedRenderer();
                    bitmap = attachedRenderer != null ? attachedRenderer.getBitmap() : null;
                    m2.j("MicroMsg.SnapShotUtilKt", "captureFlutterSurfaceView, result:" + bitmap, null);
                } else {
                    CountDownLatch countDownLatch = new CountDownLatch(1);
                    int width = surfaceView.getWidth();
                    int height = surfaceView.getHeight();
                    Bitmap.Config config3 = Bitmap.Config.ARGB_8888;
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(config3);
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList3.add(Integer.valueOf(height));
                    arrayList3.add(Integer.valueOf(width));
                    Object obj3 = new Object();
                    Collections.reverse(arrayList3);
                    ie0.a.d(obj3, arrayList3.toArray(), "com/tencent/mm/plugin/lite/tasks/SnapShotUtilKt", "captureSurfaceView", "(Landroid/view/SurfaceView;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                    Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(((Integer) arrayList3.get(0)).intValue(), ((Integer) arrayList3.get(1)).intValue(), (Bitmap.Config) arrayList3.get(2));
                    ie0.a.e(obj3, bitmapCreateBitmap2, "com/tencent/mm/plugin/lite/tasks/SnapShotUtilKt", "captureSurfaceView", "(Landroid/view/SurfaceView;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                    kotlin.jvm.internal.o.f(bitmapCreateBitmap2, "createBitmap(...)");
                    if (Build.VERSION.SDK_INT >= 26) {
                        u uVar = new u(countDownLatch);
                        HandlerThread handlerThread = f332089b;
                        kotlin.jvm.internal.o.d(handlerThread);
                        PixelCopy.request(surfaceView, bitmapCreateBitmap2, uVar, q3.createFreeHandler(handlerThread.getLooper()));
                    } else {
                        countDownLatch.countDown();
                    }
                    countDownLatch.await();
                    bitmap = bitmapCreateBitmap2;
                }
                if (bitmap != null && !bitmap.isRecycled()) {
                    canvas.drawBitmap(bitmap, r6.f332084b, r6.f332085c, (Paint) null);
                }
            }
        }
        f332090c = System.currentTimeMillis();
        u0 u0Var = t0.f344539d;
        v vVar = v.f332087d;
        t0 t0Var = (t0) u0Var;
        t0Var.getClass();
        t0Var.z(vVar, 60000L, false);
        return bitmapCreateBitmap;
    }

    public final List a(View view, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        if (view instanceof SurfaceView) {
            arrayList.add(new t((SurfaceView) view, i16, i17));
        } else if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i18 = 0; i18 < childCount; i18++) {
                View childAt = viewGroup.getChildAt(i18);
                kotlin.jvm.internal.o.f(childAt, "getChildAt(...)");
                arrayList.addAll(a(childAt, (int) (viewGroup.getX() + i16), (int) (viewGroup.getY() + i17)));
            }
        }
        return arrayList;
    }
}
