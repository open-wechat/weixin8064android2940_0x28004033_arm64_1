package qu3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import r53.b4;

/* loaded from: classes.dex */
public final class q0 implements b4 {
    @Override // r53.b4
    public void Y(String str, Map values, com.tencent.mm.modelbase.p0 addMsgInfo) {
        SnsMethodCalculate.markStartTimeMs("onNewXmlReceived", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdTimelinePushMsgReceiver");
        kotlin.jvm.internal.o.g(values, "values");
        kotlin.jvm.internal.o.g(addMsgInfo, "addMsgInfo");
        try {
            if ("TimelineAdPushMsg".equals(str)) {
                n0.f340346a.a(str, values, addMsgInfo);
            }
        } catch (Throwable th6) {
            m2.e("MicroMsg.AdPushMsgHandler", "onReceiveMsg exp=" + th6, null);
        }
        SnsMethodCalculate.markEndTimeMs("onNewXmlReceived", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdTimelinePushMsgReceiver");
    }
}
