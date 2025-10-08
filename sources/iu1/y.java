package iu1;

import j1.p4;
import j1.u2;

/* loaded from: classes12.dex */
public final class y extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0 f272529d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(l0 l0Var) {
        super(0);
        this.f272529d = l0Var;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("next, isEnded: ");
        l0 l0Var = this.f272529d;
        u2 u2Var = l0Var.f272495f;
        sb6.append(u2Var);
        sb6.append(", isLoading: ");
        u2 u2Var2 = l0Var.f272496g;
        sb6.append(u2Var2);
        vc5.g.c("MicroMsg.FindersFeedViewModel", sb6.toString());
        if (!((Boolean) ((p4) u2Var).getValue()).booleanValue()) {
            p4 p4Var = (p4) u2Var2;
            if (!((Boolean) p4Var.getValue()).booleanValue()) {
                p4Var.setValue(Boolean.TRUE);
                kotlinx.coroutines.l.d(l0Var.f272493d, null, null, new j0(l0Var, null), 3, null);
            }
        }
        return oh5.f0.f319900a;
    }
}
