package q4;

import android.view.View;

/* loaded from: classes12.dex */
public final class h extends j {
    @Override // q4.j
    public int a(View view, int i16, int i17) {
        if (view.getVisibility() == 8) {
            return 0;
        }
        int baseline = view.getBaseline();
        if (baseline == -1) {
            return Integer.MIN_VALUE;
        }
        return baseline;
    }

    @Override // q4.j
    public n b() {
        return new g(this);
    }

    @Override // q4.j
    public String c() {
        return "BASELINE";
    }

    @Override // q4.j
    public int d(View view, int i16) {
        return 0;
    }
}
