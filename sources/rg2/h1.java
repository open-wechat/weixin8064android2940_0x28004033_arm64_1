package rg2;

/* loaded from: classes9.dex */
public final class h1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z1 f345707d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(z1 z1Var) {
        super(1);
        this.f345707d = z1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.modelbase.f it = (com.tencent.mm.modelbase.f) obj;
        kotlin.jvm.internal.o.g(it, "it");
        z1 z1Var = this.f345707d;
        z1Var.f345879i = false;
        qh2.o.f337059a.e(2, System.currentTimeMillis() - z1Var.H, z1Var.K);
        return oh5.f0.f319900a;
    }
}
