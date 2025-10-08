package bv3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class s0 implements r0 {
    public abstract void a(JSONObject jSONObject);

    public abstract void b(JSONObject jSONObject);

    @Override // bv3.r0
    public String j() {
        JSONObject jSONObject;
        SnsMethodCalculate.markStartTimeMs("getContent", "com.tencent.mm.plugin.sns.ad.utils.SnsAdChannelReporter$StandardAdChannelReportData");
        try {
            SnsMethodCalculate.markStartTimeMs("baseJsonObject", "com.tencent.mm.plugin.sns.ad.utils.SnsAdChannelReporter$StandardAdChannelReportData");
            JSONObject jSONObject2 = null;
            try {
                jSONObject = new JSONObject();
                a(jSONObject);
                SnsMethodCalculate.markEndTimeMs("baseJsonObject", "com.tencent.mm.plugin.sns.ad.utils.SnsAdChannelReporter$StandardAdChannelReportData");
            } catch (Throwable unused) {
                SnsMethodCalculate.markEndTimeMs("baseJsonObject", "com.tencent.mm.plugin.sns.ad.utils.SnsAdChannelReporter$StandardAdChannelReportData");
                jSONObject = null;
            }
            if (jSONObject != null) {
                SnsMethodCalculate.markStartTimeMs("extJsonObject", "com.tencent.mm.plugin.sns.ad.utils.SnsAdChannelReporter$StandardAdChannelReportData");
                try {
                    JSONObject jSONObject3 = new JSONObject();
                    b(jSONObject3);
                    SnsMethodCalculate.markEndTimeMs("extJsonObject", "com.tencent.mm.plugin.sns.ad.utils.SnsAdChannelReporter$StandardAdChannelReportData");
                    jSONObject2 = jSONObject3;
                } catch (Throwable unused2) {
                    SnsMethodCalculate.markEndTimeMs("extJsonObject", "com.tencent.mm.plugin.sns.ad.utils.SnsAdChannelReporter$StandardAdChannelReportData");
                }
                if (jSONObject2 != null) {
                    jSONObject.putOpt("extInfo", jSONObject2);
                }
                String string = jSONObject.toString();
                SnsMethodCalculate.markEndTimeMs("getContent", "com.tencent.mm.plugin.sns.ad.utils.SnsAdChannelReporter$StandardAdChannelReportData");
                return string;
            }
        } catch (Throwable unused3) {
        }
        SnsMethodCalculate.markEndTimeMs("getContent", "com.tencent.mm.plugin.sns.ad.utils.SnsAdChannelReporter$StandardAdChannelReportData");
        return "";
    }
}
