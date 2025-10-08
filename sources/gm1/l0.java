package gm1;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import wq4.f45;
import wq4.m53;
import wq4.n53;

/* loaded from: classes2.dex */
public class l0 extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f254463d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f254464e;

    /* renamed from: f, reason: collision with root package name */
    public f45 f254465f;

    public l0(LinkedList linkedList, int i16) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new m53();
        lVar.f66575b = new n53();
        lVar.f66576c = "/cgi-bin/micromsg-bin/getdynamiccardcode";
        lVar.f66577d = 1382;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f254463d = oVarA;
        m53 m53Var = (m53) oVarA.f66620a.f66594a;
        m53Var.f404678d = linkedList;
        m53Var.f404679e = i16;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f254464e = u0Var;
        return dispatch(sVar, this.f254463d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1382;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneGetDynamicCardCode", "onGYNetEnd, errType = %d, errCode = %d", Integer.valueOf(i17), Integer.valueOf(i18));
        if (i17 == 0 && i18 == 0) {
            this.f254465f = ((n53) this.f254463d.f66621b.f66604a).f405397d;
        }
        this.f254464e.onSceneEnd(i17, i18, str, this);
    }
}
