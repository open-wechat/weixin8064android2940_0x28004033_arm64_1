package h4;

import android.view.accessibility.AccessibilityManager;

/* loaded from: classes6.dex */
public final class e implements AccessibilityManager.TouchExplorationStateChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final d f258859d;

    public e(d dVar) {
        this.f258859d = dVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e) {
            return this.f258859d.equals(((e) obj).f258859d);
        }
        return false;
    }

    public int hashCode() {
        return this.f258859d.hashCode();
    }

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public void onTouchExplorationStateChanged(boolean z16) {
        this.f258859d.onTouchExplorationStateChanged(z16);
    }
}
