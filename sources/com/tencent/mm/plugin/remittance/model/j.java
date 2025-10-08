package com.tencent.mm.plugin.remittance.model;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import ox0.i2;
import r53.i3;
import wq4.gv;
import wq4.hv;

/* loaded from: classes4.dex */
public class j extends com.tencent.mm.wallet_core.model.y0 {

    /* renamed from: r */
    public hv f147551r;

    public j(String str, String str2) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new gv();
        lVar.f66575b = new hv();
        lVar.f66577d = 4465;
        lVar.f66576c = "/cgi-bin/mmpay-bin/mmpayweworkuniontransferappsvr_transfer_transferbefore";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f200676n = oVarA;
        gv gvVar = (gv) oVarA.f66620a.f66594a;
        gvVar.f400319d = str;
        if (d3.d4(str)) {
            d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).fa().n(str, true);
            gvVar.f400320e = ((i2) ((mx0.b0) bv4.n0.c(mx0.b0.class))).Na(d3VarN.V0(), d3VarN.O0());
        }
        gvVar.f400321f = str2;
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void K(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneBeforeUnionTransfer", "errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        hv hvVar = (hv) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        this.f147551r = hvVar;
        m2.j("MicroMsg.NetSceneBeforeUnionTransfer", "ret_code: %s, ret_msg: %s", Integer.valueOf(hvVar.f401077d), this.f147551r.f401078e);
        com.tencent.mm.modelbase.u0 u0Var = this.f200677o;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void L(com.tencent.mm.network.v0 v0Var) {
        hv hvVar = (hv) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        this.f200671f = hvVar.f401077d;
        this.f200673h = hvVar.f401078e;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 4465;
    }
}
