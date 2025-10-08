package bi1;

import vj.ka;

/* loaded from: classes9.dex */
public final class p extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f16276d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ka f16277e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(a0 a0Var, ka kaVar) {
        super(0);
        this.f16276d = a0Var;
        this.f16277e = kaVar;
    }

    @Override // di5.a
    public Object invoke() {
        a0 a0Var = this.f16276d;
        ka kaVar = a0Var.F;
        ka kaVar2 = this.f16277e;
        if (kaVar != kaVar2) {
            a0Var.F = kaVar2;
            a0Var.t2(kaVar2, null);
        }
        return oh5.f0.f319900a;
    }
}
