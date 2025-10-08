package com.tencent.mm.plugin.remittance.model;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.cv;
import wq4.dv;

/* loaded from: classes2.dex */
public class k0 extends com.tencent.mm.wallet_core.model.d1 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f147563d;

    /* renamed from: e, reason: collision with root package name */
    public dv f147564e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f147565f;

    public k0(String str, String str2, String str3, String str4, long j16, String str5) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new cv();
        lVar.f66575b = new dv();
        lVar.f66577d = 1779;
        lVar.f66576c = "/cgi-bin/mmpay-bin/transferoldpaycheck";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f147563d = oVarA;
        cv cvVar = (cv) oVarA.f66620a.f66594a;
        cvVar.f396783d = str;
        cvVar.f396784e = str2;
        cvVar.f396785f = str3;
        cvVar.f396786g = str4;
        cvVar.f396787h = j16;
        cvVar.f396788i = str5;
        m2.j("MicroMsg.NetSceneRemittancePayCheck", "reqKey: %s, transfer: %s, fee: %s", str, str2, Long.valueOf(j16));
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f147565f = u0Var;
        return dispatch(sVar, this.f147563d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1779;
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr, long j16) {
        m2.j("MicroMsg.NetSceneRemittancePayCheck", "errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        dv dvVar = (dv) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        this.f147564e = dvVar;
        m2.j("MicroMsg.NetSceneRemittancePayCheck", "ret_code: %s, ret_msg: %s", Integer.valueOf(dvVar.f397650d), this.f147564e.f397651e);
        com.tencent.mm.modelbase.u0 u0Var = this.f147565f;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
