package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.px5;
import wq4.ux5;
import wq4.vx5;

/* loaded from: classes4.dex */
public class f3 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f154400d;

    /* renamed from: e */
    public final int f154401e;

    /* renamed from: f */
    public final long f154402f;

    /* renamed from: g */
    public com.tencent.mm.modelbase.u0 f154403g;

    public f3(int i16, long j16, String str) {
        this.f154402f = 0L;
        this.f154402f = j16;
        this.f154401e = i16;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new ux5();
        lVar.f66575b = new vx5();
        lVar.f66576c = "/cgi-bin/micromsg-bin/mmsnstagoption";
        lVar.f66577d = com.tencent.mm.plugin.appbrand.jsapi.audio.a0.CTRL_INDEX;
        lVar.f66578e = 114;
        lVar.f66579f = 1000000114;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f154400d = oVarA;
        ux5 ux5Var = (ux5) oVarA.f66620a.f66594a;
        ux5Var.f412054d = i16;
        ux5Var.f412055e = j16;
        ux5Var.f412056f = str;
    }

    @Override // com.tencent.mm.modelbase.n1
    public final int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        SnsMethodCalculate.markStartTimeMs("doScene", "com.tencent.mm.plugin.sns.model.NetSceneSnsTagOption");
        this.f154403g = u0Var;
        int iDispatch = dispatch(sVar, this.f154400d, this);
        SnsMethodCalculate.markEndTimeMs("doScene", "com.tencent.mm.plugin.sns.model.NetSceneSnsTagOption");
        return iDispatch;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        SnsMethodCalculate.markStartTimeMs("getType", "com.tencent.mm.plugin.sns.model.NetSceneSnsTagOption");
        SnsMethodCalculate.markEndTimeMs("getType", "com.tencent.mm.plugin.sns.model.NetSceneSnsTagOption");
        return com.tencent.mm.plugin.appbrand.jsapi.audio.a0.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        SnsMethodCalculate.markStartTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.model.NetSceneSnsTagOption");
        if (i17 != 0 || i18 != 0) {
            this.f154403g.onSceneEnd(i17, i18, str, this);
            SnsMethodCalculate.markEndTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.model.NetSceneSnsTagOption");
            return;
        }
        px5 px5Var = ((vx5) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a).f412940d;
        px5Var.toString();
        int i19 = this.f154401e;
        if (i19 == 1 || i19 == 2) {
            com.tencent.mm.plugin.sns.storage.l2 l2VarO0 = l4.Mc().O0(px5Var.f407745d);
            l2VarO0.field_tagId = px5Var.f407745d;
            String str2 = px5Var.f407746e;
            boolean z16 = x8.f182599a;
            if (str2 == null) {
                str2 = "";
            }
            l2VarO0.field_tagName = str2;
            l2VarO0.field_count = px5Var.f407747f;
            l2VarO0.y0(px5Var.f407748g);
            l4.Mc().g1(l2VarO0);
        } else if (i19 == 3) {
            l4.Mc().x0(this.f154402f);
        }
        this.f154403g.onSceneEnd(i17, i18, str, this);
        SnsMethodCalculate.markEndTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.model.NetSceneSnsTagOption");
    }
}
