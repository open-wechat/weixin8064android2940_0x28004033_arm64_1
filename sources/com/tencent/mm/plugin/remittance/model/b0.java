package com.tencent.mm.plugin.remittance.model;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.ea4;
import wq4.fa4;

/* loaded from: classes2.dex */
public class b0 extends com.tencent.mm.wallet_core.model.d1 {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f147478d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f147479e;

    /* renamed from: f */
    public fa4 f147480f;

    public b0(String str, int i16, String str2) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new ea4();
        lVar.f66575b = new fa4();
        lVar.f66577d = 4839;
        lVar.f66576c = "/cgi-bin/mmpay-bin/sjtpaystate";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f147479e = oVarA;
        ea4 ea4Var = (ea4) oVarA.f66620a.f66594a;
        ea4Var.f398070d = str;
        ea4Var.f398071e = i16;
        ea4Var.f398072f = str2;
        m2.j("MicroMsg.NetSceneMerchantPayCheckPay", "doScene trade_no\uff1a%s, pay_stats\uff1a%s, scan_id\uff1a%s", str, Integer.valueOf(i16), ea4Var.f398072f);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f147478d = u0Var;
        return dispatch(sVar, this.f147479e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 4708;
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr, long j16) {
        m2.j("MicroMsg.NetSceneMerchantPayCheckPay", "onGYNetEnd, errType: %s, errCode: %s", Integer.valueOf(i17), Integer.valueOf(i18));
        fa4 fa4Var = (fa4) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        this.f147480f = fa4Var;
        m2.j("MicroMsg.NetSceneMerchantPayCheckPay", "retcode: %s, retmsg: %s", Integer.valueOf(fa4Var.f398923d), this.f147480f.f398924e);
        com.tencent.mm.modelbase.u0 u0Var = this.f147478d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
