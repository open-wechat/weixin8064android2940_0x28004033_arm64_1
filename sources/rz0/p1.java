package rz0;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.wxmm.v2helper;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.en5;
import wq4.fn5;
import wq4.oh5;

/* loaded from: classes4.dex */
public class p1 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f350997d;

    /* renamed from: e */
    public com.tencent.mm.modelbase.u0 f350998e = null;

    public p1(String str, List list) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new en5();
        lVar.f66575b = new fn5();
        lVar.f66576c = "/cgi-bin/micromsg-bin/sendsmstomfriend";
        lVar.f66577d = v2helper.EMethodSetSendToNetworkOn;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f350997d = oVarA;
        en5 en5Var = (en5) oVarA.f66620a.f66594a;
        en5Var.f398331d = str;
        en5Var.f398333f = new LinkedList();
        en5Var.f398332e = list != null ? list.size() : 0;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                if (!x8.K0(str2)) {
                    LinkedList linkedList = en5Var.f398333f;
                    oh5 oh5Var = new oh5();
                    oh5Var.f406577d = str2;
                    oh5Var.f406578e = true;
                    linkedList.add(oh5Var);
                }
            }
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f350998e = u0Var;
        return dispatch(sVar, this.f350997d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return v2helper.EMethodSetSendToNetworkOn;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        this.f350998e.onSceneEnd(i17, i18, str, this);
    }
}
