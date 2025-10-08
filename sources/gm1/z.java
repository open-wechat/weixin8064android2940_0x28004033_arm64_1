package gm1;

import android.text.TextUtils;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.card.model.CardInfo;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.pd;
import wq4.qd;

/* loaded from: classes8.dex */
public class z extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f254552d;

    /* renamed from: e */
    public com.tencent.mm.modelbase.u0 f254553e;

    public z(LinkedList linkedList) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new pd();
        lVar.f66575b = new qd();
        lVar.f66576c = "/cgi-bin/micromsg-bin/batchdelcarditem";
        lVar.f66577d = i51.l.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        lVar.f66588o = 2;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f254552d = oVarA;
        ((pd) oVarA.f66620a.f66594a).f407290d = linkedList;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f254553e = u0Var;
        return dispatch(sVar, this.f254552d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return i51.l.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneBatchDelCardItem", "onGYNetEnd, errType = %d, errCode = %d", Integer.valueOf(i17), Integer.valueOf(i18));
        if (i17 == 0 && i18 == 0) {
            LinkedList linkedList = ((qd) this.f254552d.f66621b.f66604a).f408203d;
            Object[] objArr = new Object[1];
            objArr[0] = Integer.valueOf(linkedList == null ? 0 : linkedList.size());
            m2.j("MicroMsg.NetSceneBatchDelCardItem", "onGYNetEnd, resp list count = %d", objArr);
            if (linkedList == null || linkedList.size() == 0) {
                m2.e("MicroMsg.NetSceneBatchDelCardItem", "onGYNetEnd fail, resp list is null", null);
            } else {
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    String str2 = (String) it.next();
                    if (TextUtils.isEmpty(str2)) {
                        m2.e("MicroMsg.NetSceneBatchDelCardItem", "processDelCardItem fail, id is null", null);
                    } else {
                        CardInfo cardInfo = new CardInfo();
                        cardInfo.field_card_id = str2;
                        m2.j("MicroMsg.NetSceneBatchDelCardItem", "processDelCardItem, delRet = %b", Boolean.valueOf(t0.Ka().delete(cardInfo, new String[0])));
                    }
                }
            }
        }
        this.f254553e.onSceneEnd(i17, i18, str, this);
    }
}
