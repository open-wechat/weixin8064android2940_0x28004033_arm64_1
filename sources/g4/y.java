package g4;

import android.view.ViewGroup;

/* loaded from: classes12.dex */
public abstract class y {
    public static int a(ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.getLayoutDirection();
    }

    public static int b(ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.getMarginEnd();
    }

    public static int c(ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.getMarginStart();
    }

    public static boolean d(ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.isMarginRelative();
    }

    public static void e(ViewGroup.MarginLayoutParams marginLayoutParams, int i16) {
        marginLayoutParams.resolveLayoutDirection(i16);
    }

    public static void f(ViewGroup.MarginLayoutParams marginLayoutParams, int i16) {
        marginLayoutParams.setLayoutDirection(i16);
    }

    public static void g(ViewGroup.MarginLayoutParams marginLayoutParams, int i16) {
        marginLayoutParams.setMarginEnd(i16);
    }

    public static void h(ViewGroup.MarginLayoutParams marginLayoutParams, int i16) {
        marginLayoutParams.setMarginStart(i16);
    }
}
