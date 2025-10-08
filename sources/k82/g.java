package k82;

import android.util.DisplayMetrics;

/* loaded from: classes3.dex */
public final class g extends androidx.recyclerview.widget.l1 {
    @Override // androidx.recyclerview.widget.l1
    public float j(DisplayMetrics displayMetrics) {
        return 300.0f / (displayMetrics != null ? displayMetrics.densityDpi : 1);
    }

    @Override // androidx.recyclerview.widget.l1
    public int n() {
        return -1;
    }
}
