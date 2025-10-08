package h4;

import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.List;

/* loaded from: classes12.dex */
public abstract class m extends AccessibilityNodeProvider {

    /* renamed from: a, reason: collision with root package name */
    public final p f258882a;

    public m(p pVar) {
        this.f258882a = pVar;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public AccessibilityNodeInfo createAccessibilityNodeInfo(int i16) {
        l lVarA = this.f258882a.a(i16);
        if (lVarA == null) {
            return null;
        }
        return lVarA.f258879a;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public List findAccessibilityNodeInfosByText(String str, int i16) {
        this.f258882a.getClass();
        return null;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public boolean performAction(int i16, int i17, Bundle bundle) {
        return this.f258882a.c(i16, i17, bundle);
    }
}
