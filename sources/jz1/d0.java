package jz1;

import com.tencent.mm.modelbase.o1;
import com.tencent.mm.modelbase.p1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import wq4.f74;
import wq4.ji4;

/* loaded from: classes11.dex */
public class d0 extends v {

    /* renamed from: g */
    public final v0 f284832g;

    /* renamed from: h */
    public final String f284833h;

    public d0(String str, long j16, String str2, String str3, String str4, String str5, String str6) {
        o oVar = new o();
        this.f284832g = oVar;
        this.f284833h = str;
        f74 f74Var = ((k) oVar.getReqObj()).f284842a;
        f74Var.f398854i = str2;
        f74Var.f398851f = String.valueOf(j16);
        f74Var.f398853h = str4;
        f74Var.f398852g = str3;
        f74Var.f398849d = str5;
        f74Var.f398850e = str6;
    }

    @Override // jz1.v
    public int K(com.tencent.mm.network.s sVar, u0 u0Var) {
        return dispatch(sVar, this.f284832g, this);
    }

    @Override // jz1.v
    public ji4 L(v0 v0Var) {
        return null;
    }

    @Override // jz1.v
    public void M(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        this.f284880e.onSceneEnd(i17, i18, str, this);
    }

    @Override // jz1.v
    public void N(String str) {
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 12106;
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
