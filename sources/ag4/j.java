package ag4;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.model.d1;
import wq4.j45;
import wq4.k45;

/* loaded from: classes2.dex */
public class j extends d1 {

    /* renamed from: d */
    public u0 f3200d;

    /* renamed from: e */
    public final o f3201e;

    /* renamed from: f */
    public k45 f3202f;

    public j(String str, int i16) {
        l lVar = new l();
        lVar.f66574a = new j45();
        lVar.f66575b = new k45();
        lVar.f66577d = 1988;
        lVar.f66576c = "/cgi-bin/mmpay-bin/qryecardbanklist4bind";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f3201e = oVarA;
        j45 j45Var = (j45) oVarA.f66620a.f66594a;
        j45Var.f402075d = str;
        j45Var.f402076e = i16;
        m2.j("MicroMsg.NetSceneQryBankList4Bind", "cardType: %s, openScene: %s", str, Integer.valueOf(i16));
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f3200d = u0Var;
        return dispatch(sVar, this.f3201e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1988;
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr, long j16) {
        m2.j("MicroMsg.NetSceneQryBankList4Bind", "errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        k45 k45Var = (k45) ((o) v0Var).f66621b.f66604a;
        this.f3202f = k45Var;
        m2.j("MicroMsg.NetSceneQryBankList4Bind", "ret_code: %d, ret_msg: %s", Integer.valueOf(k45Var.f402877d), this.f3202f.f402878e);
        u0 u0Var = this.f3200d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
