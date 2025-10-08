package ud3;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class k extends com.tencent.mm.wallet_core.tenpay.model.o {

    /* renamed from: d */
    public List f372429d = null;

    /* renamed from: e */
    public List f372430e = null;

    /* renamed from: f */
    public int f372431f;

    /* renamed from: g */
    public String f372432g;

    public k(int i16, int i17, String str) {
        HashMap map = new HashMap();
        map.put("Limit", i16 + "");
        map.put("Offset", i17 + "");
        map.put("Extbuf", str);
        setRequestData(map);
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getTenpayCgicmd() {
        return 105;
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) throws JSONException {
        this.f372429d = new LinkedList();
        try {
            this.f372431f = jSONObject.getInt("TotalNum");
            jSONObject.getInt("RecNum");
            this.f372432g = jSONObject.optString("Extbuf");
            JSONArray jSONArray = jSONObject.getJSONArray("UserRollList");
            if (jSONArray != null) {
                for (int i17 = 0; i17 < jSONArray.length(); i17++) {
                    o oVar = new o();
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i17);
                    oVar.f372446o = jSONObject2.optInt("PayType");
                    oVar.f372438d = jSONObject2.optString("Transid");
                    oVar.f372439e = jSONObject2.optDouble("TotalFee");
                    oVar.f372440f = jSONObject2.optString("GoodsName");
                    oVar.f372441g = jSONObject2.optInt("CreateTime");
                    oVar.f372443i = jSONObject2.optInt("ModifyTime");
                    oVar.f372444m = jSONObject2.optString("FeeType");
                    oVar.f372450s = jSONObject2.optString("AppThumbUrl");
                    oVar.f372442h = jSONObject2.optString("TradeStateName");
                    oVar.f372455x = jSONObject2.optString("StatusColor");
                    oVar.f372456y = jSONObject2.optString("FeeColor");
                    oVar.f372457z = jSONObject2.optDouble("ActualPayFee");
                    oVar.A = jSONObject2.optString("BillId");
                    this.f372429d.add(oVar);
                }
            }
            this.f372430e = new LinkedList();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("month_info");
            if (jSONArrayOptJSONArray != null) {
                for (int i18 = 0; i18 < jSONArrayOptJSONArray.length(); i18++) {
                    JSONObject jSONObject3 = jSONArrayOptJSONArray.getJSONObject(i18);
                    j jVar = new j();
                    jVar.f372426d = jSONObject3.optInt("year");
                    jVar.f372427e = jSONObject3.optInt("month");
                    jVar.f372428f = jSONObject3.optString("feetext");
                    this.f372430e.add(jVar);
                }
            }
        } catch (JSONException e16) {
            m2.e("MicroMsg.NetScenePatchQueryUserRoll", "Parse Json exp:" + e16.getLocalizedMessage(), null);
        }
    }
}
