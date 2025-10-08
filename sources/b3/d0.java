package b3;

/* loaded from: classes10.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e0 f11459d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c0 f11460e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(e0 e0Var, c0 c0Var) {
        super(1);
        this.f11459d = e0Var;
        this.f11460e = c0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        g0 finalResult = (g0) obj;
        kotlin.jvm.internal.o.g(finalResult, "finalResult");
        e0 e0Var = this.f11459d;
        e3.h hVar = e0Var.f11461a;
        c0 c0Var = this.f11460e;
        synchronized (hVar) {
            if (finalResult.a()) {
                e0Var.f11462b.b(c0Var, finalResult);
            } else {
                e0Var.f11462b.c(c0Var);
            }
        }
        return oh5.f0.f319900a;
    }
}
