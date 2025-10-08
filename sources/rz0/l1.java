package rz0;

import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.wxmm.v2helper;
import wq4.af3;

/* loaded from: classes11.dex */
public class l1 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public final com.tencent.mm.network.v0 f350958d;

    /* renamed from: e */
    public com.tencent.mm.modelbase.u0 f350959e = null;

    public l1(String str, String str2, int i16, String str3, String str4, String str5, String str6) {
        k1 k1Var = new k1();
        this.f350958d = k1Var;
        x0 x0Var = (x0) k1Var.getReqObj();
        af3 af3Var = x0Var.f351051a;
        af3Var.f394734e = str;
        af3Var.f394735f = str2;
        af3Var.f394736g = str3;
        af3Var.f394737h = str4;
        af3Var.f394738i = str5;
        af3Var.f394739m = str6;
        af3Var.f394740n = i16;
        af3Var.f394741o = k2.d();
        rg0.j1.b();
        x0Var.f351051a.f394742p = rg0.m.e();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f350959e = u0Var;
        return dispatch(sVar, this.f350958d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return v2helper.EMethodSetIosMicAbCheckOff;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        if (i17 != 4 || i18 != -102) {
            this.f350959e.onSceneEnd(i17, i18, str, this);
        } else {
            rg0.j1.e().j(new j1(this, v0Var.getReqObj().getRsaInfo().f366586c));
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int securityLimitCount() {
        return 3;
    }

    @Override // com.tencent.mm.modelbase.n1
    public com.tencent.mm.modelbase.p1 securityVerificationChecked(com.tencent.mm.network.v0 v0Var) {
        return com.tencent.mm.modelbase.p1.EOk;
    }

    @Override // com.tencent.mm.modelbase.n1
    public void setSecurityCheckError(com.tencent.mm.modelbase.o1 o1Var) {
    }
}
