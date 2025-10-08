package com.tencent.mm.plugin.remittance.model;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.lp;
import wq4.tp;
import wq4.up;

/* loaded from: classes8.dex */
public class i0 extends com.tencent.mm.wallet_core.model.d1 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f147543d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f147544e;

    /* renamed from: f, reason: collision with root package name */
    public up f147545f;

    public i0(lp lpVar) {
        m2.j("MicroMsg.NetScenePersonalPaySuccPage", "personalpay_order_id = %s ,trans_id = %s ,total_amount = %s\uff0cplaceorder_ext = %s", lpVar.f404294d, lpVar.f404295e, Long.valueOf(lpVar.f404296f), lpVar.f404297g);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new tp();
        lVar.f66575b = new up();
        lVar.f66577d = 4587;
        lVar.f66576c = "/cgi-bin/mmpay-bin/personalpaysuccpage";
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f147543d = oVarA;
        ((tp) oVarA.f66620a.f66594a).f410910d = lpVar;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f147544e = u0Var;
        return dispatch(sVar, this.f147543d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 4587;
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr, long j16) {
        m2.j("MicroMsg.NetScenePersonalPaySuccPage", "errType = %s errCode = %s errMsg = %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 == 0 && i18 == 0) {
            this.f147545f = (up) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        }
        com.tencent.mm.modelbase.u0 u0Var = this.f147544e;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
