package cu0;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.pi;
import wq4.qi;

/* loaded from: classes4.dex */
public class e0 extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public u0 f206026d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f206027e;

    /* renamed from: f */
    public final Object f206028f;

    public e0(String str, String str2, int i16, Object obj) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new pi();
        lVar.f66575b = new qi();
        lVar.f66576c = "/cgi-bin/mmocbiz-bin/bizchatsearchcontact";
        lVar.f66577d = 1364;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f206027e = oVarA;
        pi piVar = (pi) oVarA.f66620a.f66594a;
        piVar.f407381d = str;
        piVar.f407382e = str2;
        piVar.f407383f = i16;
        this.f206028f = obj;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f206026d = u0Var;
        m2.j("MicroMsg.NetSceneBizChatSearchContact", "do scene", null);
        return dispatch(sVar, this.f206027e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1364;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        u0 u0Var = this.f206026d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
