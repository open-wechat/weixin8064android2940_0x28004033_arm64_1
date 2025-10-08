package q24;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import java.util.LinkedList;
import wq4.rn4;
import wq4.sn4;

/* loaded from: classes4.dex */
public class e extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f332680d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f332681e;

    public e(int i16, LinkedList linkedList, int i17) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new rn4();
        lVar.f66575b = new sn4();
        lVar.f66576c = "/cgi-bin/micromsg-bin/opvoicereminder";
        lVar.f66577d = 331;
        lVar.f66578e = 150;
        lVar.f66579f = 1000000150;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f332681e = oVarA;
        rn4 rn4Var = (rn4) oVarA.f66620a.f66594a;
        rn4Var.f409182d = i16;
        rn4Var.f409184f = linkedList;
        rn4Var.f409183e = i17;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f332680d = u0Var;
        return dispatch(sVar, this.f332681e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 331;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        updateDispatchId(i16);
        this.f332680d.onSceneEnd(i17, i18, str, this);
    }
}
