package cp0;

import android.view.ViewTreeObserver;

/* loaded from: classes6.dex */
public final class y0 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f205114d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ pq0.a0 f205115e;

    public y0(i1 i1Var, pq0.a0 a0Var) {
        this.f205114d = i1Var;
        this.f205115e = a0Var;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        i1 i1Var = this.f205114d;
        i1Var.j4().getViewTreeObserver().removeOnGlobalLayoutListener(this);
        i1.l4(i1Var, this.f205115e, null, 2, null);
    }
}
