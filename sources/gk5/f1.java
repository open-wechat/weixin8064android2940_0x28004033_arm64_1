package gk5;

import ti5.d2;

/* loaded from: classes14.dex */
public final class f1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ j1 f247962d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(j1 j1Var) {
        super(1);
        this.f247962d = j1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        t tVar = this.f247962d.f247974a;
        sj5.b bVarA = t0.a(tVar.f248041b, iIntValue);
        if (!bVarA.f356866c) {
            ti5.v0 v0Var = tVar.f248040a.f248009b;
            kotlin.jvm.internal.o.g(v0Var, "<this>");
            ti5.j jVarB = ti5.l0.b(v0Var, bVarA);
            if (jVarB instanceof d2) {
                return (d2) jVarB;
            }
        }
        return null;
    }
}
