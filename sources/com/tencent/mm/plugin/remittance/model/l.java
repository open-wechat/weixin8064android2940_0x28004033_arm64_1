package com.tencent.mm.plugin.remittance.model;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.xm;
import wq4.ym;

/* loaded from: classes2.dex */
public class l extends com.tencent.mm.wallet_core.model.d1 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f147568d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f147569e;

    public l(xm xmVar) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = xmVar;
        lVar.f66575b = new ym();
        lVar.f66577d = 4611;
        lVar.f66576c = "/cgi-bin/mmpay-bin/busif2fcancelpay";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        this.f147568d = lVar.a();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f147569e = u0Var;
        return dispatch(sVar, this.f147568d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 4611;
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr, long j16) {
        m2.j("MicroMsg.NetSceneBusiF2fCancelPay", "errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        com.tencent.mm.modelbase.u0 u0Var = this.f147569e;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
