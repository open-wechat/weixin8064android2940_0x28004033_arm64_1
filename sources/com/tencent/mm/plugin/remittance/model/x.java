package com.tencent.mm.plugin.remittance.model;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.ht;
import wq4.jt;

/* loaded from: classes10.dex */
public class x extends com.tencent.mm.wallet_core.model.d1 {

    /* renamed from: d, reason: collision with root package name */
    public jt f147739d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f147740e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f147741f;

    public x(String str, String str2, int i16, String str3, String str4, int i17, int i18, String str5, String str6, int i19) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new ht();
        lVar.f66575b = new jt();
        lVar.f66577d = 2773;
        lVar.f66576c = "/cgi-bin/mmpay-bin/f2fsucpage";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f147740e = oVarA;
        ht htVar = (ht) oVarA.f66620a.f66594a;
        htVar.f401025d = str;
        htVar.f401026e = str2;
        htVar.f401027f = i16;
        htVar.f401028g = str3;
        htVar.f401029h = str4;
        htVar.f401030i = i17;
        htVar.f401031m = i18;
        htVar.f401032n = str5;
        htVar.f401033o = str6;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f147741f = u0Var;
        return dispatch(sVar, this.f147740e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 2773;
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr, long j16) {
        m2.j("MicroMsg.NetSceneF2fSuccPage", "errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        jt jtVar = (jt) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        this.f147739d = jtVar;
        m2.j("MicroMsg.NetSceneF2fSuccPage", "ret_code: %s, ret_msg: %s", Integer.valueOf(jtVar.f402680d), this.f147739d.f402681e);
        com.tencent.mm.modelbase.u0 u0Var = this.f147741f;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
