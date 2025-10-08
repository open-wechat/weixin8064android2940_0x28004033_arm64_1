package com.tencent.mm.wallet_core.model;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.wxmm.v2helper;
import wq4.fv4;
import wq4.gv4;

/* loaded from: classes9.dex */
public class a1 extends d1 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f200496d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f200497e;

    public a1(String str) {
        this(str, null, null, -1, -1, -1);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f200496d = u0Var;
        return dispatch(sVar, this.f200497e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return v2helper.EMethodSetPlayerPreCorrectCofOff;
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr, long j16) {
        this.f200496d.onSceneEnd(i17, i18, str, this);
    }

    public a1(String str, String str2, String str3, int i16, int i17, int i18) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new fv4();
        lVar.f66575b = new gv4();
        lVar.f66576c = "/cgi-bin/mmpay-bin/paysubscribe";
        lVar.f66577d = v2helper.EMethodSetPlayerPreCorrectCofOff;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.wallet_core.ui.r1.L(str2);
        lVar.f66581h = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f200497e = oVarA;
        fv4 fv4Var = (fv4) oVarA.f66620a.f66594a;
        fv4Var.f399426d = str;
        fv4Var.f399432m = rf4.g0.b();
        fv4Var.f399427e = str3;
        if (!x8.K0(str2)) {
            fv4Var.f399428f = new com.tencent.mm.protobuf.g(str2.getBytes());
        }
        if (i16 >= 0) {
            fv4Var.f399429g = i16;
        }
        if (i17 >= 0) {
            fv4Var.f399430h = i17;
        }
        if (i18 >= 0) {
            fv4Var.f399431i = i18;
        }
    }
}
