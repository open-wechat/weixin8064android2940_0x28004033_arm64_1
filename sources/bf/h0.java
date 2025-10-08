package bf;

/* loaded from: classes8.dex */
public final class h0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o0 f14910d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f14911e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(o0 o0Var, boolean z16) {
        super(2);
        this.f14910d = o0Var;
        this.f14911e = z16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        t21.h hVar = (t21.h) obj;
        ((Number) obj2).intValue();
        o0 o0Var = this.f14910d;
        if (hVar == null) {
            o0Var.f14942b.j(false);
            c2 c2Var = o0Var.f14946f;
            if (c2Var == null) {
                kotlin.jvm.internal.o.o("selectDeviceBottomSheet");
                throw null;
            }
            c2Var.f14893w = null;
            c2Var.f();
        } else {
            o0Var.f14951k = a.f14842f;
            o0Var.f14942b.j(true);
            if (this.f14911e) {
                c2 c2Var2 = o0Var.f14946f;
                if (c2Var2 == null) {
                    kotlin.jvm.internal.o.o("selectDeviceBottomSheet");
                    throw null;
                }
                c2Var2.f();
            }
        }
        return oh5.f0.f319900a;
    }
}
