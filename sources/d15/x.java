package d15;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.Display;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public abstract class x {
    public static final int a(Window window) {
        Display display;
        kotlin.jvm.internal.o.g(window, "<this>");
        float refreshRate = (Build.VERSION.SDK_INT < 30 || (display = window.getContext().getDisplay()) == null) ? window.getWindowManager().getDefaultDisplay().getRefreshRate() : display.getRefreshRate();
        return fi5.d.b(refreshRate);
    }

    public static final Bitmap b(View view) {
        kotlin.jvm.internal.o.g(view, "<this>");
        if (view instanceof ImageView) {
            Drawable drawable = ((ImageView) view).getDrawable();
            BitmapDrawable bitmapDrawable = drawable instanceof BitmapDrawable ? (BitmapDrawable) drawable : null;
            Bitmap bitmap = bitmapDrawable != null ? bitmapDrawable.getBitmap() : null;
            if (bitmap != null && !bitmap.isRecycled()) {
                return bitmap;
            }
        }
        int width = view.getWidth();
        int height = view.getHeight();
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(height));
        arrayList.add(Integer.valueOf(width));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/ui/fluent/ViewFluentPerformerKt", "getDrawBitmap", "(Landroid/view/View;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/ui/fluent/ViewFluentPerformerKt", "getDrawBitmap", "(Landroid/view/View;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        kotlin.jvm.internal.o.f(bitmapCreateBitmap, "createBitmap(...)");
        view.draw(new Canvas(bitmapCreateBitmap));
        return bitmapCreateBitmap;
    }

    public static Rect c(View view, boolean z16, int i16, Object obj) {
        kotlin.jvm.internal.o.g(view, "<this>");
        Rect rect = new Rect();
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        rect.right = view.getWidth();
        rect.bottom = view.getHeight();
        rect.offsetTo(iArr[0], iArr[1]);
        return rect;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void d(android.content.Intent r4, d15.v r5, java.lang.String r6) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.o.g(r4, r0)
            java.lang.String r0 = "performer"
            kotlin.jvm.internal.o.g(r5, r0)
            java.lang.String r0 = "intent_key_support_performer"
            r1 = 1
            r4.putExtra(r0, r1)
            java.lang.String r0 = "intent_key_ignore_back"
            r4.putExtra(r0, r1)
            r0 = 0
            if (r6 == 0) goto L27
            int r2 = r6.length()
            if (r2 <= 0) goto L1f
            goto L20
        L1f:
            r1 = 0
        L20:
            if (r1 == 0) goto L24
            r1 = r6
            goto L25
        L24:
            r1 = r0
        L25:
            if (r1 != 0) goto L2b
        L27:
            java.lang.String r1 = r5.toString()
        L2b:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "saveViewPerformer businessKey: "
            r2.<init>(r3)
            r2.append(r6)
            java.lang.String r6 = " params: "
            r2.append(r6)
            r2.append(r1)
            java.lang.String r6 = r2.toString()
            java.lang.String r2 = "ViewFluentPerformer"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r6, r0)
            java.lang.String r6 = "intent_key_view_performer"
            r4.putExtra(r6, r1)
            d15.f r4 = d15.v.f207547g
            java.util.HashMap r4 = d15.v.f207549i
            r4.put(r1, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: d15.x.d(android.content.Intent, d15.v, java.lang.String):void");
    }

    public static final void e(Window window, int i16) {
        kotlin.jvm.internal.o.g(window, "<this>");
        window.setBackgroundDrawable(new ColorDrawable(i16));
    }

    public static final void f(Window window) {
        kotlin.jvm.internal.o.g(window, "<this>");
        window.setBackgroundDrawable(new ColorDrawable(0));
        window.getDecorView().setBackgroundColor(0);
    }

    public static final RectF g(Rect rect, Rect rect2) {
        kotlin.jvm.internal.o.g(rect, "<this>");
        kotlin.jvm.internal.o.g(rect2, "rect");
        float fWidth = rect.left / rect2.width();
        if (0.0f >= fWidth) {
            fWidth = 0.0f;
        }
        float fHeight = rect.top / rect2.height();
        if (0.0f >= fHeight) {
            fHeight = 0.0f;
        }
        float fWidth2 = rect.right / rect2.width();
        if (0.0f >= fWidth2) {
            fWidth2 = 0.0f;
        }
        float fHeight2 = rect.bottom / rect2.height();
        return new RectF(fWidth, fHeight, fWidth2, 0.0f < fHeight2 ? fHeight2 : 0.0f);
    }
}
