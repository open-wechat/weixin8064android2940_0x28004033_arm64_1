package com.tencent.mm.plugin.remittance.model;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.ft;
import wq4.gt;

/* loaded from: classes2.dex */
public class u extends com.tencent.mm.wallet_core.model.d1 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f147716d;

    /* renamed from: e */
    public com.tencent.mm.modelbase.u0 f147717e;

    /* renamed from: f */
    public gt f147718f;

    public u(String str, String str2) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new ft();
        lVar.f66575b = new gt();
        lVar.f66577d = 2850;
        lVar.f66576c = "/cgi-bin/mmpay-bin/f2fminiprogramconfirmrcvr";
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f147716d = oVarA;
        ft ftVar = (ft) oVarA.f66620a.f66594a;
        ftVar.f399358d = str;
        ftVar.f399359e = str2;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f147717e = u0Var;
        return dispatch(sVar, this.f147716d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 2850;
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr, long j16) {
        m2.j("MicroMsg.NetSceneF2FMinniProgramConfirm", "errType = %s errCode = %s errMsg = %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 == 0 && i18 == 0) {
            this.f147718f = (gt) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        }
        com.tencent.mm.modelbase.u0 u0Var = this.f147717e;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
