package q91;

import com.tencent.mm.autogen.mmdata.rpt.MiniGameNativePageBehavStatStruct;
import java.net.URLEncoder;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class a {
    public a(i iVar) {
    }

    public final void a(String appId, long j16, long j17, long j18, long j19, String reportData) throws JSONException {
        o.g(appId, "appId");
        o.g(reportData, "reportData");
        MiniGameNativePageBehavStatStruct miniGameNativePageBehavStatStruct = new MiniGameNativePageBehavStatStruct();
        miniGameNativePageBehavStatStruct.f56314d = miniGameNativePageBehavStatStruct.b("AppId", appId, true);
        miniGameNativePageBehavStatStruct.f56315e = j16;
        miniGameNativePageBehavStatStruct.f56316f = j17;
        miniGameNativePageBehavStatStruct.f56317g = 101L;
        miniGameNativePageBehavStatStruct.f56318h = 101100L;
        miniGameNativePageBehavStatStruct.f56319i = 1L;
        miniGameNativePageBehavStatStruct.f56320j = j18;
        miniGameNativePageBehavStatStruct.f56321k = j19;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("report_data", reportData);
        miniGameNativePageBehavStatStruct.f56323m = miniGameNativePageBehavStatStruct.b("ExternInfo", URLEncoder.encode(jSONObject.toString()), true);
        miniGameNativePageBehavStatStruct.k();
    }
}
