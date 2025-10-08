package j1;

/* loaded from: classes12.dex */
public final class p0 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j4 f275760d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d f275761e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(j4 j4Var, d dVar) {
        super(3);
        this.f275760d = j4Var;
        this.f275761e = dVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        n4 slots = (n4) obj2;
        kotlin.jvm.internal.o.g((e) obj, "<anonymous parameter 0>");
        kotlin.jvm.internal.o.g(slots, "slots");
        kotlin.jvm.internal.o.g((c4) obj3, "<anonymous parameter 2>");
        int i16 = slots.f275744m;
        slots.f275744m = i16 + 1;
        if (i16 == 0) {
            slots.f275747p.b(((slots.f275733b.length / 5) - slots.f275737f) - slots.f275738g);
        }
        d dVar = this.f275761e;
        dVar.getClass();
        j4 slots2 = this.f275760d;
        kotlin.jvm.internal.o.g(slots2, "slots");
        slots.s(slots2, slots2.d(dVar));
        slots.i();
        return oh5.f0.f319900a;
    }
}
