package w0;

/* loaded from: classes12.dex */
public final class i extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a2.p0 f387924d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a2.r f387925e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(a2.p0 p0Var, a2.r rVar) {
        super(1);
        this.f387924d = p0Var;
        this.f387925e = rVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        c2.f onDrawWithContent = (c2.f) obj;
        kotlin.jvm.internal.o.g(onDrawWithContent, "$this$onDrawWithContent");
        ((q2.o0) onDrawWithContent).b();
        c2.h.e(onDrawWithContent, this.f387924d, this.f387925e, 0.0f, null, null, 0, 60, null);
        return oh5.f0.f319900a;
    }
}
