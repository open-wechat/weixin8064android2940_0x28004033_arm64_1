package com.tencent.mm.plugin.remittance.model;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.ln;
import wq4.mn;
import wq4.p96;
import wq4.z5;

/* loaded from: classes8.dex */
public class t extends com.tencent.mm.wallet_core.model.d1 implements w95.d, com.tencent.mm.wallet_core.model.t {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f147704d;

    /* renamed from: e, reason: collision with root package name */
    public mn f147705e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f147706f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f147707g = false;

    /* renamed from: h, reason: collision with root package name */
    public boolean f147708h = false;

    /* renamed from: i, reason: collision with root package name */
    public final String f147709i;

    public t(p96 p96Var, z5 z5Var, String str, int i16, String str2, String str3) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new ln();
        lVar.f66575b = new mn();
        lVar.f66577d = 2682;
        lVar.f66576c = "/cgi-bin/mmpay-bin/busif2fzerocallback";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f147704d = oVarA;
        ln lnVar = (ln) oVarA.f66620a.f66594a;
        lnVar.f404247e = z5Var;
        lnVar.f404246d = p96Var;
        lnVar.f404248f = str;
        lnVar.f404249g = i16;
        lnVar.f404250h = str2;
        this.f147709i = str3;
        m2.j("MicroMsg.NetSceneBusiF2fZeroCallback", "NetSceneBusiF2fZeroCallback, token %s AfterPlaceOrderCommReq %s zero_pay_extend: %s", str2, a.b(z5Var), str);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f147706f = u0Var;
        return dispatch(sVar, this.f147704d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 2682;
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr, long j16) {
        m2.j("MicroMsg.NetSceneBusiF2fZeroCallback", "errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        mn mnVar = (mn) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        this.f147705e = mnVar;
        m2.j("MicroMsg.NetSceneBusiF2fZeroCallback", "ret_code: %s, ret_msg: %s", Integer.valueOf(mnVar.f405039d), this.f147705e.f405040e);
        com.tencent.mm.modelbase.u0 u0Var = this.f147706f;
        if (u0Var != null) {
            this.f147707g = this.f147705e.f405041f == 1;
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
