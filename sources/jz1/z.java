package jz1;

import com.tencent.mm.modelbase.o1;
import com.tencent.mm.modelbase.p1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.gk6;
import wq4.hk6;
import wq4.ji4;

/* loaded from: classes4.dex */
public class z extends v implements c {

    /* renamed from: g, reason: collision with root package name */
    public final v0 f284890g;

    /* renamed from: h, reason: collision with root package name */
    public String f284891h = "";

    public z(long j16, String str, String str2) {
        e eVar = new e();
        this.f284890g = eVar;
        gk6 gk6Var = ((m) eVar.getReqObj()).f284844a;
        gk6Var.f400007d = v.f284879f;
        gk6Var.f400008e = j16;
        gk6Var.f400011h = str2;
        gk6Var.f400010g = str;
    }

    @Override // jz1.v
    public int K(com.tencent.mm.network.s sVar, u0 u0Var) {
        v0 v0Var = this.f284890g;
        return dispatch(sVar, v0Var, this);
    }

    @Override // jz1.v
    public ji4 L(v0 v0Var) {
        return ((n) v0Var.getRespObj()).f284845a.f400859e;
    }

    @Override // jz1.v
    public void M(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        hk6 hk6Var;
        n nVar = (n) v0Var.getRespObj();
        if (i17 == 0 && i18 == 0) {
            hk6 hk6Var2 = nVar.f284845a;
            boolean z16 = hk6Var2.f400860f == 0;
            this.f284891h = hk6Var2.f400858d;
            m2.j("MicroMsg.NetSceneFaceVerifyFaceRsa", "hy: is verify ok: %b, youtuRet: %d, has random pwd: %b", Boolean.valueOf(z16), Integer.valueOf(nVar.f284845a.f400860f), Boolean.valueOf(true ^ x8.K0(this.f284891h)));
            i18 = nVar.f284845a.f400860f;
        } else if (nVar != null && (hk6Var = nVar.f284845a) != null && hk6Var.f400860f != 0) {
            m2.j("MicroMsg.NetSceneFaceVerifyFaceRsa", "hy: has detail ret. use", null);
            i18 = nVar.f284845a.f400860f;
        }
        this.f284880e.onSceneEnd(i17, i18, str, this);
    }

    @Override // jz1.v
    public void N(String str) {
        ((m) this.f284890g.getReqObj()).f284844a.f400007d = str;
    }

    @Override // jz1.c
    public boolean f() {
        return true;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 930;
    }

    @Override // jz1.c
    public String p() {
        return this.f284891h;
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
