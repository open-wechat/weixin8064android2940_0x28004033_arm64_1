package com.tencent.mm.plugin.remittance.model;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.lv;
import wq4.mv;

/* loaded from: classes2.dex */
public class m1 extends com.tencent.mm.wallet_core.model.y0 {

    /* renamed from: r */
    public mv f147590r;

    public m1(String str, int i16) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new lv();
        lVar.f66575b = new mv();
        lVar.f66577d = 4808;
        lVar.f66576c = "/cgi-bin/mmpay-bin/mmpayweworkuniontransferappsvr_transfer_notify";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f200676n = oVarA;
        lv lvVar = (lv) oVarA.f66620a.f66594a;
        lvVar.f404420d = str;
        lvVar.f404421e = i16;
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void K(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneUnionTransferNotify", "errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        mv mvVar = (mv) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        this.f147590r = mvVar;
        m2.j("MicroMsg.NetSceneUnionTransferNotify", "ret_code: %s, ret_msg: %s", Integer.valueOf(mvVar.f405189d), this.f147590r.f405190e);
        com.tencent.mm.modelbase.u0 u0Var = this.f200677o;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void L(com.tencent.mm.network.v0 v0Var) {
        mv mvVar = (mv) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        this.f200671f = mvVar.f405189d;
        this.f200673h = mvVar.f405190e;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 4808;
    }
}
