package gm1;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.appbrand.jsapi.finder.e1;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.hq4;
import wq4.ld5;
import wq4.md5;

/* loaded from: classes2.dex */
public class o0 extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f254487d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f254488e;

    public o0(LinkedList linkedList) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new ld5();
        lVar.f66575b = new md5();
        lVar.f66576c = "/cgi-bin/micromsg-bin/reportdynamiccardcodeaction";
        lVar.f66577d = e1.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f254487d = oVarA;
        ((ld5) oVarA.f66620a.f66594a).f403974d = linkedList;
        if (linkedList != null) {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                String str = ((hq4) it.next()).f400971d;
            }
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f254488e = u0Var;
        return dispatch(sVar, this.f254487d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return e1.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneReportDynamicCardCodeAction", "onGYNetEnd, errType = %d, errCode = %d", Integer.valueOf(i17), Integer.valueOf(i18));
        this.f254488e.onSceneEnd(i17, i18, str, this);
    }
}
