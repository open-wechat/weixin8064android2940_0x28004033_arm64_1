package jf4;

import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.plugin.wallet_core.model.BindCardOrder;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class s extends com.tencent.mm.wallet_core.tenpay.model.o {

    /* renamed from: d */
    public String f279745d;

    /* renamed from: e */
    public String f279746e;

    /* renamed from: f */
    public String f279747f;

    /* renamed from: g */
    public final BindCardOrder f279748g;

    public s(BindCardOrder bindCardOrder, String str, String str2, String str3, String str4, long j16, long j17, String str5, String str6, int i16, int i17) {
        this.f279748g = bindCardOrder;
        HashMap map = new HashMap();
        map.put(ConstantsAPI.WXWebPage.KEY_ACTIVITY_ID, str);
        map.put("award_id", str2);
        map.put("send_record_id", str3);
        map.put("user_record_id", str4);
        map.put("activity_mch_id", j16 + "");
        map.put("activity_type", j17 + "");
        map.put("bank_type", str5 + "");
        map.put("bank_serial", str6 + "");
        map.put("bindbankscene", i16 + "");
        map.put("realname_scene", i17 + "");
        setRequestData(map);
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getFuncId() {
        return 1786;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getTenpayCgicmd() {
        return 1786;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public String getUri() {
        return "/cgi-bin/mmpay-bin/tenpay/sendbindcardaward";
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        if (jSONObject == null || i16 != 0) {
            return;
        }
        this.f279745d = jSONObject.optString("result_code");
        this.f279746e = jSONObject.optString("result_msg");
        this.f279747f = jSONObject.optString("alert_wording");
    }
}
