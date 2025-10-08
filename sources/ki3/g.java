package ki3;

/* loaded from: classes3.dex */
public final class g extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f290050d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(i iVar) {
        super(1);
        this.f290050d = iVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        i iVar = this.f290050d;
        if (zBooleanValue) {
            ui3.z.p(iVar.f289929d, ui3.y.E, null, 2, null);
            qe0.u0 u0Var = iVar.f290085h;
            if (u0Var != null) {
                u0Var.R3(2, null);
            }
        } else {
            ui3.z.p(iVar.f289929d, ui3.y.W, null, 2, null);
            qe0.u0 u0Var2 = iVar.f290085h;
            if (u0Var2 != null) {
                u0Var2.R3(2, null);
            }
        }
        return oh5.f0.f319900a;
    }
}
