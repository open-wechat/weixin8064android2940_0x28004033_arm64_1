package q90;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import org.json.JSONException;

@cv4.b
/* loaded from: classes4.dex */
public class l extends bv4.w implements r90.v3 {
    public void aa(String str, int i16, String str2, int i17) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("doReportQRFailed", "com.tencent.mm.feature.sns.AdQRScanService");
        pw3.a0.q(i16, null, str2, str, i17);
        SnsMethodCalculate.markEndTimeMs("doReportQRFailed", "com.tencent.mm.feature.sns.AdQRScanService");
    }
}
