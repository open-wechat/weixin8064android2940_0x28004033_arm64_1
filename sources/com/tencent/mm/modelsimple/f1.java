package com.tencent.mm.modelsimple;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.jc5;
import wq4.qp5;
import wq4.rp5;

/* loaded from: classes2.dex */
public class f1 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f67181d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f67182e;

    public f1(int i16, jc5 jc5Var) {
        m2.j("MicroMsg.NetSceneSetMsgRemind", "[NetSceneSetMsgRemind] opType:%s RemindId:%s time:%s Type:%s SubType:%s", Integer.valueOf(i16), jc5Var.f402270d, Integer.valueOf(jc5Var.f402272f), Integer.valueOf(jc5Var.f402271e), Integer.valueOf(jc5Var.f402273g));
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new qp5();
        lVar.f66575b = new rp5();
        lVar.f66576c = "/cgi-bin/micromsg-bin/setmsgremind";
        lVar.f66577d = 525;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f67182e = oVarA;
        qp5 qp5Var = (qp5) oVarA.f66620a.f66594a;
        qp5Var.f408430d = i16 == 0 ? 1 : i16;
        qp5Var.f408431e = jc5Var;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f67181d = u0Var;
        return dispatch(sVar, this.f67182e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 525;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        if (i17 == 0 && i18 == 0) {
            m2.j("MicroMsg.NetSceneSetMsgRemind", "[onGYNetEnd] RemindId:%s", ((rp5) this.f67182e.f66621b.f66604a).f409220d);
        } else {
            m2.e("MicroMsg.NetSceneSetMsgRemind", "[onGYNetEnd] errType:%s,errCode:%s,errMsg:%s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        }
        this.f67181d.onSceneEnd(i17, i18, str, this);
    }
}
