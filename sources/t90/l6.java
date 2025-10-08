package t90;

import com.tencent.mm.autogen.events.TranslateMessageResultEvent;
import com.tencent.mm.plugin.sns.model.q6;
import com.tencent.mm.plugin.sns.model.s6;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.x8;
import dl.hz;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes4.dex */
public class l6 extends com.tencent.mm.sdk.event.n {
    public l6() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        q6 q6Var;
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.feature.sns.listener.TranslateMessageResultEventListener");
        TranslateMessageResultEvent translateMessageResultEvent = (TranslateMessageResultEvent) iEvent;
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.feature.sns.listener.TranslateMessageResultEventListener");
        if (translateMessageResultEvent instanceof TranslateMessageResultEvent) {
            hz hzVar = translateMessageResultEvent.f52244g;
            String str = hzVar.f213101d;
            int i16 = hzVar.f213102e;
            HashMap map = s6.f154919a;
            SnsMethodCalculate.markStartTimeMs("getTranslateInfo", "com.tencent.mm.plugin.sns.model.SnsTranslateManager");
            Iterator it = s6.f154920b.iterator();
            while (true) {
                if (!it.hasNext()) {
                    SnsMethodCalculate.markEndTimeMs("getTranslateInfo", "com.tencent.mm.plugin.sns.model.SnsTranslateManager");
                    q6Var = null;
                    break;
                }
                q6Var = (q6) it.next();
                if (q6Var.f154856d == i16 && !x8.K0(str) && !x8.K0(q6Var.f154853a) && str.equals(q6Var.f154853a)) {
                    SnsMethodCalculate.markEndTimeMs("getTranslateInfo", "com.tencent.mm.plugin.sns.model.SnsTranslateManager");
                    break;
                }
            }
            if (q6Var != null) {
                hz hzVar2 = translateMessageResultEvent.f52244g;
                q6Var.f154854b = hzVar2.f213100c;
                q6Var.f154855c = hzVar2.f213104g;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TranslateMessageResultEventListener", "finish translate, id:%s, type: %d, success: %b", q6Var.f154853a, Integer.valueOf(i16), Boolean.valueOf(!x8.K0(r4)));
                int i17 = i16 != 2 ? i16 != 3 ? -1 : 2 : 1;
                if (i17 != -1) {
                    s6.i(str, i17, q6Var.f154854b, q6Var.f154855c);
                    s6.f154920b.remove(q6Var);
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.TranslateMessageResultEventListener");
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.TranslateMessageResultEventListener");
        return false;
    }
}
