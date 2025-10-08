package qb2;

/* loaded from: classes.dex */
public final class y0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.s f335147d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m0 f335148e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(di5.s sVar, m0 m0Var) {
        super(0);
        this.f335147d = sVar;
        this.f335148e = m0Var;
    }

    @Override // di5.a
    public Object invoke() {
        di5.s sVar = this.f335147d;
        if (sVar != null) {
            m0 m0Var = this.f335148e;
            sVar.v(Boolean.valueOf(m0Var.f334618a), Integer.valueOf(m0Var.f334619b), Integer.valueOf(m0Var.f334620c), m0Var.f334621d, m0Var.f334622e);
        }
        return oh5.f0.f319900a;
    }
}
