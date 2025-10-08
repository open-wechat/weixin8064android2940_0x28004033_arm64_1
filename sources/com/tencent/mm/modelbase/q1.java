package com.tencent.mm.modelbase;

import nt0.p8;
import wq4.gi4;
import wq4.ji4;
import wq4.pm;
import wq4.sn3;

/* loaded from: classes11.dex */
public abstract class q1 extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public int f66652d = 3;

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        if (i17 != 4 || i18 != -301) {
            jz1.v vVar = (jz1.v) this;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneFaceRsaBase", "hy: errType: %d, errCode: %d, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
            if (i17 == 4 && i18 == -102) {
                rg0.j1.e().j(new jz1.u(vVar, v0Var.getReqObj().getRsaInfo().f366586c));
                return;
            } else {
                vVar.M(i16, i17, i18, str, v0Var, bArr);
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneIDCRedirectBase", "NetScene pre process MM_ERR_IDC_REDIRECT redirectCount: %d", Integer.valueOf(this.f66652d));
        if (v0Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneIDCRedirectBase", "update idc info", null);
            jz1.v vVar2 = (jz1.v) this;
            ji4 ji4VarL = vVar2.L(v0Var);
            pm pmVar = ji4VarL != null ? ji4VarL.f402404f : null;
            ji4 ji4VarL2 = vVar2.L(v0Var);
            gi4 gi4Var = ji4VarL2 != null ? ji4VarL2.f402403e : null;
            ji4 ji4VarL3 = vVar2.L(v0Var);
            sn3 sn3Var = ji4VarL3 != null ? ji4VarL3.f402402d : null;
            ji4 ji4VarL4 = vVar2.L(v0Var);
            p8.c(pmVar, gi4Var, sn3Var, true, ji4VarL4 != null ? ji4VarL4.f402405g : 0);
        }
        int i19 = this.f66652d - 1;
        this.f66652d = i19;
        if (i19 > 0) {
            doScene(dispatcher(), ((jz1.v) this).f284880e);
            return;
        }
        jz1.v vVar3 = (jz1.v) this;
        u0 u0Var = vVar3.f284880e;
        if (u0Var != null) {
            u0Var.onSceneEnd(3, -1, "", vVar3);
        }
    }
}
