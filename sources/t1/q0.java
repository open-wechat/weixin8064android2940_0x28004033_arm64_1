package t1;

/* loaded from: classes12.dex */
public final class q0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ r0 f360176d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(r0 r0Var) {
        super(1);
        this.f360176d = r0Var;
    }

    @Override // di5.l
    public Object invoke(Object state) {
        kotlin.jvm.internal.o.g(state, "state");
        r0 r0Var = this.f360176d;
        if (!r0Var.f360188f) {
            synchronized (r0Var.f360186d) {
                n0 n0Var = r0Var.f360189g;
                kotlin.jvm.internal.o.d(n0Var);
                Object obj = n0Var.f360167d;
                kotlin.jvm.internal.o.d(obj);
                n0Var.f360165b.a(state, obj);
            }
        }
        return oh5.f0.f319900a;
    }
}
