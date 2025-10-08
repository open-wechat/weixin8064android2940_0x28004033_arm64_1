package g4;

import android.view.View;
import android.view.WindowInsets;

/* loaded from: classes12.dex */
public abstract class e1 {
    public static v2 a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        v2 v2VarH = v2.h(rootWindowInsets, null);
        t2 t2Var = v2VarH.f235962a;
        t2Var.s(v2VarH);
        t2Var.d(view.getRootView());
        return v2VarH;
    }

    public static int b(View view) {
        return view.getScrollIndicators();
    }

    public static void c(View view, int i16) {
        view.setScrollIndicators(i16);
    }

    public static void d(View view, int i16, int i17) {
        view.setScrollIndicators(i16, i17);
    }
}
