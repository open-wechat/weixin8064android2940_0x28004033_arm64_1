package cb5;

/* loaded from: classes14.dex */
public final class y extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ bb5.g f21999d;

    /* renamed from: e */
    public final /* synthetic */ f0 f22000e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(bb5.g gVar, f0 f0Var) {
        super(2);
        this.f21999d = gVar;
        this.f22000e = f0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int iIntValue = ((Number) obj2).intValue();
        bb5.g gVar = this.f21999d;
        boolean z16 = true;
        boolean zB = gVar.b(1);
        boolean zA = gVar.a(zBooleanValue, iIntValue);
        boolean zB2 = gVar.b(4);
        wa5.l lVar = this.f22000e.f21906d;
        if ((!zB || !zA) && (!zB2 || lVar == null)) {
            z16 = false;
        }
        return Boolean.valueOf(z16);
    }
}
