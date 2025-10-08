package qu3;

import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.AdSnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;
import nr3.g3;
import nr3.v5;

/* loaded from: classes4.dex */
public final class n0 {

    /* renamed from: a */
    public static final n0 f340346a = new n0();

    public final void a(String str, Map values, com.tencent.mm.modelbase.p0 addMsgInfo) {
        SnsMethodCalculate.markStartTimeMs("onReceiveMsg", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdPushMsgHandler");
        kotlin.jvm.internal.o.g(values, "values");
        kotlin.jvm.internal.o.g(addMsgInfo, "addMsgInfo");
        int i16 = 0;
        int i17 = 0;
        while (true) {
            StringBuilder sb6 = new StringBuilder(".sysmsg.msgList.msgItem");
            sb6.append(i17 == 0 ? "" : Integer.valueOf(i17));
            String keyPrefix = sb6.toString();
            if (!values.containsKey(keyPrefix)) {
                SnsMethodCalculate.markEndTimeMs("onReceiveMsg", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdPushMsgHandler");
                return;
            }
            i17++;
            int iD1 = x8.D1((String) values.get(keyPrefix + ".actionType"), i16);
            m2.j("MicroMsg.AdPushMsgHandler", "onReceiveMsg, msgType=" + str + ", actionType=" + iD1, null);
            SnsMethodCalculate.markStartTimeMs("dispatchMsg", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdPushMsgHandler");
            kotlin.jvm.internal.o.g(keyPrefix, "keyPrefix");
            if (iD1 == 1) {
                SnsMethodCalculate.markStartTimeMs("handleDelAdMsg", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdPushMsgHandler");
                String strConcat = keyPrefix.concat(".deleteAdInfo");
                String str2 = (String) values.get(strConcat + ".snsId");
                int iD12 = x8.D1((String) values.get(strConcat + ".deleteLevel"), i16);
                if (((str2 == null || str2.length() == 0) ? 1 : i16) != 0) {
                    m2.e("MicroMsg.AdPushMsgHandler", "handleDelAdMsg, snsId is null, deleteLevel=" + iD12, null);
                    SnsMethodCalculate.markEndTimeMs("handleDelAdMsg", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdPushMsgHandler");
                } else {
                    AdSnsInfo adSnsInfoX0 = l4.Ba().x0(pw3.x0.E0(str2));
                    v5 v5VarB = v5.b();
                    if (adSnsInfoX0 == null) {
                        m2.j("MicroMsg.AdPushMsgHandler", "handleDelAdMsg, snsId=" + str2 + ", deleteLevel=" + iD12 + ", delRet=1", null);
                        v5VarB.a("", str2, 6, 1);
                    } else {
                        int iA = g3.a(adSnsInfoX0, 8, iD12, "");
                        m2.j("MicroMsg.AdPushMsgHandler", "handleDelAdMsg, snsId=" + str2 + ", deleteLevel=" + iD12 + ", delRet=" + iA, null);
                        v5VarB.a(adSnsInfoX0.getAdInfo().uxInfo, str2, 6, iA);
                    }
                    v5VarB.c();
                    SnsMethodCalculate.markEndTimeMs("handleDelAdMsg", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdPushMsgHandler");
                }
            }
            SnsMethodCalculate.markEndTimeMs("dispatchMsg", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdPushMsgHandler");
            i16 = 0;
        }
    }
}
