package com.tencent.mm.plugin.remittance.model;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.k75;
import wq4.nv;
import wq4.ov;
import wq4.we6;

/* loaded from: classes10.dex */
public class k1 extends com.tencent.mm.wallet_core.model.y0 {

    /* renamed from: r, reason: collision with root package name */
    public ov f147566r;

    /* renamed from: s, reason: collision with root package name */
    public final int f147567s;

    public k1(String str, String str2, String str3, int i16, String str4, String str5) {
        this.f147567s = 1;
        this.f147567s = i16;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new nv();
        lVar.f66575b = new ov();
        lVar.f66577d = 2717;
        lVar.f66576c = "/cgi-bin/mmpay-bin/uniontransfer_operation";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f200676n = oVarA;
        nv nvVar = (nv) oVarA.f66620a.f66594a;
        nvVar.f406036e = str;
        nvVar.f406035d = str2;
        nvVar.f406037f = str3;
        nvVar.f406038g = i16;
        nvVar.f406039h = str4;
        nvVar.f406040i = str5;
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void K(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneUnionTransferConfirm", "errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        ov ovVar = (ov) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        this.f147566r = ovVar;
        m2.j("MicroMsg.NetSceneUnionTransferConfirm", "ret_code: %s, ret_msg: %s", Integer.valueOf(ovVar.f406823d), this.f147566r.f406824e);
        com.tencent.mm.modelbase.u0 u0Var = this.f200677o;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void L(com.tencent.mm.network.v0 v0Var) {
        ov ovVar = (ov) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        this.f200671f = ovVar.f406823d;
        this.f200673h = ovVar.f406824e;
    }

    public k75 S() {
        if (this.f147566r.f406825f == null) {
            return null;
        }
        k75 k75Var = new k75();
        we6 we6Var = this.f147566r.f406825f;
        k75Var.f402954d = we6Var.f413315d;
        k75Var.f402955e = we6Var.f413316e;
        k75Var.f402956f = we6Var.f413317f;
        k75Var.f402957g = we6Var.f413318g;
        k75Var.f402958h = we6Var.f413319h;
        return k75Var;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 2717;
    }
}
