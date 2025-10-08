package vk3;

import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.appbrand.jsapi.nc;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.yw;
import wq4.zw;

/* loaded from: classes4.dex */
public class d extends b {

    /* renamed from: r */
    public final o f383937r;

    /* renamed from: s */
    public zw f383938s;

    /* renamed from: t */
    public u0 f383939t;

    public d(String str, String str2, String str3, String str4) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new yw();
        lVar.f66575b = new zw();
        lVar.f66577d = nc.CTRL_INDEX;
        lVar.f66576c = "/cgi-bin/mmpay-bin/checkbankbind_tsbc";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f383937r = oVarA;
        yw ywVar = (yw) oVarA.f66620a.f66594a;
        ywVar.f415571d = str;
        ywVar.f415572e = str2;
        ywVar.f415573f = str3;
        ywVar.f415574g = str4;
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void K(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneBankRemitCheckBankBind", "errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        zw zwVar = (zw) ((o) v0Var).f66621b.f66604a;
        this.f383938s = zwVar;
        m2.j("MicroMsg.NetSceneBankRemitCheckBankBind", "retcode: %s, retmsg: %s", Integer.valueOf(zwVar.f416427d), this.f383938s.f416428e);
        u0 u0Var = this.f383939t;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void L(v0 v0Var) {
        zw zwVar = (zw) ((o) v0Var).f66621b.f66604a;
        this.f200671f = zwVar.f416427d;
        this.f200673h = zwVar.f416428e;
    }

    @Override // com.tencent.mm.wallet_core.model.y0, com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f383939t = u0Var;
        return dispatch(sVar, this.f383937r, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return nc.CTRL_INDEX;
    }
}
