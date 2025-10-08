package q90;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONException;
import org.json.JSONObject;

@cv4.b
/* loaded from: classes4.dex */
public class f4 extends bv4.w implements r90.d4 {
    public String aa(long j16, String str, String str2) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("getOpenCanvasAdExtraInfo", "com.tencent.mm.feature.sns.OpenSdkAdHelperFeatureService");
        String string = "";
        SnsMethodCalculate.markStartTimeMs("getOpenCanvasAdExtraInfo", "com.tencent.mm.plugin.sns.ad.opensdk.OpenSdkAdHelper");
        try {
            JSONObject jSONObject = new JSONObject();
            boolean z16 = x8.f182599a;
            if (str == null) {
                str = "";
            }
            jSONObject.put("appId", str);
            jSONObject.put("canvasId", j16 == 0 ? "" : String.valueOf(j16));
            if (str2 == null) {
                str2 = "";
            }
            jSONObject.put("uxInfo", str2);
            string = jSONObject.toString();
            SnsMethodCalculate.markEndTimeMs("getOpenCanvasAdExtraInfo", "com.tencent.mm.plugin.sns.ad.opensdk.OpenSdkAdHelper");
        } catch (Exception unused) {
            SnsMethodCalculate.markEndTimeMs("getOpenCanvasAdExtraInfo", "com.tencent.mm.plugin.sns.ad.opensdk.OpenSdkAdHelper");
        }
        SnsMethodCalculate.markEndTimeMs("getOpenCanvasAdExtraInfo", "com.tencent.mm.feature.sns.OpenSdkAdHelperFeatureService");
        return string;
    }

    public void da(String str, int i16) {
        SnsMethodCalculate.markStartTimeMs("reportOpenCanvas", "com.tencent.mm.feature.sns.OpenSdkAdHelperFeatureService");
        pt3.a.d(str, i16);
        SnsMethodCalculate.markEndTimeMs("reportOpenCanvas", "com.tencent.mm.feature.sns.OpenSdkAdHelperFeatureService");
    }
}
