package rq0;

import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;

/* loaded from: classes6.dex */
public final class p2 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c5 f348242d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.maas.moviecomposing.c f348243e;

    public p2(c5 c5Var, com.tencent.maas.moviecomposing.c cVar) {
        this.f348242d = c5Var;
        this.f348243e = cVar;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        c5 c5Var = this.f348242d;
        c5Var.r4().getViewTreeObserver().removeOnGlobalLayoutListener(this);
        float width = c5Var.r4().getWidth();
        float height = c5Var.r4().getHeight();
        FrameLayout frameLayoutP4 = c5Var.p4();
        com.tencent.maas.moviecomposing.c cVar = this.f348243e;
        Float fA = mr0.b.a(cVar);
        mr0.b.b(frameLayoutP4, fA != null ? fA.floatValue() : 0.5625f, width, height);
        FrameLayout frameLayoutQ4 = c5Var.q4();
        Float fA2 = mr0.b.a(cVar);
        mr0.b.b(frameLayoutQ4, fA2 != null ? fA2.floatValue() : 0.5625f, width, height);
        ViewGroup viewGroupS4 = c5Var.s4();
        Float fA3 = mr0.b.a(cVar);
        mr0.b.b(viewGroupS4, fA3 != null ? fA3.floatValue() : 0.5625f, width, height);
    }
}
