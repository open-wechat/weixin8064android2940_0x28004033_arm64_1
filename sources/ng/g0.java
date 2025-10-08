package ng;

/* loaded from: classes8.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f311014d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f311015e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f311016f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(Object obj, int i16, int i17) {
        super(1);
        this.f311014d = obj;
        this.f311015e = i16;
        this.f311016f = i17;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        t it = (t) obj;
        kotlin.jvm.internal.o.g(it, "it");
        it.c(this.f311014d, this.f311015e, this.f311016f);
        return oh5.f0.f319900a;
    }
}
