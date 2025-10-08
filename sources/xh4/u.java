package xh4;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lxh4/u;", "Lcom/tencent/mm/plugin/lite/api/p;", "<init>", "()V", "plugin-websearch_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class u extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        m2.j("MicroMsg.LiteAppJsApiReportSearchStatistics", jSONObject != null ? jSONObject.toString() : null, null);
        if (jSONObject != null) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                ql3.f.INSTANCE.kvStat(jSONObject.optInt("logId", 0), jSONObject.optString("logString", ""));
                jSONObject2.put("ret", 0);
            } catch (Exception unused) {
                jSONObject2.put("ret", -1);
            }
            this.f134947f.d(jSONObject2, false);
        }
    }
}
