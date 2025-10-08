package j1;

/* loaded from: classes12.dex */
public final class l0 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f275701d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f275702e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(int i16, int i17) {
        super(3);
        this.f275701d = i16;
        this.f275702e = i17;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        e applier = (e) obj;
        kotlin.jvm.internal.o.g(applier, "applier");
        kotlin.jvm.internal.o.g((n4) obj2, "<anonymous parameter 1>");
        kotlin.jvm.internal.o.g((c4) obj3, "<anonymous parameter 2>");
        applier.b(this.f275701d, this.f275702e);
        return oh5.f0.f319900a;
    }
}
