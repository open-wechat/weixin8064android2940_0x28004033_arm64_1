package gm1;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.e33;
import wq4.f33;
import wq4.o06;

/* loaded from: classes11.dex */
public class h0 extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f254423d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f254424e;

    /* renamed from: f, reason: collision with root package name */
    public String f254425f;

    public h0(String str, int i16, String str2, String str3, String str4, String str5, int i17, String str6, o06 o06Var) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new e33();
        lVar.f66575b = new f33();
        lVar.f66576c = "/cgi-bin/micromsg-bin/getcarditeminfo";
        lVar.f66577d = 1057;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        lVar.f66588o = 2;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f254423d = oVarA;
        e33 e33Var = (e33) oVarA.f66620a.f66594a;
        e33Var.f397874d = str;
        e33Var.f397875e = i16;
        e33Var.f397876f = str2;
        e33Var.f397877g = str3;
        e33Var.f397879i = str4;
        e33Var.f397878h = str5;
        e33Var.f397880m = i17;
        e33Var.f397881n = str6;
        e33Var.f397882o = o06Var;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f254424e = u0Var;
        return dispatch(sVar, this.f254423d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1057;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneGetCardItemInfo", "onGYNetEnd, errType = %d, errCode = %d", Integer.valueOf(i17), Integer.valueOf(i18));
        if (i17 == 0 && i18 == 0) {
            this.f254425f = ((f33) this.f254423d.f66621b.f66604a).f398734d;
        }
        this.f254424e.onSceneEnd(i17, i18, str, this);
    }
}
