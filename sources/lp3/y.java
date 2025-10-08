package lp3;

import com.tencent.mm.modelbase.n1;
import java.util.LinkedList;
import java.util.Map;
import wq4.bz2;
import wq4.cz2;
import wq4.dz2;

/* loaded from: classes4.dex */
public class y extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f299188d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f299189e;

    /* renamed from: f */
    public final String f299190f;

    public y(int i16, String str, Map map) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new bz2();
        lVar.f66575b = new cz2();
        lVar.f66576c = "/cgi-bin/micromsg-bin/generalset";
        lVar.f66577d = 177;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f299189e = oVarA;
        this.f299190f = str;
        bz2 bz2Var = (bz2) oVarA.f66620a.f66594a;
        bz2Var.f395997d = i16;
        bz2Var.f395998e = str;
        if (map != null) {
            bz2Var.f395999f = map.size();
            bz2Var.f396000g = new LinkedList();
            for (Integer num : map.keySet()) {
                dz2 dz2Var = new dz2();
                dz2Var.f397784d = num.intValue();
                dz2Var.f397785e = (String) map.get(num);
                bz2Var.f396000g.add(dz2Var);
            }
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f299188d = u0Var;
        return dispatch(sVar, this.f299189e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 177;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        this.f299188d.onSceneEnd(i17, i18, str, this);
    }
}
