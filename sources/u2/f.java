package u2;

import q2.c1;

/* loaded from: classes12.dex */
public final class f implements Comparable {

    /* renamed from: h, reason: collision with root package name */
    public static c f369009h = c.Stripe;

    /* renamed from: d, reason: collision with root package name */
    public final q2.w f369010d;

    /* renamed from: e, reason: collision with root package name */
    public final q2.w f369011e;

    /* renamed from: f, reason: collision with root package name */
    public final z1.g f369012f;

    /* renamed from: g, reason: collision with root package name */
    public final i3.s f369013g;

    public f(q2.w subtreeRoot, q2.w node) {
        kotlin.jvm.internal.o.g(subtreeRoot, "subtreeRoot");
        kotlin.jvm.internal.o.g(node, "node");
        this.f369010d = subtreeRoot;
        this.f369011e = node;
        this.f369013g = subtreeRoot.f332499x;
        c1 c1Var = subtreeRoot.I;
        c1 c1VarC = p0.c(node);
        z1.g gVarA = null;
        if (c1Var.m0() && c1VarC.m0()) {
            gVarA = o2.y.a(c1Var, c1VarC, false, 2, null);
        }
        this.f369012f = gVarA;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(f other) {
        kotlin.jvm.internal.o.g(other, "other");
        z1.g gVar = this.f369012f;
        if (gVar == null) {
            return 1;
        }
        z1.g gVar2 = other.f369012f;
        if (gVar2 == null) {
            return -1;
        }
        if (f369009h == c.Stripe) {
            if (gVar.f441016d - gVar2.f441014b <= 0.0f) {
                return -1;
            }
            if (gVar.f441014b - gVar2.f441016d >= 0.0f) {
                return 1;
            }
        }
        if (this.f369013g == i3.s.Ltr) {
            float f16 = gVar.f441013a - gVar2.f441013a;
            if (!(f16 == 0.0f)) {
                return f16 < 0.0f ? -1 : 1;
            }
        } else {
            float f17 = gVar.f441015c - gVar2.f441015c;
            if (!(f17 == 0.0f)) {
                return f17 < 0.0f ? 1 : -1;
            }
        }
        float f18 = gVar.f441014b;
        float f19 = gVar2.f441014b;
        float f26 = f18 - f19;
        if (!(f26 == 0.0f)) {
            return f26 < 0.0f ? -1 : 1;
        }
        float f27 = (gVar.f441016d - f18) - (gVar2.f441016d - f19);
        if (!(f27 == 0.0f)) {
            return f27 < 0.0f ? 1 : -1;
        }
        float f28 = (gVar.f441015c - gVar.f441013a) - (gVar2.f441015c - gVar2.f441013a);
        if (!(f28 == 0.0f)) {
            return f28 < 0.0f ? 1 : -1;
        }
        q2.w wVar = this.f369011e;
        z1.g gVarB = o2.a0.b(p0.c(wVar));
        q2.w wVar2 = other.f369011e;
        z1.g gVarB2 = o2.a0.b(p0.c(wVar2));
        q2.w wVarA = p0.a(wVar, new d(gVarB));
        q2.w wVarA2 = p0.a(wVar2, new e(gVarB2));
        return (wVarA == null || wVarA2 == null) ? wVarA != null ? 1 : -1 : new f(this.f369010d, wVarA).compareTo(new f(other.f369010d, wVarA2));
    }
}
