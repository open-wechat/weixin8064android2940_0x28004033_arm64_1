package ah1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public final class k1 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t1 f3409a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f3410b;

    public k1(t1 t1Var, long j16) {
        this.f3409a = t1Var;
        this.f3410b = j16;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        m2.j("MicroMsg.RoamBackup.RoamProviderImpl", "[+] getIlinkDeviceBindingSessionAsync errCode = " + fVar.f66521b + ", errType = " + fVar.f66520a + ", errMsg = " + fVar.f66522c + ", isSucc = " + fVar.b(), null);
        ug1.b bVar = (ug1.b) fVar.f66523d;
        com.tencent.wechat.aff.affroam.i0 i0Var = this.f3409a.f3487a;
        if (i0Var == null) {
            return null;
        }
        i0Var.r(this.f3410b, fVar.f66521b, bVar.toByteArray());
        return oh5.f0.f319900a;
    }
}
