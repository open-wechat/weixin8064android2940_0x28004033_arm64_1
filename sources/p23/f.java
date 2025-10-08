package p23;

/* loaded from: classes8.dex */
public final class f extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f323808d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f323809e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(r0 r0Var, int i16) {
        super(1);
        this.f323808d = r0Var;
        this.f323809e = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        l23.a0 result = (l23.a0) obj;
        kotlin.jvm.internal.o.g(result, "result");
        String strA = result.a();
        r0 r0Var = this.f323808d;
        r0Var.getClass();
        r0Var.w(new v(r0Var, strA, this.f323809e));
        return oh5.f0.f319900a;
    }
}
