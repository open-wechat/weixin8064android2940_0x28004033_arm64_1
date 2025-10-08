package s65;

import android.view.ViewGroup;

/* loaded from: classes14.dex */
public final class y0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o0 f352716d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f352717e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(o0 o0Var, ViewGroup viewGroup) {
        super(0);
        this.f352716d = o0Var;
        this.f352717e = viewGroup;
    }

    @Override // di5.a
    public Object invoke() {
        oh5.f0 f0Var = oh5.f0.f319900a;
        oh5.f0 f0Var2 = null;
        ViewGroup viewGroup = this.f352717e;
        o0 o0Var = this.f352716d;
        if (o0Var != null) {
            b1 b1VarB = a1.b(viewGroup);
            if (b1VarB != null) {
                b1VarB.f352355f = o0Var;
                f0Var2 = f0Var;
            }
            if (f0Var2 == null) {
                b1 b1Var = new b1(viewGroup);
                b1Var.f352355f = o0Var;
                a1.a(viewGroup.hashCode(), b1Var);
            }
        } else {
            b1 b1VarB2 = a1.b(viewGroup);
            if (b1VarB2 != null) {
                b1VarB2.f352355f = null;
                if (b1VarB2.f352354e == null) {
                    b1VarB2.f352350a.removeOnAttachStateChangeListener(b1VarB2.f352353d);
                    a1.d(viewGroup.hashCode());
                }
            }
        }
        return f0Var;
    }
}
