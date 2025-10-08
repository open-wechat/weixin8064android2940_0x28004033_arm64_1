package j1;

/* loaded from: classes12.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y0 f275613d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(y0 y0Var, t2 t2Var, t2 t2Var2) {
        super(3);
        this.f275613d = y0Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        n4 slots = (n4) obj2;
        kotlin.jvm.internal.o.g((e) obj, "<anonymous parameter 0>");
        kotlin.jvm.internal.o.g(slots, "slots");
        kotlin.jvm.internal.o.g((c4) obj3, "<anonymous parameter 2>");
        s2 s2VarH = this.f275613d.f275859c.h(null);
        if (s2VarH == null) {
            e1.c("Could not resolve state for movable content");
            throw null;
        }
        s2VarH.getClass();
        kotlin.jvm.internal.o.g(null, "table");
        e1.f(slots.f275744m <= 0 && slots.n(slots.f275749r + 1) == 1);
        int i16 = slots.f275749r;
        int i17 = slots.f275739h;
        int i18 = slots.f275740i;
        slots.a(1);
        slots.H();
        int i19 = slots.f275744m;
        slots.f275744m = i19 + 1;
        if (i19 == 0) {
            slots.f275747p.b(((slots.f275733b.length / 5) - slots.f275737f) - slots.f275738g);
        }
        throw null;
    }
}
