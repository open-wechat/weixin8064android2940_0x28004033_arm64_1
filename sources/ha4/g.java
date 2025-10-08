package ha4;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import java.util.LinkedList;
import wq4.sf3;
import wq4.tf3;

/* loaded from: classes2.dex */
public class g extends n1 implements l0 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f260282d;

    /* renamed from: e */
    public u0 f260283e = null;

    /* renamed from: f */
    public LinkedList f260284f;

    public g(LinkedList linkedList, String str) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new sf3();
        lVar.f66575b = new tf3();
        lVar.f66576c = "/cgi-bin/micromsg-bin/gettranstext";
        lVar.f66577d = 631;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f260282d = oVarA;
        sf3 sf3Var = (sf3) oVarA.f66620a.f66594a;
        sf3Var.f409850e = linkedList;
        sf3Var.f409849d = linkedList.size();
        sf3Var.f409851f = str;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f260283e = u0Var;
        return dispatch(sVar, this.f260282d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 631;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        com.tencent.mm.modelbase.o oVar = this.f260282d;
        this.f260284f = ((tf3) oVar.f66621b.f66604a).f410730e;
        this.f260283e.onSceneEnd(i17, i18, str, this);
    }
}
