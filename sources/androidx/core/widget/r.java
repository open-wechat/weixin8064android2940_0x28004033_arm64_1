package androidx.core.widget;

import android.widget.PopupWindow;

/* loaded from: classes12.dex */
public abstract class r {
    public static boolean a(PopupWindow popupWindow) {
        return popupWindow.getOverlapAnchor();
    }

    public static int b(PopupWindow popupWindow) {
        return popupWindow.getWindowLayoutType();
    }

    public static void c(PopupWindow popupWindow, boolean z16) {
        popupWindow.setOverlapAnchor(z16);
    }

    public static void d(PopupWindow popupWindow, int i16) {
        popupWindow.setWindowLayoutType(i16);
    }
}
