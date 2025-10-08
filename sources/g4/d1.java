package g4;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import com.tencent.mm.R;

/* loaded from: classes12.dex */
public abstract class d1 {
    public static void a(WindowInsets windowInsets, View view) {
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = (View.OnApplyWindowInsetsListener) view.getTag(R.id.nxg);
        if (onApplyWindowInsetsListener != null) {
            onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets);
        }
    }

    public static v2 b(View view, v2 v2Var, Rect rect) {
        WindowInsets windowInsetsG = v2Var.g();
        if (windowInsetsG != null) {
            return v2.h(view.computeSystemWindowInsets(windowInsetsG, rect), view);
        }
        rect.setEmpty();
        return v2Var;
    }

    public static boolean c(View view, float f16, float f17, boolean z16) {
        return view.dispatchNestedFling(f16, f17, z16);
    }

    public static boolean d(View view, float f16, float f17) {
        return view.dispatchNestedPreFling(f16, f17);
    }

    public static boolean e(View view, int i16, int i17, int[] iArr, int[] iArr2) {
        return view.dispatchNestedPreScroll(i16, i17, iArr, iArr2);
    }

    public static boolean f(View view, int i16, int i17, int i18, int i19, int[] iArr) {
        return view.dispatchNestedScroll(i16, i17, i18, i19, iArr);
    }

    public static ColorStateList g(View view) {
        return view.getBackgroundTintList();
    }

    public static PorterDuff.Mode h(View view) {
        return view.getBackgroundTintMode();
    }

    public static float i(View view) {
        return view.getElevation();
    }

    public static v2 j(View view) throws IllegalAccessException, IllegalArgumentException {
        if (j2.f235900d && view.isAttachedToWindow()) {
            try {
                Object obj = j2.f235897a.get(view.getRootView());
                if (obj != null) {
                    Rect rect = (Rect) j2.f235898b.get(obj);
                    Rect rect2 = (Rect) j2.f235899c.get(obj);
                    if (rect != null && rect2 != null) {
                        int i16 = Build.VERSION.SDK_INT;
                        n2 m2Var = i16 >= 30 ? new m2() : i16 >= 29 ? new l2() : new k2();
                        m2Var.c(x3.d.a(rect.left, rect.top, rect.right, rect.bottom));
                        m2Var.d(x3.d.a(rect2.left, rect2.top, rect2.right, rect2.bottom));
                        v2 v2VarB = m2Var.b();
                        v2VarB.f235962a.s(v2VarB);
                        v2VarB.f235962a.d(view.getRootView());
                        return v2VarB;
                    }
                }
            } catch (IllegalAccessException e16) {
                e16.getMessage();
            }
        }
        return null;
    }

    public static String k(View view) {
        return view.getTransitionName();
    }

    public static float l(View view) {
        return view.getTranslationZ();
    }

    public static float m(View view) {
        return view.getZ();
    }

    public static boolean n(View view) {
        return view.hasNestedScrollingParent();
    }

    public static boolean o(View view) {
        return view.isImportantForAccessibility();
    }

    public static boolean p(View view) {
        return view.isNestedScrollingEnabled();
    }

    public static void q(View view, ColorStateList colorStateList) {
        view.setBackgroundTintList(colorStateList);
    }

    public static void r(View view, PorterDuff.Mode mode) {
        view.setBackgroundTintMode(mode);
    }

    public static void s(View view, float f16) {
        view.setElevation(f16);
    }

    public static void t(View view, boolean z16) {
        view.setNestedScrollingEnabled(z16);
    }

    public static void u(View view, n0 n0Var) {
        if (Build.VERSION.SDK_INT < 30) {
            view.setTag(R.id.nx0, n0Var);
        }
        if (n0Var == null) {
            view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(R.id.nxg));
        } else {
            view.setOnApplyWindowInsetsListener(new c1(view, n0Var));
        }
    }

    public static void v(View view, String str) {
        view.setTransitionName(str);
    }

    public static void w(View view, float f16) {
        view.setTranslationZ(f16);
    }

    public static void x(View view, float f16) {
        view.setZ(f16);
    }

    public static boolean y(View view, int i16) {
        return view.startNestedScroll(i16);
    }

    public static void z(View view) {
        view.stopNestedScroll();
    }
}
