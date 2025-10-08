package d35;

import android.view.View;

/* loaded from: classes.dex */
public final class x1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l2 f208002d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(l2 l2Var) {
        super(1);
        this.f208002d = l2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        pb3.t0 t0Var = this.f208002d.f207915h;
        if (t0Var != null) {
            c75.n0.Q(t0Var, it, it.hashCode(), false, 4, null);
        }
        return oh5.f0.f319900a;
    }
}
