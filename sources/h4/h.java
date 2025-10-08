package h4;

import android.view.accessibility.AccessibilityNodeInfo;

/* loaded from: classes12.dex */
public abstract class h {
    public static Object a(int i16, float f16, float f17, float f18) {
        return new AccessibilityNodeInfo.RangeInfo(i16, f16, f17, f18);
    }

    public static CharSequence b(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.getStateDescription();
    }

    public static void c(AccessibilityNodeInfo accessibilityNodeInfo, CharSequence charSequence) {
        accessibilityNodeInfo.setStateDescription(charSequence);
    }
}
