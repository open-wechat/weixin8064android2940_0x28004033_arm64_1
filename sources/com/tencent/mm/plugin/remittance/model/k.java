package com.tencent.mm.plugin.remittance.model;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.vm;
import wq4.wm;

/* loaded from: classes8.dex */
public class k extends com.tencent.mm.wallet_core.model.d1 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f147560d;

    /* renamed from: e, reason: collision with root package name */
    public wm f147561e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f147562f;

    public k(String str, String str2, String str3, int i16, com.tencent.mm.protobuf.g gVar, String str4) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new vm();
        lVar.f66575b = new wm();
        lVar.f66577d = 1680;
        lVar.f66576c = "/cgi-bin/mmpay-bin/busif2factqry";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f147560d = oVarA;
        vm vmVar = (vm) oVarA.f66620a.f66594a;
        vmVar.f412627f = str3;
        vmVar.f412625d = str;
        vmVar.f412626e = str2;
        vmVar.f412628g = i16;
        vmVar.f412629h = gVar;
        vmVar.f412630i = str4;
        m2.j("MicroMsg.NetSceneBusiF2fActQry", "NetSceneBusiF2fPayCheck, f2fId: %s, transId: %s, amount: %s", str, str2, Integer.valueOf(i16));
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f147562f = u0Var;
        return dispatch(sVar, this.f147560d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1680;
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr, long j16) {
        m2.j("MicroMsg.NetSceneBusiF2fActQry", "errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        wm wmVar = (wm) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        this.f147561e = wmVar;
        m2.j("MicroMsg.NetSceneBusiF2fActQry", "ret_code: %s, ret_msg: %s", Integer.valueOf(wmVar.f413532d), this.f147561e.f413533e);
        com.tencent.mm.modelbase.u0 u0Var = this.f147562f;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
