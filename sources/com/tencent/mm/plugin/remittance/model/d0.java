package com.tencent.mm.plugin.remittance.model;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.ia4;
import wq4.ja4;

/* loaded from: classes4.dex */
public class d0 extends com.tencent.mm.wallet_core.model.d1 {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f147492d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f147493e;

    /* renamed from: f */
    public ja4 f147494f;

    public d0(String str, double d16, String str2, String str3) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new ia4();
        lVar.f66575b = new ja4();
        lVar.f66577d = 4954;
        lVar.f66576c = "/cgi-bin/mmpay-bin/sjtpaypurchase";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f147493e = oVarA;
        ia4 ia4Var = (ia4) oVarA.f66620a.f66594a;
        ia4Var.f401425d = str;
        long jK0 = com.tencent.mm.wallet_core.ui.r1.k0(d16 + "", "100");
        ia4Var.f401426e = jK0;
        ia4Var.f401427f = str2;
        ia4Var.f401429h = str3;
        m2.j("MicroMsg.NetSceneMerchantPayPlaceOrder", "scanId: %s, totalAmount: %s , payerRemark\uff1a%s , qrcodeSenderUsername\uff1a%s", str, Long.valueOf(jK0), str2, str3);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f147492d = u0Var;
        return dispatch(sVar, this.f147493e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 4954;
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr, long j16) {
        m2.j("MicroMsg.NetSceneMerchantPayPlaceOrder", "onGYNetEnd, errType: %s, errCode: %s", Integer.valueOf(i17), Integer.valueOf(i18));
        ja4 ja4Var = (ja4) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        this.f147494f = ja4Var;
        m2.j("MicroMsg.NetSceneMerchantPayPlaceOrder", "retcode: %s, retmsg: %s", Integer.valueOf(ja4Var.f402199d), this.f147494f.f402200e);
        com.tencent.mm.modelbase.u0 u0Var = this.f147492d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
