package g4;

import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;

/* loaded from: classes12.dex */
public abstract class a1 {
    public static int a(View view) {
        return view.getAccessibilityLiveRegion();
    }

    public static boolean b(View view) {
        return view.isAttachedToWindow();
    }

    public static boolean c(View view) {
        return view.isLaidOut();
    }

    public static boolean d(View view) {
        return view.isLayoutDirectionResolved();
    }

    public static void e(ViewParent viewParent, View view, View view2, int i16) {
        viewParent.notifySubtreeAccessibilityStateChanged(view, view2, i16);
    }

    public static void f(View view, int i16) {
        view.setAccessibilityLiveRegion(i16);
    }

    public static void g(AccessibilityEvent accessibilityEvent, int i16) {
        accessibilityEvent.setContentChangeTypes(i16);
    }
}
