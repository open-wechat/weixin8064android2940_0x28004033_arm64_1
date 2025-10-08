package nf3;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import java.util.LinkedList;
import q51.s1;
import wq4.mq;
import wq4.nq;

/* loaded from: classes2.dex */
public class m extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f310921d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f310922e;

    public m(LinkedList linkedList, String str) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new mq();
        lVar.f66575b = new nq();
        lVar.f66576c = "/cgi-bin/micromsg-bin/cancelpreorder";
        lVar.f66577d = s1.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f310922e = oVarA;
        mq mqVar = (mq) oVarA.f66620a.f66594a;
        mqVar.f405101e = linkedList;
        mqVar.f405100d = linkedList != null ? linkedList.size() : 0;
        mqVar.f405102f = str;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f310921d = u0Var;
        return dispatch(sVar, this.f310922e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return s1.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        int i19;
        nq nqVar = (nq) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        if (i18 == 0 && (i19 = nqVar.f405911d) != 0) {
            str = nqVar.f405912e;
            i18 = i19;
        }
        this.f310921d.onSceneEnd(i17, i18, str, this);
    }
}
