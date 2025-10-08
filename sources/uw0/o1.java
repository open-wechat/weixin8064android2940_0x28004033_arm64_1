package uw0;

import android.view.ViewTreeObserver;

/* loaded from: classes13.dex */
public final class o1 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p1 f376345d;

    public o1(p1 p1Var) {
        this.f376345d = p1Var;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        p1 p1Var = this.f376345d;
        p1Var.f376365t.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        p1Var.l(true, new n1(p1Var));
    }
}
