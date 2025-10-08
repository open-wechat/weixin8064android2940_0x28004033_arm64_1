package qb2;

/* loaded from: classes.dex */
public final class a2 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.p f334149a;

    public a2(di5.p pVar) {
        this.f334149a = pVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        oh5.f0 f0Var = oh5.f0.f319900a;
        di5.p pVar = this.f334149a;
        if (i16 == 0 && fVar.f66521b == 0) {
            if (pVar != null) {
                pVar.invoke(Boolean.TRUE, fVar.f66523d);
                return f0Var;
            }
        } else if (pVar != null) {
            pVar.invoke(Boolean.FALSE, null);
            return f0Var;
        }
        return null;
    }
}
