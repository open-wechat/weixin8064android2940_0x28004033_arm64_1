package j1;

/* loaded from: classes12.dex */
public final class v extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f275816d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f275817e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f275818f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(Object obj, int i16, int i17) {
        super(3);
        this.f275816d = obj;
        this.f275817e = i16;
        this.f275818f = i17;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        n4 slots = (n4) obj2;
        kotlin.jvm.internal.o.g((e) obj, "<anonymous parameter 0>");
        kotlin.jvm.internal.o.g(slots, "slots");
        kotlin.jvm.internal.o.g((c4) obj3, "<anonymous parameter 2>");
        int i16 = this.f275817e;
        int i17 = this.f275818f;
        if (!kotlin.jvm.internal.o.b(this.f275816d, slots.F(i16, i17))) {
            e1.c("Slot table is out of sync".toString());
            throw null;
        }
        int i18 = o.f275753a;
        slots.C(i17, n.f275719a);
        return oh5.f0.f319900a;
    }
}
