package jk4;

import android.view.ViewTreeObserver;

/* loaded from: classes9.dex */
public final class e0 implements ViewTreeObserver.OnScrollChangedListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i0 f280700a;

    public e0(i0 i0Var) {
        this.f280700a = i0Var;
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        i0 i0Var = this.f280700a;
        i0Var.J3();
        if (i0Var.f280724u) {
            i0Var.f280724u = false;
            i0Var.O3(5005, "", "", false, ph5.q0.f327432d);
        }
    }
}
