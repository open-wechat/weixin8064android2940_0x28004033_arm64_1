package qd1;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;

/* loaded from: classes6.dex */
public final class k extends AccessibilityNodeProvider {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f335551a;

    public k(m mVar) {
        this.f335551a = mVar;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public AccessibilityNodeInfo createAccessibilityNodeInfo(int i16) {
        m mVar = this.f335551a;
        AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain(mVar.f335555a);
        mVar.f335555a.onInitializeAccessibilityNodeInfo(accessibilityNodeInfoObtain);
        if (accessibilityNodeInfoObtain != null) {
            accessibilityNodeInfoObtain.getBoundsInScreen(mVar.f335564j);
        }
        Rect rect = mVar.f335564j;
        int i17 = rect.left;
        Rect rect2 = mVar.f335563i;
        rect.left = i17 - rect2.left;
        rect.top -= rect2.top;
        rect.right += rect2.right;
        rect.bottom += rect2.bottom;
        if (accessibilityNodeInfoObtain != null) {
            accessibilityNodeInfoObtain.setBoundsInScreen(rect);
        }
        return accessibilityNodeInfoObtain;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public boolean performAction(int i16, int i17, Bundle bundle) {
        return this.f335551a.f335555a.performAccessibilityAction(i17, bundle);
    }
}
