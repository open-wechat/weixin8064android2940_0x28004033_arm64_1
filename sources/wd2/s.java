package wd2;

import android.widget.ScrollView;

/* loaded from: classes.dex */
public final class s implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x3 f391070d;

    public s(x3 x3Var) {
        this.f391070d = x3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        x3 x3Var = this.f391070d;
        ScrollView scrollViewV3 = x3Var.V3();
        if (scrollViewV3 != null) {
            scrollViewV3.smoothScrollTo(0, (int) (x3Var.O3().getTop() - x3Var.R1));
        }
    }
}
