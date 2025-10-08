package sf2;

/* loaded from: classes.dex */
public final class w1 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.l f355645a;

    public w1(di5.l lVar) {
        this.f355645a = lVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        oh5.f0 f0Var = oh5.f0.f319900a;
        di5.l lVar = this.f355645a;
        if (i16 == 0 && fVar.f66521b == 0) {
            if (lVar != null) {
                lVar.invoke(Boolean.TRUE);
                return f0Var;
            }
        } else if (lVar != null) {
            lVar.invoke(Boolean.FALSE);
            return f0Var;
        }
        return null;
    }
}
