package ah1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public final class l1 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t1 f3417a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f3418b;

    public l1(t1 t1Var, long j16) {
        this.f3417a = t1Var;
        this.f3418b = j16;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        m2.j("MicroMsg.RoamBackup.RoamProviderImpl", "getRoamBackupPackagesAsync Msg=" + fVar.f66522c + " Type=" + fVar.f66520a + " Code=" + fVar.f66521b, null);
        com.tencent.wechat.aff.affroam.i0 i0Var = this.f3417a.f3487a;
        if (i0Var == null) {
            return null;
        }
        i0Var.Y(this.f3418b, ((ug1.p) fVar.f66523d).toByteArray());
        return oh5.f0.f319900a;
    }
}
