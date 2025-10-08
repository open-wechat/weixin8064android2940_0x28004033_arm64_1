package eg4;

import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.z;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.model.d1;
import wq4.bk6;
import wq4.ck6;
import wq4.no3;
import wq4.oo3;

/* loaded from: classes10.dex */
public class q extends d1 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f221219d;

    /* renamed from: e */
    public u0 f221220e;

    /* renamed from: f */
    public final String f221221f;

    public q(int i16, int i17, String str, oo3 oo3Var, no3 no3Var) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new bk6();
        lVar.f66575b = new ck6();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/boss/verifyandroidiappackage";
        lVar.f66577d = z.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        lVar.f66588o = 1;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f221219d = oVarA;
        bk6 bk6Var = (bk6) oVarA.f66620a.f66594a;
        bk6Var.f395655d = i16;
        bk6Var.f395656e = i17;
        this.f221221f = str;
        bk6Var.f395658g = oo3Var;
        bk6Var.f395657f = no3Var;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f221220e = u0Var;
        return dispatch(sVar, this.f221219d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return z.CTRL_INDEX;
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr, long j16) {
        m2.e("MicroMsg.NetSceneVerifyAndroidIapPackage", "ErrType:" + i17 + ",errCode:" + i18 + ",errMsg:" + str, null);
        if (i17 != 0 || i18 != 0) {
            this.f221220e.onSceneEnd(i17, i18, str, this);
            return;
        }
        ck6 ck6Var = (ck6) this.f221219d.f66621b.f66604a;
        m2.e("MicroMsg.NetSceneVerifyAndroidIapPackage", "business: errCode:" + ck6Var.f396509d + ",errMsg:" + ck6Var.f396510e, null);
        this.f221220e.onSceneEnd(i17, ck6Var.f396509d, str, this);
    }
}
