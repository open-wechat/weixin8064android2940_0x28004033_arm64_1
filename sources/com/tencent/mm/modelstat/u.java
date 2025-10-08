package com.tencent.mm.modelstat;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.e3;
import wq4.t2;
import wq4.u2;

/* loaded from: classes4.dex */
public class u extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f67429d;

    /* renamed from: e */
    public com.tencent.mm.modelbase.u0 f67430e;

    public u(int i16, String str, int i17) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new t2();
        lVar.f66575b = new u2();
        lVar.f66576c = "/cgi-bin/mmoc-bin/ad/addatareport";
        lVar.f66577d = 1295;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f67429d = oVarA;
        t2 t2Var = (t2) oVarA.f66620a.f66594a;
        e3 e3Var = new e3();
        e3Var.f397871d = i16;
        e3Var.f397872e = new com.tencent.mm.protobuf.g(str.getBytes());
        e3Var.f397873f = i17;
        t2Var.f410409d.add(e3Var);
        m2.j("MicroMsg.NetSceneAdDataReport", "init logId:%d, logStr:%s", Integer.valueOf(i16), str);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        SnsMethodCalculate.markStartTimeMs("doScene", "com.tencent.mm.modelstat.NetSceneAdDataReport");
        this.f67430e = u0Var;
        int iDispatch = dispatch(sVar, this.f67429d, this);
        SnsMethodCalculate.markEndTimeMs("doScene", "com.tencent.mm.modelstat.NetSceneAdDataReport");
        return iDispatch;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        SnsMethodCalculate.markStartTimeMs("getType", "com.tencent.mm.modelstat.NetSceneAdDataReport");
        SnsMethodCalculate.markEndTimeMs("getType", "com.tencent.mm.modelstat.NetSceneAdDataReport");
        return 1295;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        SnsMethodCalculate.markStartTimeMs("onGYNetEnd", "com.tencent.mm.modelstat.NetSceneAdDataReport");
        u2 u2Var = (u2) this.f67429d.f66621b.f66604a;
        m2.j("MicroMsg.NetSceneAdDataReport", "onGYNetEnd, errType = %d, errCode = %d, ret=%d, msg=%s", Integer.valueOf(i17), Integer.valueOf(i18), Integer.valueOf(u2Var.f411235d), u2Var.f411236e);
        this.f67430e.onSceneEnd(i17, i18, str, this);
        SnsMethodCalculate.markEndTimeMs("onGYNetEnd", "com.tencent.mm.modelstat.NetSceneAdDataReport");
    }
}
