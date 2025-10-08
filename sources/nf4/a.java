package nf4;

import com.tencent.mm.plugin.wallet_core.model.Orders;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.tenpay.model.o;
import eo.r0;
import java.util.ArrayList;
import java.util.HashMap;
import oa.b;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class a extends o {

    /* renamed from: d */
    public final int f310963d;

    /* renamed from: e */
    public Orders f310964e;

    public a(String str, String str2, String str3, String str4, String str5, int i16, String str6, String str7) {
        m2.j("MicroMsg.NetSceneGetPaidOrderDetail", "do NetSceneGetPaidOrderDetail", null);
        this.f310963d = i16;
        HashMap map = new HashMap();
        map.put("appId", x8.K0(str) ? str : r0.a(str));
        map.put("timeStamp", x8.K0(str2) ? str2 : r0.a(str2));
        map.put("nonceStr", x8.K0(str3) ? str3 : r0.a(str3));
        map.put("package", x8.K0(str4) ? str4 : r0.a(str4));
        map.put("reqKey", x8.K0(str5) ? str5 : r0.a(str5));
        map.put("payScene", r0.a(i16 + ""));
        map.put("signType", x8.K0(str6) ? str6 : r0.a(str6));
        map.put("paySign", x8.K0(str7) ? str7 : r0.a(str7));
        setRequestData(map);
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getFuncId() {
        return this.f310963d == 2 ? 2516 : 2570;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getTenpayCgicmd() {
        return this.f310963d == 2 ? 2516 : 2570;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public String getUri() {
        return this.f310963d == 2 ? "/cgi-bin/mmpay-bin/tenpay/offlinegetpaidorderdetail" : "/cgi-bin/mmpay-bin/tenpay/getpaidorderdetail";
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) throws JSONException {
        m2.j("MicroMsg.NetSceneGetPaidOrderDetail", "errCode: " + i16 + " errMsg: " + str, null);
        if (jSONObject == null || !isPayEnd()) {
            return;
        }
        if (this.f310964e == null) {
            this.f310964e = new Orders();
        }
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("payresult");
            for (int i17 = 0; i17 < jSONArray.length(); i17++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i17);
                Orders.Commodity commodity = new Orders.Commodity();
                commodity.f169684r = jSONObject2.getString(b.TRANSACTION_ID);
                commodity.f169676g = jSONObject2.optString("sp_name");
                if (x8.K0(this.f310964e.f169649m)) {
                    this.f310964e.f169649m = jSONObject2.optString("fee_type");
                }
                ((ArrayList) this.f310964e.M).add(commodity);
            }
        } catch (JSONException unused) {
        }
        Orders orders = this.f310964e;
        this.f310964e = orders;
        Orders.g(jSONObject, orders);
        this.f310964e = orders;
    }
}
