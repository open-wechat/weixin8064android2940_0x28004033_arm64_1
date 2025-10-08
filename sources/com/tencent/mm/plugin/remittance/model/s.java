package com.tencent.mm.plugin.remittance.model;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.jn;
import wq4.kn;
import wq4.z5;

/* loaded from: classes8.dex */
public class s extends com.tencent.mm.wallet_core.model.d1 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f147698d;

    /* renamed from: e, reason: collision with root package name */
    public kn f147699e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f147700f;

    public s(z5 z5Var, String str) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new jn();
        lVar.f66575b = new kn();
        lVar.f66577d = 2702;
        lVar.f66576c = "/cgi-bin/mmpay-bin/busif2funlockfavor";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f147698d = oVarA;
        jn jnVar = (jn) oVarA.f66620a.f66594a;
        jnVar.f402544d = z5Var;
        jnVar.f402545e = str;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(886, 0);
        m2.j("MicroMsg.NetSceneBusiF2fUnlockFavor", "NetSceneBusiF2fUnlockFavor, f2fId: %s, transId: %s, amount: %s", z5Var.f415740d, z5Var.f415741e, Integer.valueOf(z5Var.f415749p));
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f147700f = u0Var;
        return dispatch(sVar, this.f147698d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 2702;
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr, long j16) {
        m2.j("MicroMsg.NetSceneBusiF2fUnlockFavor", "errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        kn knVar = (kn) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        this.f147699e = knVar;
        m2.j("MicroMsg.NetSceneBusiF2fUnlockFavor", "ret_code: %s, ret_msg: %s", Integer.valueOf(knVar.f403266d), this.f147699e.f403267e);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(886, 1);
        com.tencent.mm.modelbase.u0 u0Var = this.f147700f;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
