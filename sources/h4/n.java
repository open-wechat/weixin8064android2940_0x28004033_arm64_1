package h4;

import android.view.accessibility.AccessibilityNodeInfo;

/* loaded from: classes12.dex */
public class n extends m {
    @Override // android.view.accessibility.AccessibilityNodeProvider
    public AccessibilityNodeInfo findFocus(int i16) {
        l lVarB = this.f258882a.b(i16);
        if (lVarB == null) {
            return null;
        }
        return lVarB.f258879a;
    }
}
