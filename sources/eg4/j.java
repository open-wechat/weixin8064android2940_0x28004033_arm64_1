package eg4;

import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.appbrand.jsapi.pay.z;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.model.d1;
import wq4.no3;
import wq4.oo3;
import wq4.q03;
import wq4.r03;

/* loaded from: classes10.dex */
public class j extends d1 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f221213d;

    /* renamed from: e */
    public u0 f221214e;

    /* renamed from: f */
    public no3 f221215f;

    /* renamed from: g */
    public oo3 f221216g;

    public j(int i16, String str, String str2, String str3, int i17, String str4, int i18, String str5, String str6, String str7, String str8) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new q03();
        lVar.f66575b = new r03();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/boss/getandroidiappackage";
        lVar.f66577d = z.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        lVar.f66588o = 1;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f221213d = oVarA;
        q03 q03Var = (q03) oVarA.f66620a.f66594a;
        q03Var.f407864e = str;
        q03Var.f407863d = i16;
        q03Var.f407866g = Integer.parseInt(str2);
        q03Var.f407865f = str3;
        q03Var.f407868i = i17;
        q03Var.f407869m = i18;
        q03Var.f407867h = str4;
        q03Var.f407870n = str5;
        q03Var.f407871o = str6;
        q03Var.f407872p = str7;
        q03Var.f407874r = str8;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f221214e = u0Var;
        return dispatch(sVar, this.f221213d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return z.CTRL_INDEX;
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr, long j16) {
        m2.e("MicroMsg.NetSceneGetAndroidIapPackage", "ErrType:" + i17 + ",errCode:" + i18 + ",errMsg:" + str, null);
        if (i17 != 0 || i18 != 0) {
            this.f221214e.onSceneEnd(i17, i18, str, this);
            return;
        }
        r03 r03Var = (r03) this.f221213d.f66621b.f66604a;
        m2.e("MicroMsg.NetSceneGetAndroidIapPackage", "business: errCode:" + r03Var.f408609d + ",errMsg:" + r03Var.f408610e, null);
        int i19 = r03Var.f408609d;
        String str2 = r03Var.f408610e;
        if (i19 == 0) {
            this.f221215f = r03Var.f408611f;
            this.f221216g = r03Var.f408612g;
        }
        this.f221214e.onSceneEnd(i17, i19, str2, this);
    }
}
