package com.tencent.mm.plugin.remittance.model;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.av;
import wq4.bv;

/* loaded from: classes4.dex */
public class i extends com.tencent.mm.wallet_core.model.y0 {

    /* renamed from: r, reason: collision with root package name */
    public bv f147542r;

    public i(String str, String str2) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new av();
        lVar.f66575b = new bv();
        lVar.f66577d = 2783;
        lVar.f66576c = "/cgi-bin/mmpay-bin/beforetransfer";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f200676n = oVarA;
        av avVar = (av) oVarA.f66620a.f66594a;
        avVar.f395117d = str;
        if (!mq4.x.c()) {
            avVar.f395118e = mq4.x.f306284a;
        }
        avVar.f395119f = str2;
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void K(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneBeforeTransfer", "errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        bv bvVar = (bv) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        this.f147542r = bvVar;
        m2.j("MicroMsg.NetSceneBeforeTransfer", "ret_code: %s, ret_msg: %s", Integer.valueOf(bvVar.f395931d), this.f147542r.f395932e);
        com.tencent.mm.modelbase.u0 u0Var = this.f200677o;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void L(com.tencent.mm.network.v0 v0Var) {
        bv bvVar = (bv) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        this.f200671f = bvVar.f395931d;
        this.f200673h = bvVar.f395932e;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 2783;
    }
}
