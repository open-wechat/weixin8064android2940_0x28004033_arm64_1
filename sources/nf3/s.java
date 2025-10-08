package nf3;

import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.wallet_core.model.d1;
import wq4.i46;
import wq4.j46;
import wq4.ku5;

/* loaded from: classes2.dex */
public class s extends d1 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f310942d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f310943e;

    /* renamed from: f, reason: collision with root package name */
    public String f310944f;

    public s(ku5 ku5Var, String str) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new i46();
        lVar.f66575b = new j46();
        lVar.f66576c = "/cgi-bin/micromsg-bin/submitmallorder";
        lVar.f66577d = 556;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f310943e = oVarA;
        i46 i46Var = (i46) oVarA.f66620a.f66594a;
        i46Var.f401329d = ku5Var;
        i46Var.f401330e = str;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f310942d = u0Var;
        return dispatch(sVar, this.f310943e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 556;
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr, long j16) {
        j46 j46Var = (j46) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        if (i17 == 0 && i18 == 0) {
            this.f310944f = j46Var.f402077d;
        }
        this.f310942d.onSceneEnd(i17, i18, str, this);
    }
}
