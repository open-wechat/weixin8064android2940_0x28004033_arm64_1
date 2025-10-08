package androidx.customview.widget;

import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import h4.p;

/* loaded from: classes12.dex */
public class c extends p {

    /* renamed from: b */
    public final /* synthetic */ d f6788b;

    public c(d dVar) {
        this.f6788b = dVar;
    }

    @Override // h4.p
    public h4.l a(int i16) {
        return new h4.l(AccessibilityNodeInfo.obtain(this.f6788b.obtainAccessibilityNodeInfo(i16).f258879a));
    }

    @Override // h4.p
    public h4.l b(int i16) {
        d dVar = this.f6788b;
        int i17 = i16 == 2 ? dVar.mAccessibilityFocusedVirtualViewId : dVar.mKeyboardFocusedVirtualViewId;
        if (i17 == Integer.MIN_VALUE) {
            return null;
        }
        return a(i17);
    }

    @Override // h4.p
    public boolean c(int i16, int i17, Bundle bundle) {
        return this.f6788b.performAction(i16, i17, bundle);
    }
}
