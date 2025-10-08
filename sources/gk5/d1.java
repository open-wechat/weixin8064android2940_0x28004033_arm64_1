package gk5;

/* loaded from: classes14.dex */
public final class d1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ j1 f247950d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(j1 j1Var) {
        super(1);
        this.f247950d = j1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        t tVar = this.f247950d.f247974a;
        sj5.b bVarA = t0.a(tVar.f248041b, iIntValue);
        boolean z16 = bVarA.f356866c;
        q qVar = tVar.f248040a;
        return z16 ? qVar.b(bVarA) : ti5.l0.b(qVar.f248009b, bVarA);
    }
}
