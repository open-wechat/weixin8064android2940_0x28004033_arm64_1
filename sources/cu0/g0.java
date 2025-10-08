package cu0;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.i60;
import wq4.j60;
import wq4.jw2;

/* loaded from: classes4.dex */
public class g0 extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public u0 f206036d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f206037e;

    /* renamed from: f */
    public final Object f206038f;

    public g0(String str, jw2 jw2Var, Object obj) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new i60();
        lVar.f66575b = new j60();
        lVar.f66576c = "/cgi-bin/mmocbiz-bin/createbizchatinfo";
        lVar.f66577d = 1355;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f206037e = oVarA;
        i60 i60Var = (i60) oVarA.f66620a.f66594a;
        i60Var.f401352d = str;
        i60Var.f401353e = jw2Var;
        this.f206038f = obj;
    }

    public j60 K() {
        com.tencent.mm.protobuf.f fVar;
        com.tencent.mm.modelbase.o oVar = this.f206037e;
        if (oVar == null || (fVar = oVar.f66621b.f66604a) == null) {
            return null;
        }
        return (j60) fVar;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f206036d = u0Var;
        m2.j("MicroMsg.brandservice.NetSceneCreateBizChatInfo", "do scene", null);
        return dispatch(sVar, this.f206037e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1355;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        u0 u0Var = this.f206036d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
