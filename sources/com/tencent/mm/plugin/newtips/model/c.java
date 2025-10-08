package com.tencent.mm.plugin.newtips.model;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import wq4.o35;
import wq4.p35;

/* loaded from: classes4.dex */
public class c extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f143536d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f143537e;

    /* renamed from: f, reason: collision with root package name */
    public final String f143538f;

    public c(String str) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new o35();
        lVar.f66575b = new p35();
        lVar.f66576c = "/cgi-bin/micromsg-bin/pushnewtips";
        lVar.f66577d = 597;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f143537e = oVarA;
        ((o35) oVarA.f66620a.f66594a).f406229g = str;
        this.f143538f = str;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f143536d = u0Var;
        return dispatch(sVar, this.f143537e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 597;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        if (i17 != 0 || i18 != 0) {
            m2.e("MicroMsg.NewTips.NetScenePushNewTips", "errType:" + i17 + " errCode:" + i18, null);
            this.f143536d.onSceneEnd(i17, i18, str, this);
            return;
        }
        p35 p35Var = (p35) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        boolean z16 = p35Var.f407031d;
        Boolean boolValueOf = Boolean.valueOf(z16);
        String str2 = this.f143538f;
        m2.j("MicroMsg.NewTips.NewTipsHelper", "setLocalNewTipsState() uniqueId:%s isReject:%s", str2, boolValueOf);
        r4 r4VarH = r4.H("new_tips_" + rg0.m.i());
        r4VarH.getClass();
        r4VarH.putBoolean(str2, z16);
        this.f143536d.onSceneEnd(i17, i18, str, this);
        m2.j("MicroMsg.NewTips.NetScenePushNewTips", "onGYNetEnd() uniqueId:%s IsReject:%s", str2, Boolean.valueOf(p35Var.f407031d));
    }
}
