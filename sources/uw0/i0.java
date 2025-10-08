package uw0;

import android.view.ViewTreeObserver;

/* loaded from: classes13.dex */
public final class i0 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p1 f376324d;

    public i0(p1 p1Var) {
        this.f376324d = p1Var;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        p1 p1Var = this.f376324d;
        if (p1Var.f376366u.getHeight() > 0) {
            p1Var.f376365t.getLayoutParams().height = p1Var.f376366u.getHeight();
        }
    }
}
