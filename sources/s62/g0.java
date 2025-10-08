package s62;

import kotlinx.coroutines.p1;
import qb2.nc;
import wq4.xa1;

/* loaded from: classes.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xa1 f352197d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(xa1 xa1Var) {
        super(0);
        this.f352197d = xa1Var;
    }

    @Override // di5.a
    public Object invoke() {
        n82.b viewScope;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = nc.f334687d;
        if (k0Var != null && (viewScope = k0Var.getViewScope()) != null) {
            kotlinx.coroutines.o0 o0Var = p1.f293214a;
            kotlinx.coroutines.l.d(viewScope, kotlinx.coroutines.internal.b0.f293133a, null, new f0(this.f352197d, null), 2, null);
        }
        return oh5.f0.f319900a;
    }
}
