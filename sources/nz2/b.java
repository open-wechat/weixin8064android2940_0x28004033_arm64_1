package nz2;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import wq4.wf;
import wq4.xf;

/* loaded from: classes2.dex */
public class b extends n1 implements l0 {

    /* renamed from: d */
    public final o f315585d;

    /* renamed from: e */
    public u0 f315586e;

    /* renamed from: f */
    public final LinkedList f315587f;

    public b(List list) {
        LinkedList linkedList = new LinkedList();
        this.f315587f = linkedList;
        new ArrayList();
        l lVar = new l();
        lVar.f66574a = new wf();
        lVar.f66575b = new xf();
        lVar.f66576c = "/cgi-bin/micromsg-bin/batchupdatecontactlabelwithseq";
        lVar.f66577d = 5882;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        this.f315585d = lVar.a();
        linkedList.addAll(list);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f315586e = u0Var;
        o oVar = this.f315585d;
        wf wfVar = (wf) oVar.f66620a.f66594a;
        LinkedList linkedList = this.f315587f;
        if (linkedList != null && linkedList.size() > 0) {
            wfVar.f413321d = linkedList;
            return dispatch(sVar, oVar, this);
        }
        m2.e("MicroMsg.Label.NetSceneBatchUpdateContactLabelList", "[doScene] label id list is null.", null);
        u0Var.onSceneEnd(3, -1, "[doScene]empty label is list.", this);
        return 0;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 5882;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        this.f315586e.onSceneEnd(i17, i18, str, this);
    }
}
