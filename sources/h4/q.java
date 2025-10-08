package h4;

import android.view.accessibility.AccessibilityRecord;

/* loaded from: classes12.dex */
public abstract class q {
    public static int a(AccessibilityRecord accessibilityRecord) {
        return accessibilityRecord.getMaxScrollX();
    }

    public static int b(AccessibilityRecord accessibilityRecord) {
        return accessibilityRecord.getMaxScrollY();
    }

    public static void c(AccessibilityRecord accessibilityRecord, int i16) {
        accessibilityRecord.setMaxScrollX(i16);
    }

    public static void d(AccessibilityRecord accessibilityRecord, int i16) {
        accessibilityRecord.setMaxScrollY(i16);
    }
}
