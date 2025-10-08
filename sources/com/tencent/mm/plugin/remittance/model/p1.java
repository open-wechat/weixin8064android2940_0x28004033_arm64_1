package com.tencent.mm.plugin.remittance.model;

import com.tencent.mm.plugin.wxpaysdk.api.ResendMsgInfo;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.kl4;
import wq4.tv;
import wq4.uv;

/* loaded from: classes10.dex */
public class p1 extends com.tencent.mm.wallet_core.model.y0 {

    /* renamed from: r, reason: collision with root package name */
    public uv f147645r;

    /* renamed from: s, reason: collision with root package name */
    public final int f147646s;

    public p1(int i16, String str, String str2) {
        this.f147646s = i16;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new tv();
        lVar.f66575b = new uv();
        lVar.f66577d = 2838;
        lVar.f66576c = "/cgi-bin/mmpay-bin/mmpayweworkuniontransferappsvr_transfer_querydetail";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f200676n = oVarA;
        tv tvVar = (tv) oVarA.f66620a.f66594a;
        tvVar.f411074d = str;
        tvVar.f411075e = str2;
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void K(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneUnionTransferQuery", "errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        uv uvVar = (uv) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        this.f147645r = uvVar;
        m2.j("MicroMsg.NetSceneUnionTransferQuery", "ret_code: %s, ret_msg: %s", Integer.valueOf(uvVar.f411988d), this.f147645r.f411989e);
        com.tencent.mm.modelbase.u0 u0Var = this.f200677o;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void L(com.tencent.mm.network.v0 v0Var) {
        uv uvVar = (uv) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        this.f200671f = uvVar.f411988d;
        this.f200673h = uvVar.f411989e;
    }

    public ResendMsgInfo S() {
        ResendMsgInfo resendMsgInfo = new ResendMsgInfo();
        kl4 kl4Var = this.f147645r.f411995n;
        if (kl4Var != null) {
            resendMsgInfo.f178374d = kl4Var.f403225d;
            resendMsgInfo.f178375e = kl4Var.f403226e;
            resendMsgInfo.f178376f = kl4Var.f403227f;
            resendMsgInfo.f178377g = kl4Var.f403228g;
            resendMsgInfo.f178378h = kl4Var.f403229h;
        }
        return resendMsgInfo;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 2838;
    }
}
