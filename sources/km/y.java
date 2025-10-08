package km;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import wq4.hg5;
import wq4.ig5;

/* loaded from: classes2.dex */
public class y extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f291462d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f291463e;

    public y(String str, String str2) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new hg5();
        lVar.f66575b = new ig5();
        lVar.f66576c = "/cgi-bin/micromsg-bin/revokechatroomqrcode";
        lVar.f66577d = 700;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f291463e = oVarA;
        hg5 hg5Var = (hg5) oVarA.f66620a.f66594a;
        hg5Var.f400782d = str;
        hg5Var.f400783e = str2;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f291462d = u0Var;
        return dispatch(sVar, this.f291463e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 700;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        com.tencent.mm.modelbase.o oVar = this.f291463e;
        this.f291462d.onSceneEnd(i17, i18, str, this);
    }
}
