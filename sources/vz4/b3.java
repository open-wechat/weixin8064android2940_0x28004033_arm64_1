package vz4;

import android.view.ViewTreeObserver;

/* loaded from: classes7.dex */
public class b3 implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d */
    public final /* synthetic */ c3 f387609d;

    /* renamed from: e */
    public final /* synthetic */ boolean f387610e;

    public b3(c3 c3Var, boolean z16) {
        this.f387609d = c3Var;
        this.f387610e = z16;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        c3 c3Var = this.f387609d;
        c3Var.f387626h.getViewTreeObserver().removeOnPreDrawListener(this);
        c3Var.f387627i.setGravity((c3Var.f387626h.getWidth() <= c3Var.clickArea.getWidth() || this.f387610e) ? 3 : 5);
        return true;
    }
}
