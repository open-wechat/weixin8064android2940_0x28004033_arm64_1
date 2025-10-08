package dh;

/* loaded from: classes11.dex */
public final class h0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f211368d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(a0 a0Var) {
        super(1);
        this.f211368d = a0Var;
    }

    public final void a(z node) {
        kotlin.jvm.internal.o.g(node, "node");
        d0 d0Var = node.f211477c;
        boolean z16 = d0Var instanceof b0;
        a0 a0Var = this.f211368d;
        if (z16) {
            a0Var.a("at " + d0Var);
        } else {
            a0Var.a("#00 " + d0Var);
        }
        z zVar = node.f211478d;
        if (zVar != null) {
            a(zVar);
        }
    }

    @Override // di5.l
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((z) obj);
        return oh5.f0.f319900a;
    }
}
