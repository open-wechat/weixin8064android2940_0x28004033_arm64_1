package x30;

/* loaded from: classes7.dex */
public final class l implements l30.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k30.g f419724a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r f419725b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f419726c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f419727d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f419728e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f419729f;

    public l(k30.g gVar, r rVar, long j16, long j17, float f16, float f17) {
        this.f419724a = gVar;
        this.f419725b = rVar;
        this.f419726c = j16;
        this.f419727d = j17;
        this.f419728e = f16;
        this.f419729f = f17;
    }

    public void a(l30.e event) {
        kotlin.jvm.internal.o.g(event, "event");
        k30.c cVar = new k30.c(this.f419724a, k30.d.f285938e);
        cVar.f285930c = this.f419726c;
        cVar.f285931d = this.f419727d;
        float f16 = this.f419729f;
        float f17 = this.f419728e;
        cVar.f285932e = f17 + ((f16 - f17) * event.f295477c);
        this.f419725b.K3(cVar);
    }
}
