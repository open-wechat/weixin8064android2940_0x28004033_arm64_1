package j1;

/* loaded from: classes12.dex */
public final class x0 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f275843d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f275844e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(Object obj, int i16) {
        super(3);
        this.f275843d = obj;
        this.f275844e = i16;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        k3 k3Var;
        j1 j1Var;
        n4 slots = (n4) obj2;
        c4 rememberManager = (c4) obj3;
        kotlin.jvm.internal.o.g((e) obj, "<anonymous parameter 0>");
        kotlin.jvm.internal.o.g(slots, "slots");
        kotlin.jvm.internal.o.g(rememberManager, "rememberManager");
        Object obj4 = this.f275843d;
        if (obj4 instanceof d4) {
            ((i1) rememberManager).d((d4) obj4);
        }
        Object objC = slots.C(this.f275844e, obj4);
        if (objC instanceof d4) {
            ((i1) rememberManager).c((d4) objC);
        } else if ((objC instanceof k3) && (j1Var = (k3Var = (k3) objC).f275694a) != null) {
            k3Var.f275694a = null;
            j1Var.f275669t = true;
        }
        return oh5.f0.f319900a;
    }
}
