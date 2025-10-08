package p64;

import androidx.transition.Transition;

/* loaded from: classes10.dex */
public final class w1 extends n5.d1 {

    /* renamed from: d */
    public final /* synthetic */ x1 f325476d;

    public w1(x1 x1Var) {
        this.f325476d = x1Var;
    }

    @Override // n5.d1, n5.b1
    public void b(Transition transition) {
        kotlin.jvm.internal.o.g(transition, "transition");
        this.f325476d.f325501v = true;
    }

    @Override // n5.b1
    public void d(Transition transition) {
        kotlin.jvm.internal.o.g(transition, "transition");
        this.f325476d.f325501v = false;
    }
}
