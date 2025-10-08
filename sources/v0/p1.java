package v0;

/* loaded from: classes12.dex */
public final class p1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.p f377568d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v2 f377569e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(di5.p pVar, v2 v2Var) {
        super(1);
        this.f377568d = pVar;
        this.f377569e = v2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        n animate = (n) obj;
        kotlin.jvm.internal.o.g(animate, "$this$animate");
        this.f377568d.invoke(animate.b(), ((w2) this.f377569e).f377645b.invoke(animate.f377532f));
        return oh5.f0.f319900a;
    }
}
