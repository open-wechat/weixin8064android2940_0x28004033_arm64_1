package s65;

import android.view.View;

/* loaded from: classes14.dex */
public final class z0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n0 f352728d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f352729e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(n0 n0Var, View view) {
        super(0);
        this.f352728d = n0Var;
        this.f352729e = view;
    }

    @Override // di5.a
    public Object invoke() {
        oh5.f0 f0Var = oh5.f0.f319900a;
        oh5.f0 f0Var2 = null;
        View view = this.f352729e;
        n0 n0Var = this.f352728d;
        if (n0Var != null) {
            b1 b1VarC = a1.c(view);
            if (b1VarC != null) {
                b1VarC.f352354e = n0Var;
                f0Var2 = f0Var;
            }
            if (f0Var2 == null) {
                b1 b1Var = new b1(view);
                b1Var.f352351b = true;
                b1Var.f352354e = n0Var;
                a1.a(view.hashCode(), b1Var);
            }
        } else {
            b1 b1VarC2 = a1.c(view);
            if (b1VarC2 != null) {
                b1VarC2.f352354e = null;
                if (b1VarC2.f352355f == null) {
                    b1VarC2.f352350a.removeOnAttachStateChangeListener(b1VarC2.f352353d);
                    a1.d(view.hashCode());
                }
            }
        }
        return f0Var;
    }
}
