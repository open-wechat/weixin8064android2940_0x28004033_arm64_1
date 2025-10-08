package q2;

/* loaded from: classes12.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f332399d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(w wVar) {
        super(2);
        this.f332399d = wVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        Object obj3;
        v1.s mod = (v1.s) obj2;
        kotlin.jvm.internal.o.g((oh5.f0) obj, "<anonymous parameter 0>");
        kotlin.jvm.internal.o.g(mod, "mod");
        k1.i iVar = this.f332399d.f332491p;
        int i16 = iVar.f285542f;
        if (i16 > 0) {
            int i17 = i16 - 1;
            Object[] objArr = iVar.f285540d;
            do {
                obj3 = objArr[i17];
                e1 e1Var = (e1) obj3;
                if (e1Var.G == mod && !e1Var.H) {
                    break;
                }
                i17--;
            } while (i17 >= 0);
            obj3 = null;
        } else {
            obj3 = null;
        }
        e1 e1Var2 = (e1) obj3;
        if (e1Var2 != null) {
            e1Var2.H = true;
        }
        return oh5.f0.f319900a;
    }
}
