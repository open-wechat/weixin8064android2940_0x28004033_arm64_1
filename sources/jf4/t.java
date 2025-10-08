package jf4;

import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.plugin.wallet_core.model.Orders;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class t extends com.tencent.mm.wallet_core.tenpay.model.o {

    /* renamed from: d, reason: collision with root package name */
    public final Orders.Promotions f279749d;

    /* renamed from: e, reason: collision with root package name */
    public String f279750e;

    /* renamed from: f, reason: collision with root package name */
    public String f279751f;

    /* renamed from: g, reason: collision with root package name */
    public String f279752g;

    public t(Orders.Promotions promotions, String str, String str2, long j16) {
        this.f279749d = promotions;
        HashMap map = new HashMap();
        map.put(ConstantsAPI.WXWebPage.KEY_ACTIVITY_ID, promotions.f169749o + "");
        map.put("award_id", promotions.f169751q + "");
        map.put("send_record_id", promotions.f169752r + "");
        map.put("user_record_id", promotions.f169753s + "");
        map.put("req_key", str);
        map.put(oa.b.TRANSACTION_ID, str2);
        map.put("activity_mch_id", j16 + "");
        setRequestData(map);
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getFuncId() {
        return 1589;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getTenpayCgicmd() {
        return 1589;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public String getUri() {
        return "/cgi-bin/mmpay-bin/tenpay/sendpayaward";
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        m2.j(com.tencent.mm.wallet_core.tenpay.model.o.TAG, "onGYNetEnd, errCode: %s, errMsg: %s, json: %s", Integer.valueOf(i16), str, jSONObject);
        if (jSONObject == null || i16 != 0) {
            return;
        }
        this.f279750e = jSONObject.optString("result_code");
        this.f279751f = jSONObject.optString("result_msg");
        this.f279752g = jSONObject.optString("alert_wording");
    }
}
