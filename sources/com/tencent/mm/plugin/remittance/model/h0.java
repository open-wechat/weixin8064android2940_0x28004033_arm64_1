package com.tencent.mm.plugin.remittance.model;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.bf5;
import wq4.cf5;

/* loaded from: classes2.dex */
public class h0 extends com.tencent.mm.wallet_core.model.d1 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f147539d;

    /* renamed from: e */
    public com.tencent.mm.modelbase.u0 f147540e;

    /* renamed from: f */
    public cf5 f147541f;

    public h0(String str, String str2) {
        m2.j("MicroMsg.NetScenePersonalPayRequestPayment", "appID = %s\uff0cout_prepay_id = %s", str, str2);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new bf5();
        lVar.f66575b = new cf5();
        lVar.f66577d = 4912;
        lVar.f66576c = "/cgi-bin/mmpay-bin/personalpayrequestpayment";
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f147539d = oVarA;
        bf5 bf5Var = (bf5) oVarA.f66620a.f66594a;
        bf5Var.f395528d = str;
        bf5Var.f395529e = str2;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f147540e = u0Var;
        return dispatch(sVar, this.f147539d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 4912;
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr, long j16) {
        m2.j("MicroMsg.NetScenePersonalPayRequestPayment", "errType = %s errCode = %s errMsg = %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 == 0 && i18 == 0) {
            this.f147541f = (cf5) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        }
        com.tencent.mm.modelbase.u0 u0Var = this.f147540e;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
