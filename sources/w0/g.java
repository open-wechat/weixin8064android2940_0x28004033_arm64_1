package w0;

/* loaded from: classes12.dex */
public final class g extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a2.r f387883d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f387884e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f387885f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c2.j f387886g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(a2.r rVar, long j16, long j17, c2.j jVar) {
        super(1);
        this.f387883d = rVar;
        this.f387884e = j16;
        this.f387885f = j17;
        this.f387886g = jVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        c2.f onDrawWithContent = (c2.f) obj;
        kotlin.jvm.internal.o.g(onDrawWithContent, "$this$onDrawWithContent");
        ((q2.o0) onDrawWithContent).b();
        c2.h.f(onDrawWithContent, this.f387883d, this.f387884e, this.f387885f, 0.0f, this.f387886g, null, 0, 104, null);
        return oh5.f0.f319900a;
    }
}
