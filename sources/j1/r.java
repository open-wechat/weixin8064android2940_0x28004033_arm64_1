package j1;

/* loaded from: classes12.dex */
public final class r extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.p f275777d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f275778e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(di5.p pVar, Object obj) {
        super(3);
        this.f275777d = pVar;
        this.f275778e = obj;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        e applier = (e) obj;
        kotlin.jvm.internal.o.g(applier, "applier");
        kotlin.jvm.internal.o.g((n4) obj2, "<anonymous parameter 1>");
        kotlin.jvm.internal.o.g((c4) obj3, "<anonymous parameter 2>");
        this.f275777d.invoke(applier.a(), this.f275778e);
        return oh5.f0.f319900a;
    }
}
