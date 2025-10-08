package j1;

/* loaded from: classes12.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f275568d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d f275569e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(kotlin.jvm.internal.f0 f0Var, d dVar) {
        super(3);
        this.f275568d = f0Var;
        this.f275569e = dVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        int i16;
        e applier = (e) obj;
        n4 slots = (n4) obj2;
        kotlin.jvm.internal.o.g(applier, "applier");
        kotlin.jvm.internal.o.g(slots, "slots");
        kotlin.jvm.internal.o.g((c4) obj3, "<anonymous parameter 2>");
        int iC = slots.c(this.f275569e);
        e1.f(slots.f275749r < iC);
        y0.x(slots, applier, iC);
        int i17 = slots.f275749r;
        int iW = slots.f275750s;
        while (iW >= 0 && !slots.r(iW)) {
            iW = slots.w(iW);
        }
        int iN = iW + 1;
        int iD = 0;
        while (iN < i17) {
            if (slots.o(i17, iN)) {
                if (slots.r(iN)) {
                    iD = 0;
                }
                iN++;
            } else {
                iD += slots.r(iN) ? 1 : k4.f(slots.f275733b, slots.m(iN));
                iN += slots.n(iN);
            }
        }
        while (true) {
            i16 = slots.f275749r;
            if (i16 >= iC) {
                break;
            }
            if (slots.o(iC, i16)) {
                int i18 = slots.f275749r;
                if (i18 < slots.f275738g && k4.d(slots.f275733b, slots.m(i18))) {
                    applier.h(slots.v(slots.f275749r));
                    iD = 0;
                }
                slots.H();
            } else {
                iD += slots.D();
            }
        }
        e1.f(i16 == iC);
        this.f275568d.f292775d = iD;
        return oh5.f0.f319900a;
    }
}
