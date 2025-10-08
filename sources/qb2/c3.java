package qb2;

/* loaded from: classes.dex */
public final class c3 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e4 f334220a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ di5.p f334221b;

    public c3(e4 e4Var, di5.p pVar) {
        this.f334220a = e4Var;
        this.f334221b = pVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        com.tencent.mm.sdk.platformtools.m2.j(this.f334220a.f334293d, "errType:" + fVar.f66520a + " errCode:" + fVar.f66521b, null);
        di5.p pVar = this.f334221b;
        if (pVar == null) {
            return null;
        }
        pVar.invoke(Boolean.valueOf(fVar.f66521b == 0), fVar.f66522c);
        return oh5.f0.f319900a;
    }
}
