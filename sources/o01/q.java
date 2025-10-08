package o01;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import java.util.LinkedList;
import wq4.d75;
import wq4.e75;

/* loaded from: classes8.dex */
public class q extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f315838d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f315839e;

    public q(int i16) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new d75();
        lVar.f66575b = new e75();
        lVar.f66576c = "/cgi-bin/micromsg-bin/rcptinfotouch";
        lVar.f66577d = 419;
        lVar.f66578e = 204;
        lVar.f66579f = 1000000204;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f315839e = oVarA;
        ((d75) oVarA.f66620a.f66594a).f397208d = i16;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f315838d = u0Var;
        return dispatch(sVar, this.f315839e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 419;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        if (i17 == 0 && i18 == 0) {
            e75 e75Var = (e75) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
            LinkedList linkedList = e75Var.f398001d.f414058e;
            if (linkedList != null) {
                linkedList.size();
                m01.l.aa();
                m01.l.fa().j(e75Var.f398001d.f414058e);
                m01.l.aa();
                m01.l.fa().i();
            }
        }
        this.f315838d.onSceneEnd(i17, i18, str, this);
    }
}
