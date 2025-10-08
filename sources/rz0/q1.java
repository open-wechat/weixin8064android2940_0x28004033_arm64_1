package rz0;

import wq4.ln5;
import wq4.mn5;
import wq4.oh5;

/* loaded from: classes4.dex */
public class q1 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f351000d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f351001e;

    public q1(String str) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new ln5();
        lVar.f66575b = new mn5();
        lVar.f66576c = "/cgi-bin/micromsg-bin/sendverifyemail";
        lVar.f66577d = 108;
        lVar.f66578e = 43;
        lVar.f66579f = 1000000043;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f351001e = oVarA;
        ln5 ln5Var = (ln5) oVarA.f66620a.f66594a;
        oh5 oh5Var = new oh5();
        oh5Var.f406577d = str;
        oh5Var.f406578e = true;
        ln5Var.f404278d = oh5Var;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f351000d = u0Var;
        return dispatch(sVar, this.f351001e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 108;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        updateDispatchId(i16);
        this.f351000d.onSceneEnd(i17, i18, str, this);
    }
}
