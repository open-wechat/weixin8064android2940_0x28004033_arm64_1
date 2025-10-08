package com.tencent.mm.plugin.remittance.model;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.lp;
import wq4.pp;
import wq4.qp;

/* loaded from: classes8.dex */
public class f0 extends com.tencent.mm.wallet_core.model.d1 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f147503d;

    /* renamed from: e */
    public com.tencent.mm.modelbase.u0 f147504e;

    public f0(String str, String str2, long j16, String str3) {
        m2.j("MicroMsg.NetScenePersonalPayCheck", "personalpay_order_id = %s ,trans_id = %s ,total_amount = %s\uff0cplaceorder_ext = %s", str, str2, Long.valueOf(j16), str3);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new pp();
        lVar.f66575b = new qp();
        lVar.f66577d = 5047;
        lVar.f66576c = "/cgi-bin/mmpay-bin/personalpaypaycheck";
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f147503d = oVarA;
        pp ppVar = (pp) oVarA.f66620a.f66594a;
        lp lpVar = new lp();
        lpVar.f404294d = str;
        lpVar.f404295e = str2;
        lpVar.f404296f = j16;
        lpVar.f404297g = str3;
        ppVar.f407549d = lpVar;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f147504e = u0Var;
        return dispatch(sVar, this.f147503d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 5047;
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr, long j16) {
        m2.j("MicroMsg.NetScenePersonalPayCheck", "errType = %s errCode = %s errMsg = %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 == 0 && i18 == 0) {
        }
        com.tencent.mm.modelbase.u0 u0Var = this.f147504e;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
