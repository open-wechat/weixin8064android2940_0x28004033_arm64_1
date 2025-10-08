package jf4;

import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class y extends com.tencent.mm.wallet_core.tenpay.model.o {

    /* renamed from: d */
    public String f279758d;

    /* renamed from: e */
    public int f279759e;

    /* renamed from: f */
    public String f279760f;

    /* renamed from: g */
    public String f279761g;

    public y(String str, int i16, String str2) {
        HashMap map = new HashMap();
        map.put("token", str);
        map.put("use_touch", "" + i16);
        setRequestData(map);
        HashMap map2 = new HashMap();
        map2.put("soter_req", str2);
        setWXRequestData(map2);
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getFuncId() {
        return 1515;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getTenpayCgicmd() {
        return 100;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public String getUri() {
        return "/cgi-bin/mmpay-bin/tenpay/getusertoken";
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        this.f279758d = jSONObject.optString("usertoken");
        this.f279759e = jSONObject.optInt("is_free_sms");
        this.f279760f = jSONObject.optString("mobile_no");
        this.f279761g = jSONObject.optString("relation_key");
    }

    public y(String str, String str2) {
        HashMap map = new HashMap();
        map.put("passwd", str);
        map.put("token", str2);
        setRequestData(map);
        setWXRequestData(new HashMap<>());
    }

    public y(String str, String str2, boolean z16) {
        HashMap map = new HashMap();
        map.put("passwd", str);
        map.put("token", str2);
        map.put("resend", z16 ? "1" : "0");
        setRequestData(map);
        setWXRequestData(new HashMap<>());
    }
}
