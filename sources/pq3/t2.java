package pq3;

import com.tencent.mm.autogen.events.PostSnsTagMemberOptionEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.x8;
import dl.qo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public class t2 extends com.tencent.mm.sdk.event.n {
    public t2() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.PostSnsTagMemberOptionListener");
        PostSnsTagMemberOptionEvent postSnsTagMemberOptionEvent = (PostSnsTagMemberOptionEvent) iEvent;
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.PostSnsTagMemberOptionListener");
        boolean z16 = false;
        if (!rg0.j1.a()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.PostSnsTagMemberOptionListener", "PostSnsTagMemberOptionEvent arrived before account was ready, ignore it.", null);
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.PostSnsTagMemberOptionListener");
        } else if (postSnsTagMemberOptionEvent instanceof PostSnsTagMemberOptionEvent) {
            qo qoVar = postSnsTagMemberOptionEvent.f51969g;
            List list = qoVar.f213939e;
            if (list == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.PostSnsTagMemberOptionListener", "event.data.list is null!", null);
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.PostSnsTagMemberOptionListener");
            } else {
                boolean z17 = qoVar.f213938d;
                if (z17) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PostSnsTagMemberOptionListener", "tag list is local %s", Boolean.valueOf(z17));
                    com.tencent.mm.plugin.sns.storage.l2 l2VarO0 = com.tencent.mm.plugin.sns.model.l4.Mc().O0(qoVar.f213936b);
                    l2VarO0.field_tagId = qoVar.f213936b;
                    ArrayList arrayList = new ArrayList();
                    if (!x8.K0(l2VarO0.field_memberList)) {
                        arrayList.addAll(x8.P1(l2VarO0.field_memberList.split(",")));
                    }
                    Iterator it = qoVar.f213939e.iterator();
                    while (it.hasNext()) {
                        arrayList.add((String) it.next());
                    }
                    StringBuffer stringBuffer = new StringBuffer();
                    Iterator it5 = arrayList.iterator();
                    while (it5.hasNext()) {
                        String str = (String) it5.next();
                        if (!x8.K0(str)) {
                            stringBuffer.append(str + ",");
                        }
                    }
                    l2VarO0.field_memberList = stringBuffer.toString();
                    com.tencent.mm.plugin.sns.model.l4.Mc().g1(l2VarO0);
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.PostSnsTagMemberOptionListener");
                } else {
                    com.tencent.mm.plugin.sns.model.e3 e3Var = new com.tencent.mm.plugin.sns.model.e3(qoVar.f213935a, qoVar.f213936b, "", list.size(), qoVar.f213939e, qoVar.f213937c);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PostSnsTagMemberOptionListener", "opCode " + qoVar.f213935a + " memberList " + qoVar.f213939e.size() + " scene " + qoVar.f213937c, null);
                    rg0.j1.n().f345592b.g(e3Var);
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.PostSnsTagMemberOptionListener");
                }
                z16 = true;
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.f("MicroMsg.PostSnsTagMemberOptionListener", "mismatched event", null);
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.PostSnsTagMemberOptionListener");
        }
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.PostSnsTagMemberOptionListener");
        return z16;
    }
}
