package ct4;

/* loaded from: classes7.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f205951d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(f0 f0Var) {
        super(1);
        this.f205951d = f0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        z state = (z) obj;
        kotlin.jvm.internal.o.g(state, "state");
        ft4.d dVar = state.f233567d;
        if (dVar != null && (dVar instanceof w)) {
            f0 f0Var = this.f205951d;
            if (f0Var.f205966c == null) {
                Class clsB = zs4.b.b(f0Var.getClass(), 0);
                kotlin.jvm.internal.o.e(clsB, "null cannot be cast to non-null type java.lang.Class<InAction of com.tencent.mm.sdk.pipeline.ProcessorPipelineComponent>");
                f0Var.f205966c = clsB;
            }
            if (f0Var.f205967d == null) {
                Class clsB2 = zs4.b.b(f0Var.getClass(), 1);
                kotlin.jvm.internal.o.e(clsB2, "null cannot be cast to non-null type java.lang.Class<OutAction of com.tencent.mm.sdk.pipeline.ProcessorPipelineComponent>");
                f0Var.f205967d = clsB2;
            }
        }
        return oh5.f0.f319900a;
    }
}
