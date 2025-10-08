package q2;

import j1.r4;
import j1.u2;

/* loaded from: classes12.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public final w f332472a;

    /* renamed from: b, reason: collision with root package name */
    public u2 f332473b;

    /* renamed from: c, reason: collision with root package name */
    public o2.s0 f332474c;

    public v(w layoutNode) {
        kotlin.jvm.internal.o.g(layoutNode, "layoutNode");
        this.f332472a = layoutNode;
    }

    public final o2.s0 a() {
        u2 u2VarC = this.f332473b;
        if (u2VarC == null) {
            o2.s0 s0Var = this.f332474c;
            if (s0Var == null) {
                throw new IllegalStateException("Intrinsic size is queried but there is no measure policy in place.".toString());
            }
            u2VarC = r4.c(s0Var, null, 2, null);
        }
        this.f332473b = u2VarC;
        return (o2.s0) u2VarC.getValue();
    }
}
