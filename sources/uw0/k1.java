package uw0;

import android.view.ViewTreeObserver;

/* loaded from: classes13.dex */
public final class k1 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p1 f376333d;

    public k1(p1 p1Var) {
        this.f376333d = p1Var;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        p1 p1Var = this.f376333d;
        p1Var.f376355g.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        if (p1Var.I == p0.f376347d) {
            p1Var.d(p1Var.E);
        }
    }
}
