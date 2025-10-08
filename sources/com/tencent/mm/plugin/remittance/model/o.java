package com.tencent.mm.plugin.remittance.model;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.dn;
import wq4.en;
import wq4.z5;

/* loaded from: classes8.dex */
public class o extends com.tencent.mm.wallet_core.model.d1 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f147609d;

    /* renamed from: e, reason: collision with root package name */
    public en f147610e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f147611f;

    public o(z5 z5Var, String str) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new dn();
        lVar.f66575b = new en();
        lVar.f66577d = 1241;
        lVar.f66576c = "/cgi-bin/mmpay-bin/busif2fpaycheck";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f147609d = oVarA;
        dn dnVar = (dn) oVarA.f66620a.f66594a;
        dnVar.f397442d = z5Var;
        dnVar.f397443e = str;
        m2.j("MicroMsg.NetSceneBusiF2fPayCheck", "NetSceneBusiF2fPayCheck, f2fId: %s, transId: %s, amount: %s req: %s", z5Var.f415740d, z5Var.f415741e, Integer.valueOf(z5Var.f415749p), a.b(z5Var));
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f147611f = u0Var;
        return dispatch(sVar, this.f147609d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1241;
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr, long j16) {
        m2.j("MicroMsg.NetSceneBusiF2fPayCheck", "errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        en enVar = (en) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        this.f147610e = enVar;
        m2.j("MicroMsg.NetSceneBusiF2fPayCheck", "ret_code: %s, ret_msg: %s", Integer.valueOf(enVar.f398321d), this.f147610e.f398322e);
        com.tencent.mm.modelbase.u0 u0Var = this.f147611f;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
