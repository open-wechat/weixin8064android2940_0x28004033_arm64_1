package ah1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class e1 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t1 f3348d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f3349e;

    public e1(t1 t1Var, long j16) {
        this.f3348d = t1Var;
        this.f3349e = j16;
    }

    @Override // com.tencent.mm.modelbase.u0
    public final void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        m2.j("MicroMsg.RoamBackup.RoamProviderImpl", "errType:" + i16 + ", errCode:" + i17 + ", errMsg:" + str, null);
        n1Var.setHasCallbackToQueue(true);
        if (i16 != 0 || i17 != 0) {
            m2.j("MicroMsg.RoamBackup.RoamProviderImpl", "build channel Fail, errType:" + i16 + ", errCode:" + i17 + ", errMsg:" + str, null);
            return;
        }
        pm3.c cVar = (pm3.c) n1Var;
        if (cVar.L() == null) {
            m2.s("MicroMsg.RoamBackup.RoamProviderImpl", "ticketScene.getResp() == null", null);
        }
        String strA = pm3.c.f328895f.a(cVar.L());
        m2.j("MicroMsg.RoamBackup.RoamProviderImpl", "notifyTunnelCryptoInfoResultAsync, ".concat(strA), null);
        com.tencent.wechat.aff.affroam.i0 i0Var = this.f3348d.f3487a;
        if (i0Var != null) {
            i0Var.A(this.f3349e, strA);
        }
    }
}
