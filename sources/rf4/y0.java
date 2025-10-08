package rf4;

import com.tencent.mm.autogen.mmdata.rpt.WCPayUnderAgeActionReportStruct;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class y0 {

    /* renamed from: a, reason: collision with root package name */
    public String f345184a;

    /* renamed from: b, reason: collision with root package name */
    public String f345185b;

    /* renamed from: c, reason: collision with root package name */
    public String f345186c;

    public static void a(int i16) {
        WCPayUnderAgeActionReportStruct wCPayUnderAgeActionReportStruct = new WCPayUnderAgeActionReportStruct();
        wCPayUnderAgeActionReportStruct.f59195d = i16;
        wCPayUnderAgeActionReportStruct.k();
    }

    public static y0 b(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return null;
        }
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject("under_age_dialog");
            if (jSONObject2 == null) {
                return null;
            }
            y0 y0Var = new y0();
            y0Var.f345184a = jSONObject2.optString("wording");
            y0Var.f345185b = jSONObject2.optString("btn_cancel");
            y0Var.f345186c = jSONObject2.optString("btn_confirm");
            return y0Var;
        } catch (Exception e16) {
            m2.e("MicroMsg.UnderAgeDialog", "parseUnderAgeDialogFromJson Exception:%s %s", e16.getClass().getSimpleName(), e16.getMessage());
            return null;
        }
    }
}
