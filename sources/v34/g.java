package v34;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import java.util.LinkedList;
import wq4.h76;
import wq4.i76;

/* loaded from: classes4.dex */
public class g extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f378070d;

    /* renamed from: e, reason: collision with root package name */
    public final o f378071e;

    public g(LinkedList linkedList, int i16) {
        l lVar = new l();
        lVar.f66574a = new h76();
        lVar.f66575b = new i76();
        lVar.f66576c = "/cgi-bin/micromsg-bin/talkstatreport";
        lVar.f66577d = r41.g.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f378071e = oVarA;
        h76 h76Var = (h76) oVarA.f66620a.f66594a;
        h76Var.f400598d = linkedList.size();
        h76Var.f400599e = linkedList;
        h76Var.f400600f = i16;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f378070d = u0Var;
        return dispatch(sVar, this.f378071e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return r41.g.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        if (i17 == 0 && i18 == 0) {
            this.f378070d.onSceneEnd(i17, i18, str, this);
        } else {
            this.f378070d.onSceneEnd(i17, i18, str, this);
        }
    }
}
