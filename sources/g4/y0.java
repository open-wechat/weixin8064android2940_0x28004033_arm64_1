package g4;

import android.graphics.Paint;
import android.view.Display;
import android.view.View;

/* loaded from: classes12.dex */
public abstract class y0 {
    public static int a() {
        return View.generateViewId();
    }

    public static Display b(View view) {
        return view.getDisplay();
    }

    public static int c(View view) {
        return view.getLabelFor();
    }

    public static int d(View view) {
        return view.getLayoutDirection();
    }

    public static int e(View view) {
        return view.getPaddingEnd();
    }

    public static int f(View view) {
        return view.getPaddingStart();
    }

    public static boolean g(View view) {
        return view.isPaddingRelative();
    }

    public static void h(View view, int i16) {
        view.setLabelFor(i16);
    }

    public static void i(View view, Paint paint) {
        view.setLayerPaint(paint);
    }

    public static void j(View view, int i16) {
        view.setLayoutDirection(i16);
    }

    public static void k(View view, int i16, int i17, int i18, int i19) {
        view.setPaddingRelative(i16, i17, i18, i19);
    }
}
