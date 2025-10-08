package com.tencent.mm.plugin.remittance.model;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.jf4;
import wq4.kf4;

/* loaded from: classes4.dex */
public class j0 extends com.tencent.mm.wallet_core.model.d1 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f147552d;

    /* renamed from: e, reason: collision with root package name */
    public kf4 f147553e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f147554f;

    /* renamed from: g, reason: collision with root package name */
    public final String f147555g;

    public j0(String str, long j16, String str2) {
        m2.j("Micromsg.NetSceneRemittanceMsgCheck", "transferID: %s, amount:%s msgCheckStr:%s", str, Long.valueOf(j16), str2);
        this.f147555g = str;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new jf4();
        lVar.f66575b = new kf4();
        lVar.f66577d = 6230;
        lVar.f66576c = "/cgi-bin/mmpay-bin/transfermsgcheck";
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f147552d = oVarA;
        jf4 jf4Var = (jf4) oVarA.f66620a.f66594a;
        jf4Var.f402338d = str;
        jf4Var.f402339e = j16;
        jf4Var.f402340f = str2;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f147554f = u0Var;
        return dispatch(sVar, this.f147552d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 6230;
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr, long j16) {
        m2.j("Micromsg.NetSceneRemittanceMsgCheck", "errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        kf4 kf4Var = (kf4) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        this.f147553e = kf4Var;
        m2.j("Micromsg.NetSceneRemittanceMsgCheck", "ret_code: %s, ret_msg: %s", Integer.valueOf(kf4Var.f403084d), this.f147553e.f403085e);
        com.tencent.mm.modelbase.u0 u0Var = this.f147554f;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
