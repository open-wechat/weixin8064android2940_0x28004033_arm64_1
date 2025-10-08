package j6;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import android.util.LruCache;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowMetrics;
import com.tencent.mm.R;
import com.tencent.mm.ui.vas.VASActivity;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import kotlin.jvm.internal.o;

/* loaded from: classes11.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static int f277439a;

    /* renamed from: b, reason: collision with root package name */
    public static int f277440b;

    /* renamed from: c, reason: collision with root package name */
    public static final dh5.b f277441c = new dh5.b(R.id.u5x);

    /* renamed from: d, reason: collision with root package name */
    public static final dh5.b f277442d = new dh5.b(R.id.u5y);

    /* renamed from: e, reason: collision with root package name */
    public static final LruCache f277443e = new LruCache(10);

    /* renamed from: f, reason: collision with root package name */
    public static final LruCache f277444f = new LruCache(10);

    public static int a() {
        Activity activityA;
        int iHeight;
        if (f277439a <= 0 && (activityA = a.b.c().a()) != null) {
            if (Build.VERSION.SDK_INT >= 30) {
                WindowMetrics currentWindowMetrics = activityA.getWindowManager().getCurrentWindowMetrics();
                o.f(currentWindowMetrics, "getCurrentWindowMetrics(...)");
                iHeight = currentWindowMetrics.getBounds().height();
            } else {
                iHeight = activityA.getResources().getDisplayMetrics().heightPixels;
            }
            f277439a = iHeight;
        }
        return f277439a;
    }

    public static Bitmap b(Bitmap bitmap, int i16, int i17) {
        if (bitmap == null || bitmap.getByteCount() <= 0) {
            return null;
        }
        int iG = g();
        int iA = a();
        Bitmap.Config config = Bitmap.Config.RGB_565;
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(Integer.valueOf(iA));
        arrayList.add(Integer.valueOf(iG));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "c/b", "a", "(Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj, bitmapCreateBitmap, "c/b", "a", "(Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        o.f(bitmapCreateBitmap, "createBitmap(...)");
        new Canvas(bitmapCreateBitmap).drawBitmap(bitmap, i16, i17, (Paint) null);
        return bitmapCreateBitmap;
    }

    public static Bitmap c(View view) {
        try {
            int width = view.getWidth();
            int height = view.getHeight();
            Bitmap.Config config = Bitmap.Config.RGB_565;
            ArrayList arrayList = new ArrayList();
            arrayList.add(config);
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(Integer.valueOf(height));
            arrayList.add(Integer.valueOf(width));
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "c/b", "a", "(Landroid/view/View;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
            ie0.a.e(obj, bitmapCreateBitmap, "c/b", "a", "(Landroid/view/View;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            o.f(bitmapCreateBitmap, "createBitmap(...)");
            view.draw(new Canvas(bitmapCreateBitmap));
            return bitmapCreateBitmap;
        } catch (Exception e16) {
            ch5.b.a("enricwu", "[captureViewUseDraw] throw Exception : " + e16.getMessage());
            return null;
        }
    }

    public static View d(Activity activity) {
        Object objB;
        LruCache lruCache = f277444f;
        Boolean boolValueOf = (Boolean) lruCache.get(Integer.valueOf(activity.hashCode()));
        if (boolValueOf == null && a.b.c().f22f != null) {
            boolValueOf = Boolean.valueOf(activity instanceof VASActivity);
            lruCache.put(Integer.valueOf(activity.hashCode()), boolValueOf);
        }
        return ((o.b(boolValueOf, Boolean.TRUE) && (objB = ch5.c.b(activity, "getWindow", new Class[0], new Object[0])) != null && (objB instanceof Window)) ? ((Window) objB).getDecorView() : activity.getWindow().getDecorView()).getRootView();
    }

    public static yg5.a e(View view, int i16) {
        yg5.a aVarE;
        yg5.a aVar = null;
        if (view != null && view.isAttachedToWindow() && view.getVisibility() == 0 && view.getAlpha() > 2.0E-9f) {
            Rect rect = new Rect();
            if (!view.getGlobalVisibleRect(rect)) {
                return null;
            }
            if (rect.bottom - rect.top > 0 && rect.right - rect.left > 0) {
                aVar = new yg5.a();
                int i17 = rect.left;
                aVar.f436643a = i17;
                int i18 = rect.top;
                aVar.f436644b = i18;
                aVar.f436645c = rect.right - i17;
                aVar.f436646d = rect.bottom - i18;
                sj.c cVar = a.b.c().f22f;
                if (cVar != null) {
                    ((uq1.c) cVar).a(view, aVar.f436647e);
                }
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    if (viewGroup.getChildCount() > 0) {
                        int childCount = viewGroup.getChildCount();
                        for (int i19 = 0; i19 < childCount; i19++) {
                            View childAt = viewGroup.getChildAt(i19);
                            if (childAt != null && (aVarE = e(childAt, i16 + 1)) != null) {
                                aVar.f436648f.add(aVarE);
                            }
                        }
                    }
                }
            }
        }
        return aVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void f(android.app.Activity r8, final android.os.Handler r9, final di5.l r10) throws java.lang.NoSuchFieldException, java.lang.SecurityException {
        /*
            java.lang.String r0 = "handler"
            kotlin.jvm.internal.o.g(r9, r0)
            java.lang.String r0 = "callBack"
            kotlin.jvm.internal.o.g(r10, r0)
            android.view.Window r0 = r8.getWindow()
            android.view.View r0 = r0.getDecorView()
            dh5.b r1 = j6.b.f277442d
            java.lang.Object r0 = r1.a(r0)
            java.lang.String r2 = "FlutterView"
            java.lang.String r3 = "FlutterViewEngine"
            r4 = 0
            if (r0 != 0) goto L39
            java.lang.Object r0 = ch5.c.c(r8, r3)
            if (r0 != 0) goto L26
            goto L2c
        L26:
            java.lang.Object r0 = ch5.c.c(r0, r2)
            if (r0 != 0) goto L2e
        L2c:
            r0 = r4
            goto L39
        L2e:
            android.view.Window r5 = r8.getWindow()
            android.view.View r5 = r5.getDecorView()
            r1.c(r5, r0)
        L39:
            android.view.Window r5 = r8.getWindow()
            android.view.View r5 = r5.getDecorView()
            dh5.b r6 = j6.b.f277441c
            java.lang.Object r5 = r6.a(r5)
            if (r5 != 0) goto L92
            android.view.Window r7 = r8.getWindow()
            android.view.View r7 = r7.getDecorView()
            java.lang.Object r7 = r1.a(r7)
            if (r7 != 0) goto L71
            java.lang.Object r3 = ch5.c.c(r8, r3)
            if (r3 != 0) goto L5e
            goto L64
        L5e:
            java.lang.Object r7 = ch5.c.c(r3, r2)
            if (r7 != 0) goto L66
        L64:
            r7 = r4
            goto L71
        L66:
            android.view.Window r2 = r8.getWindow()
            android.view.View r2 = r2.getDecorView()
            r1.c(r2, r7)
        L71:
            if (r7 == 0) goto L92
            java.lang.String r1 = "renderSurface"
            java.lang.Object r1 = ch5.c.a(r7, r1)
            if (r1 != 0) goto L7c
            goto L93
        L7c:
            java.lang.String r2 = "flutterRenderer"
            java.lang.Object r1 = ch5.c.a(r1, r2)
            if (r1 != 0) goto L85
            goto L93
        L85:
            android.view.Window r8 = r8.getWindow()
            android.view.View r8 = r8.getDecorView()
            r6.c(r8, r1)
            r4 = r1
            goto L93
        L92:
            r4 = r5
        L93:
            boolean r8 = r0 instanceof android.view.View
            if (r8 == 0) goto La3
            r8 = r0
            android.view.View r8 = (android.view.View) r8
            j6.b$$a r1 = new j6.b$$a
            r1.<init>()
            r8.post(r1)
            goto Lab
        La3:
            j6.b$$b r8 = new j6.b$$b
            r8.<init>()
            r9.post(r8)
        Lab:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: j6.b.f(android.app.Activity, android.os.Handler, di5.l):void");
    }

    public static int g() {
        Activity activityA;
        int iWidth;
        if (f277440b <= 0 && (activityA = a.b.c().a()) != null) {
            if (Build.VERSION.SDK_INT >= 30) {
                WindowMetrics currentWindowMetrics = activityA.getWindowManager().getCurrentWindowMetrics();
                o.f(currentWindowMetrics, "getCurrentWindowMetrics(...)");
                iWidth = currentWindowMetrics.getBounds().width();
            } else {
                iWidth = activityA.getResources().getDisplayMetrics().widthPixels;
            }
            f277440b = iWidth;
        }
        return f277440b;
    }
}
