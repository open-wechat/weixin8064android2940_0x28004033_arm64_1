package vt0;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import wq4.qf;
import wq4.rf;

/* loaded from: classes2.dex */
public class s0 extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f385989d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f385990e;

    public s0(LinkedList linkedList) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new qf();
        lVar.f66575b = new rf();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/wxausrevent/batchswitchservicenotifyoption";
        lVar.f66577d = 1176;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f385989d = oVarA;
        ((qf) oVarA.f66620a.f66594a).f408231d = linkedList;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        m2.j("MicroMsg.NetSceneBatchSwitchServiceNotifyOption", "doScene", null);
        this.f385990e = u0Var;
        return dispatch(sVar, this.f385989d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1176;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneBatchSwitchServiceNotifyOption", "onGYNetEnd, errType = %d, errCode = %d, errMsg = %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        com.tencent.mm.modelbase.u0 u0Var = this.f385990e;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
