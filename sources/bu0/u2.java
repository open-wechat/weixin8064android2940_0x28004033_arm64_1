package bu0;

import java.util.LinkedList;
import wq4.gd5;
import wq4.hd5;

/* loaded from: classes2.dex */
public class u2 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f17955d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f17956e;

    public u2(LinkedList linkedList) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new gd5();
        lVar.f66575b = new hd5();
        lVar.f66576c = "/cgi-bin/micromsg-bin/reportcommand";
        lVar.f66577d = 2592;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f17956e = oVarA;
        gd5 gd5Var = (gd5) oVarA.f66620a.f66594a;
        if (linkedList != null) {
            gd5Var.f399836d = linkedList;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneReportBrandSession", "reportcommand MsgReport size %d", Integer.valueOf(gd5Var.f399836d.size()));
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f17955d = u0Var;
        return dispatch(sVar, this.f17956e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 2592;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        this.f17955d.onSceneEnd(i17, i18, str, this);
    }
}
