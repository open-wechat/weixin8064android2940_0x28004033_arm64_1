package xc4;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o1;
import com.tencent.mm.modelbase.p1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import nt0.t8;
import nt0.u8;
import rg0.j1;
import wq4.lh3;
import wq4.mf5;

/* loaded from: classes4.dex */
public class l extends n1 implements l0 {

    /* renamed from: d */
    public u0 f422424d;

    /* renamed from: e */
    public final v0 f422425e;

    /* renamed from: f */
    public String f422426f = "";

    /* renamed from: g */
    public int f422427g = 0;

    public l(int i16, String str) {
        b bVar = new b();
        this.f422425e = bVar;
        t8 t8Var = (t8) bVar.getReqObj();
        m2.j("MicroMsg.NetSceneRsaGetVoicePrintResource", "sceneType %d %s", Integer.valueOf(i16), str);
        lh3 lh3Var = t8Var.f314474a;
        lh3Var.f404061d = i16;
        lh3Var.f404062e = str;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f422424d = u0Var;
        return dispatch(sVar, this.f422425e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 616;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        u8 u8Var = (u8) v0Var.getRespObj();
        if (i17 == 4 && i18 == -102) {
            j1.e().j(new k(this, v0Var.getReqObj().getRsaInfo().f366586c));
        } else {
            if (i17 != 0 && i18 != 0) {
                this.f422424d.onSceneEnd(i17, i18, str, this);
                return;
            }
            mf5 mf5Var = u8Var.f314493a.f404910d;
            if (mf5Var != null) {
                this.f422426f = new String(mf5Var.f404881e.f405660f.f181696a);
                this.f422427g = u8Var.f314493a.f404910d.f404880d;
            } else {
                m2.e("MicroMsg.NetSceneRsaGetVoicePrintResource", "resp ResourceData null ", null);
            }
            this.f422424d.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int securityLimitCount() {
        return 3;
    }

    @Override // com.tencent.mm.modelbase.n1
    public p1 securityVerificationChecked(v0 v0Var) {
        return p1.EOk;
    }

    @Override // com.tencent.mm.modelbase.n1
    public void setSecurityCheckError(o1 o1Var) {
    }
}
