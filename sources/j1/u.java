package j1;

/* loaded from: classes12.dex */
public final class u extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f275802d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f275803e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f275804f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(Object obj, int i16, int i17) {
        super(3);
        this.f275802d = obj;
        this.f275803e = i16;
        this.f275804f = i17;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        n4 slots = (n4) obj2;
        c4 rememberManager = (c4) obj3;
        kotlin.jvm.internal.o.g((e) obj, "<anonymous parameter 0>");
        kotlin.jvm.internal.o.g(slots, "slots");
        kotlin.jvm.internal.o.g(rememberManager, "rememberManager");
        int i16 = this.f275803e;
        int i17 = this.f275804f;
        Object objF = slots.F(i16, i17);
        Object obj4 = this.f275802d;
        if (!kotlin.jvm.internal.o.b(obj4, objF)) {
            e1.c("Slot table is out of sync".toString());
            throw null;
        }
        ((i1) rememberManager).c((d4) obj4);
        int i18 = o.f275753a;
        slots.C(i17, n.f275719a);
        return oh5.f0.f319900a;
    }
}
