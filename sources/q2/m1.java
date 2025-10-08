package q2;

/* loaded from: classes12.dex */
public final class m1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ n1 f332424d;

    /* renamed from: e */
    public final /* synthetic */ long f332425e;

    /* renamed from: f */
    public final /* synthetic */ float f332426f;

    /* renamed from: g */
    public final /* synthetic */ di5.l f332427g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(n1 n1Var, long j16, float f16, di5.l lVar) {
        super(0);
        this.f332424d = n1Var;
        this.f332425e = j16;
        this.f332426f = f16;
        this.f332427g = lVar;
    }

    @Override // di5.a
    public Object invoke() {
        float f16 = this.f332426f;
        long j16 = this.f332425e;
        o2.k1 k1Var = o2.l1.f316007a;
        di5.l lVar = this.f332427g;
        n1 n1Var = this.f332424d;
        if (lVar == null) {
            k1Var.c(n1Var.f332439i, j16, f16);
        } else {
            k1Var.i(n1Var.f332439i, j16, f16, lVar);
        }
        return oh5.f0.f319900a;
    }
}
