package s65;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;

/* loaded from: classes3.dex */
public abstract class n6 {
    public static final boolean a(View view, int i16, int i17) {
        kotlin.jvm.internal.o.g(view, "<this>");
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i18 = iArr[0];
        int i19 = iArr[1];
        int measuredWidth = view.getMeasuredWidth() + i18;
        int measuredHeight = view.getMeasuredHeight() + i19;
        if (i18 <= i16 && i16 <= measuredWidth) {
            return i19 <= i17 && i17 <= measuredHeight;
        }
        return false;
    }

    public static final void b(View view, View view2) {
        kotlin.jvm.internal.o.g(view, "<this>");
        c(view, view2, null);
    }

    public static final void c(View view, View view2, ViewGroup.LayoutParams layoutParams) {
        kotlin.jvm.internal.o.g(view, "<this>");
        if (view2 != null && (view instanceof ViewGroup)) {
            ViewParent parent = view2.getParent();
            if (parent != null) {
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(view2);
                } else {
                    parent.toString();
                }
            }
            try {
                if (layoutParams == null) {
                    ((ViewGroup) view).addView(view2);
                } else {
                    ((ViewGroup) view).addView(view2, layoutParams);
                }
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.n("ViewExtension", th6, "safeAddView err parent:" + view2.getParent(), new Object[0]);
                throw th6;
            }
        }
    }
}
