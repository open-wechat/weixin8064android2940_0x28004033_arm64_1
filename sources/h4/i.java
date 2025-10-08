package h4;

import android.view.accessibility.AccessibilityNodeInfo;

/* loaded from: classes12.dex */
public abstract class i {
    public static k a(boolean z16, int i16, int i17, int i18, int i19, boolean z17, String str, String str2) {
        return new k(new AccessibilityNodeInfo.CollectionItemInfo.Builder().setHeading(z16).setColumnIndex(i16).setRowIndex(i17).setColumnSpan(i18).setRowSpan(i19).setSelected(z17).setRowTitle(str).setColumnTitle(str2).build());
    }

    public static l b(AccessibilityNodeInfo accessibilityNodeInfo, int i16, int i17) {
        AccessibilityNodeInfo child = accessibilityNodeInfo.getChild(i16, i17);
        if (child != null) {
            return new l((Object) child);
        }
        return null;
    }

    public static String c(Object obj) {
        return ((AccessibilityNodeInfo.CollectionItemInfo) obj).getColumnTitle();
    }

    public static String d(Object obj) {
        return ((AccessibilityNodeInfo.CollectionItemInfo) obj).getRowTitle();
    }

    public static AccessibilityNodeInfo.ExtraRenderingInfo e(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.getExtraRenderingInfo();
    }

    public static l f(AccessibilityNodeInfo accessibilityNodeInfo, int i16) {
        AccessibilityNodeInfo parent = accessibilityNodeInfo.getParent(i16);
        if (parent != null) {
            return new l((Object) parent);
        }
        return null;
    }

    public static String g(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.getUniqueId();
    }

    public static boolean h(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.isTextSelectable();
    }

    public static void i(AccessibilityNodeInfo accessibilityNodeInfo, boolean z16) {
        accessibilityNodeInfo.setTextSelectable(z16);
    }

    public static void j(AccessibilityNodeInfo accessibilityNodeInfo, String str) {
        accessibilityNodeInfo.setUniqueId(str);
    }
}
