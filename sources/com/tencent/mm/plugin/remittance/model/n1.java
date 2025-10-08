package com.tencent.mm.plugin.remittance.model;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.pv;
import wq4.qv;

/* loaded from: classes2.dex */
public class n1 extends com.tencent.mm.wallet_core.model.y0 {

    /* renamed from: r, reason: collision with root package name */
    public qv f147608r;

    public n1(String str, String str2) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new pv();
        lVar.f66575b = new qv();
        lVar.f66577d = 2548;
        lVar.f66576c = "/cgi-bin/mmpay-bin/mmpayweworkuniontransferappsvr_transfer_paycheck";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f200676n = oVarA;
        pv pvVar = (pv) oVarA.f66620a.f66594a;
        pvVar.f407662d = str;
        pvVar.f407663e = str2;
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void K(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneUnionTransferPayCheck", "errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        qv qvVar = (qv) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        this.f147608r = qvVar;
        m2.j("MicroMsg.NetSceneUnionTransferPayCheck", "ret_code: %s, ret_msg: %s", Integer.valueOf(qvVar.f408517d), this.f147608r.f408518e);
        com.tencent.mm.modelbase.u0 u0Var = this.f200677o;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void L(com.tencent.mm.network.v0 v0Var) {
        qv qvVar = (qv) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        this.f200671f = qvVar.f408517d;
        this.f200673h = qvVar.f408518e;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 2548;
    }
}
