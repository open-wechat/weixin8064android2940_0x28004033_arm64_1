package qb2;

/* loaded from: classes.dex */
public final class l2 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e4 f334583a;

    public l2(e4 e4Var) {
        this.f334583a = e4Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        e4 e4Var = this.f334583a;
        if (i16 == 0 && fVar.f66521b == 0) {
            com.tencent.mm.sdk.platformtools.m2.j(e4Var.f334293d, "post fastComment succ, errType = " + fVar.f66520a + ", errCode = " + fVar.f66521b + ", errMsg = " + fVar.f66522c, null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j(e4Var.f334293d, "post fastComment fail, errType = " + fVar.f66520a + ", errCode = " + fVar.f66521b + ", errMsg = " + fVar.f66522c, null);
        }
        return oh5.f0.f319900a;
    }
}
