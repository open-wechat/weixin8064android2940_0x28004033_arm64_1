package h4;

import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;

/* loaded from: classes12.dex */
public abstract class g {
    public static k a(int i16, int i17, int i18, int i19, boolean z16) {
        return new k(AccessibilityNodeInfo.CollectionItemInfo.obtain(i16, i17, i18, i19, z16));
    }

    public static Object b(int i16, float f16, float f17, float f18) {
        return AccessibilityNodeInfo.RangeInfo.obtain(i16, f16, f17, f18);
    }

    public static Bundle c(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.getExtras();
    }
}
