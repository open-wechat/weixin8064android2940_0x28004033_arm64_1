package ah1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public final class j1 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t1 f3401a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f3402b;

    public j1(t1 t1Var, long j16) {
        this.f3401a = t1Var;
        this.f3402b = j16;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        m2.j("MicroMsg.RoamBackup.RoamProviderImpl", "code = " + fVar.f66521b + ", type = " + fVar.f66520a + ", msg = " + fVar.f66522c, null);
        com.tencent.wechat.aff.affroam.i0 i0Var = this.f3401a.f3487a;
        if (i0Var == null) {
            return null;
        }
        i0Var.d0(this.f3402b, ((ug1.l) fVar.f66523d).toByteArray());
        return oh5.f0.f319900a;
    }
}
