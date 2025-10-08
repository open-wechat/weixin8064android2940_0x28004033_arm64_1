package j1;

/* loaded from: classes12.dex */
public final class b1 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public static final b1 f275561d = new b1();

    public b1() {
        super(3);
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        n4 slots = (n4) obj2;
        kotlin.jvm.internal.o.g((e) obj, "<anonymous parameter 0>");
        kotlin.jvm.internal.o.g(slots, "slots");
        kotlin.jvm.internal.o.g((c4) obj3, "<anonymous parameter 2>");
        if (!(slots.f275744m == 0)) {
            e1.c("Cannot reset when inserting".toString());
            throw null;
        }
        slots.y();
        slots.f275749r = 0;
        slots.f275738g = (slots.f275733b.length / 5) - slots.f275737f;
        slots.f275739h = 0;
        slots.f275740i = 0;
        slots.f275745n = 0;
        return oh5.f0.f319900a;
    }
}
