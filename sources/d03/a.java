package d03;

import com.tencent.mm.autogen.events.JsSdkCgiReportEvent;
import com.tencent.mm.plugin.lite.api.p;
import com.tencent.mm.sdk.platformtools.m2;
import dl.yh;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import org.json.JSONObject;
import wk5.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Ld03/a;", "Lcom/tencent/mm/plugin/lite/api/p;", "<init>", "()V", "luggage-lite-app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class a extends p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) {
        if (jSONObject == null) {
            return;
        }
        try {
            int iOptInt = jSONObject.optInt("businessId");
            boolean z17 = true;
            if (jSONObject.optInt("isBatchReport") != 1) {
                z17 = false;
            }
            String strOptString = jSONObject.optString("infoList", "");
            o.d(strOptString);
            if (n0.K(strOptString)) {
                m2.s("MicroMsg.LiteAppJsApiSdkReporter", "empty infoList", null);
                return;
            }
            JsSdkCgiReportEvent jsSdkCgiReportEvent = new JsSdkCgiReportEvent();
            yh yhVar = jsSdkCgiReportEvent.f51795g;
            yhVar.f214645a = iOptInt;
            yhVar.f214646b = z17;
            yhVar.f214647c = strOptString;
            jsSdkCgiReportEvent.e();
            m2.j("MicroMsg.LiteAppJsApiSdkReporter", "cur bizId = " + iOptInt + ", isBatchReport = " + z17 + ", info = " + jSONObject, null);
        } catch (Exception e16) {
            m2.e("MicroMsg.LiteAppJsApiSdkReporter", "invoke error " + e16, null);
        }
    }
}
