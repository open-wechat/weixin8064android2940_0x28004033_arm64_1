package o01;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import java.util.LinkedList;
import wq4.a75;
import wq4.z65;

/* loaded from: classes8.dex */
public class o extends n1 implements l0 {

    /* renamed from: d */
    public u0 f315832d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f315833e;

    /* renamed from: f */
    public boolean f315834f;

    public o(int i16, String str, String str2, int i17) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new z65();
        lVar.f66575b = new a75();
        lVar.f66576c = "/cgi-bin/micromsg-bin/rcptinfoquery";
        lVar.f66577d = 417;
        lVar.f66578e = 202;
        lVar.f66579f = 1000000202;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f315833e = oVarA;
        z65 z65Var = (z65) oVarA.f66620a.f66594a;
        z65Var.f415771d = i16;
        z65Var.f415772e = str;
        z65Var.f415773f = str2;
        z65Var.f415774g = i17;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f315832d = u0Var;
        return dispatch(sVar, this.f315833e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 417;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        if (i17 == 0 && i18 == 0) {
            a75 a75Var = (a75) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
            String str2 = a75Var.f394507f;
            this.f315834f = a75Var.f394508g == 1;
            LinkedList linkedList = a75Var.f394505d.f414058e;
            if (linkedList != null) {
                linkedList.size();
                m01.l.aa();
                m01.l.fa().j(a75Var.f394505d.f414058e);
                m01.l.aa();
                m01.l.fa().i();
            }
        }
        this.f315832d.onSceneEnd(i17, i18, str, this);
    }
}
