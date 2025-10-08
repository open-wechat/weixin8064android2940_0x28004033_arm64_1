package com.tencent.mm.plugin.remittance.model;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.iv;
import wq4.jv;

/* loaded from: classes4.dex */
public class l1 extends com.tencent.mm.wallet_core.model.y0 {

    /* renamed from: r, reason: collision with root package name */
    public jv f147570r;

    /* renamed from: s, reason: collision with root package name */
    public final String f147571s;

    public l1(String str, long j16, String str2) {
        this.f147571s = str;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new iv();
        lVar.f66575b = new jv();
        lVar.f66577d = 4895;
        lVar.f66576c = "/cgi-bin/mmpay-bin/uniontransfer_msgcheck";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f200676n = oVarA;
        iv ivVar = (iv) oVarA.f66620a.f66594a;
        ivVar.f401896d = str;
        ivVar.f401898f = str2;
        ivVar.f401897e = j16;
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void K(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneUnionTransferMsgCheck", "errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        jv jvVar = (jv) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        this.f147570r = jvVar;
        m2.j("MicroMsg.NetSceneUnionTransferMsgCheck", "ret_code: %s, ret_msg: %s", Integer.valueOf(jvVar.f402702d), this.f147570r.f402703e);
        com.tencent.mm.modelbase.u0 u0Var = this.f200677o;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void L(com.tencent.mm.network.v0 v0Var) {
        jv jvVar = (jv) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        this.f200671f = jvVar.f402702d;
        this.f200673h = jvVar.f402703e;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 4895;
    }
}
