package np0;

import android.view.ViewTreeObserver;

/* loaded from: classes6.dex */
public final class w0 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j2 f313238d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ pq0.a0 f313239e;

    public w0(j2 j2Var, pq0.a0 a0Var) {
        this.f313238d = j2Var;
        this.f313239e = a0Var;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        j2 j2Var = this.f313238d;
        j2Var.s4().getViewTreeObserver().removeOnGlobalLayoutListener(this);
        j2.v4(j2Var, this.f313239e, null, 2, null);
    }
}
