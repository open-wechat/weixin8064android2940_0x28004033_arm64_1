package pq3;

import com.tencent.mm.autogen.events.UpdateSnsTagListEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;
import dl.d00;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.px5;

/* loaded from: classes4.dex */
public class d5 extends com.tencent.mm.sdk.event.n {
    public d5() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.UpdateSnsTagListListener");
        UpdateSnsTagListEvent updateSnsTagListEvent = (UpdateSnsTagListEvent) iEvent;
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.UpdateSnsTagListListener");
        z = false;
        boolean z16 = false;
        if (!rg0.j1.a()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.UpdateSnsTagListListener", "UpdateSnsTagListEvent arrived before account was ready, ignore it.", null);
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.UpdateSnsTagListListener");
        } else if (updateSnsTagListEvent instanceof UpdateSnsTagListEvent) {
            com.tencent.mm.modelbase.n1 n1Var = updateSnsTagListEvent.f52265g.f212456a;
            if (n1Var instanceof com.tencent.mm.plugin.sns.model.d3) {
                com.tencent.mm.plugin.sns.model.d3 d3Var = (com.tencent.mm.plugin.sns.model.d3) n1Var;
                d3Var.getClass();
                SnsMethodCalculate.markStartTimeMs("getState", "com.tencent.mm.plugin.sns.model.NetSceneSnsTagList");
                int i16 = d3Var.f154358i;
                SnsMethodCalculate.markEndTimeMs("getState", "com.tencent.mm.plugin.sns.model.NetSceneSnsTagList");
                SnsMethodCalculate.markStartTimeMs("getTagList", "com.tencent.mm.plugin.sns.model.NetSceneSnsTagList");
                LinkedList linkedList = d3Var.f154357h;
                SnsMethodCalculate.markEndTimeMs("getTagList", "com.tencent.mm.plugin.sns.model.NetSceneSnsTagList");
                d00 d00Var = updateSnsTagListEvent.f52266h;
                d00Var.f212533a = i16;
                if (i16 == 2) {
                    if (linkedList != null && linkedList.size() > 0) {
                        com.tencent.mm.plugin.sns.model.l4.Mc().x0(7L);
                    }
                    if (linkedList != null) {
                        Iterator it = linkedList.iterator();
                        while (it.hasNext()) {
                            px5 px5Var = (px5) it.next();
                            if (px5Var.f407745d == 7) {
                                com.tencent.mm.plugin.sns.storage.l2 l2Var = new com.tencent.mm.plugin.sns.storage.l2();
                                d3Var.L(l2Var, px5Var);
                                com.tencent.mm.plugin.sns.model.l4.Mc().g1(l2Var);
                            }
                        }
                    }
                }
                if (i16 != 1) {
                    com.tencent.mm.plugin.sns.storage.l2 l2VarO0 = com.tencent.mm.plugin.sns.model.l4.Mc().O0(7L);
                    SnsMethodCalculate.markStartTimeMs("tagInfoToList", "com.tencent.mm.plugin.sns.UpdateSnsTagListListener");
                    LinkedList linkedList2 = new LinkedList();
                    String str = l2VarO0.field_memberList;
                    if (str != null) {
                        for (String str2 : str.split(",")) {
                            linkedList2.add(str2);
                        }
                    }
                    SnsMethodCalculate.markEndTimeMs("tagInfoToList", "com.tencent.mm.plugin.sns.UpdateSnsTagListListener");
                    d00Var.f212534b = linkedList2;
                }
            }
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.UpdateSnsTagListListener");
            z16 = true;
        } else {
            com.tencent.mm.sdk.platformtools.m2.f("MicroMsg.UpdateSnsTagListListener", "mismatched event", null);
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.UpdateSnsTagListListener");
        }
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.UpdateSnsTagListListener");
        return z16;
    }
}
