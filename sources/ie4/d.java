package ie4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.model.t;
import com.tencent.mm.wallet_core.tenpay.model.ITenpaySave$RetryPayInfo;
import com.tencent.mm.wallet_core.tenpay.model.o;
import com.tencent.mm.wallet_core.ui.r1;
import java.math.RoundingMode;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class d extends o implements com.tencent.mm.wallet_core.tenpay.model.c, t {

    /* renamed from: d, reason: collision with root package name */
    public String f269608d = null;

    /* renamed from: e, reason: collision with root package name */
    public String f269609e;

    /* renamed from: f, reason: collision with root package name */
    public String f269610f;

    /* renamed from: g, reason: collision with root package name */
    public String f269611g;

    /* renamed from: h, reason: collision with root package name */
    public String f269612h;

    /* renamed from: i, reason: collision with root package name */
    public String f269613i;

    /* renamed from: m, reason: collision with root package name */
    public ITenpaySave$RetryPayInfo f269614m;

    public d(double d16, String str, String str2, String str3) {
        HashMap map = new HashMap();
        map.put("total_fee", r1.j0("" + d16, "100", 0, RoundingMode.HALF_UP).toString());
        map.put("fee_type", str);
        map.put("bind_serial", str2);
        map.put("bank_type", str3);
        setRequestData(map);
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getFuncId() {
        return 1502;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getTenpayCgicmd() {
        return 74;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public String getUri() {
        return "/cgi-bin/mmpay-bin/tenpay/genpresave";
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        if (i16 != 0) {
            return;
        }
        this.f269608d = jSONObject.optString("req_key");
        "1".equals(jSONObject.optString("should_alert"));
        jSONObject.optString("alert_msg");
        if (jSONObject.has("real_name_info")) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("real_name_info");
            m2.j("Micromsg.NetSceneTenpayBalanceSave", "get real_name_info %s", jSONObjectOptJSONObject.toString());
            this.f269609e = jSONObjectOptJSONObject.optString("guide_flag");
            this.f269610f = jSONObjectOptJSONObject.optString("guide_wording");
            this.f269611g = jSONObjectOptJSONObject.optString("left_button_wording");
            this.f269612h = jSONObjectOptJSONObject.optString("right_button_wording");
            this.f269613i = jSONObjectOptJSONObject.optString("upload_credit_url");
        }
        ITenpaySave$RetryPayInfo iTenpaySave$RetryPayInfo = new ITenpaySave$RetryPayInfo();
        this.f269614m = iTenpaySave$RetryPayInfo;
        iTenpaySave$RetryPayInfo.a(jSONObject);
    }
}
