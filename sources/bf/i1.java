package bf;

/* loaded from: classes8.dex */
public final class i1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o1 f14918d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(o1 o1Var) {
        super(1);
        this.f14918d = o1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        h2 resp = (h2) obj;
        kotlin.jvm.internal.o.g(resp, "resp");
        boolean z16 = resp.f14913a;
        o1 o1Var = this.f14918d;
        if (!z16 && b.f14857g == o1Var.r()) {
            o1Var.s(b.f14856f);
        }
        o1Var.q().c(-1, null);
        return oh5.f0.f319900a;
    }
}
