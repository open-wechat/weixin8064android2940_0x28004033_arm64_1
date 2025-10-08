package g4;

import android.view.View;
import android.view.ViewParent;

/* loaded from: classes12.dex */
public abstract class a2 {
    public static boolean a(ViewParent viewParent, View view, float f16, float f17, boolean z16) {
        return viewParent.onNestedFling(view, f16, f17, z16);
    }

    public static boolean b(ViewParent viewParent, View view, float f16, float f17) {
        return viewParent.onNestedPreFling(view, f16, f17);
    }

    public static void c(ViewParent viewParent, View view, int i16, int i17, int[] iArr) {
        viewParent.onNestedPreScroll(view, i16, i17, iArr);
    }

    public static void d(ViewParent viewParent, View view, int i16, int i17, int i18, int i19) {
        viewParent.onNestedScroll(view, i16, i17, i18, i19);
    }

    public static void e(ViewParent viewParent, View view, View view2, int i16) {
        viewParent.onNestedScrollAccepted(view, view2, i16);
    }

    public static boolean f(ViewParent viewParent, View view, View view2, int i16) {
        return viewParent.onStartNestedScroll(view, view2, i16);
    }

    public static void g(ViewParent viewParent, View view) {
        viewParent.onStopNestedScroll(view);
    }
}
