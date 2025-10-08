package com.tencent.mm.plugin.remittance.model;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.rp;
import wq4.sp;

/* loaded from: classes4.dex */
public class g0 extends com.tencent.mm.wallet_core.model.d1 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f147514d;

    /* renamed from: e */
    public com.tencent.mm.modelbase.u0 f147515e;

    /* renamed from: f */
    public sp f147516f;

    public g0(String str, String str2, long j16) {
        m2.j("MicroMsg.NetScenePersonalPayPlaceOrder", "appID = %s \uff0coutPrepayId = %s ,,totalAmount = %s", str, str2, Long.valueOf(j16));
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new rp();
        lVar.f66575b = new sp();
        lVar.f66577d = 4304;
        lVar.f66576c = "/cgi-bin/mmpay-bin/personalpayplaceorder";
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f147514d = oVarA;
        rp rpVar = (rp) oVarA.f66620a.f66594a;
        rpVar.f409211d = str;
        rpVar.f409212e = str2;
        rpVar.f409213f = j16;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f147515e = u0Var;
        return dispatch(sVar, this.f147514d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 4304;
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr, long j16) {
        m2.j("MicroMsg.NetScenePersonalPayPlaceOrder", "errType = %s errCode = %s errMsg = %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 == 0 && i18 == 0) {
            this.f147516f = (sp) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        }
        com.tencent.mm.modelbase.u0 u0Var = this.f147515e;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
