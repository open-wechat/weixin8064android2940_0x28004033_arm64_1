package jf4;

import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.wallet_core.model.Orders;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import gl.d4;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class f0 extends com.tencent.mm.wallet_core.tenpay.model.o {

    /* renamed from: d */
    public Orders f279686d;

    public f0(String str) {
        HashMap map = new HashMap();
        map.put("trans_id", str);
        setRequestData(map);
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getTenpayCgicmd() {
        return 3;
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) throws JSONException {
        int iOptInt;
        if (jSONObject != null) {
            try {
                this.f279686d = new Orders();
                Orders.Commodity commodity = new Orders.Commodity();
                commodity.f169673d = jSONObject.getString("buy_uin");
                commodity.f169674e = jSONObject.getString("buy_name");
                commodity.f169675f = jSONObject.optString("sale_uin");
                commodity.f169676g = jSONObject.optString("sale_name");
                commodity.f169684r = jSONObject.getString("trans_id");
                commodity.f169677h = jSONObject.optString("goods_name");
                commodity.f169679m = jSONObject.optDouble("pay_num") / 100.0d;
                commodity.f169681o = jSONObject.getString("trade_state");
                commodity.f169682p = jSONObject.getString("trade_state_name");
                commodity.f169685s = jSONObject.getString("buy_bank_name");
                commodity.f169691y = jSONObject.optString("discount", "");
                commodity.f169683q = jSONObject.optInt("modify_timestamp");
                commodity.f169686t = jSONObject.optString("fee_type");
                commodity.f169687u = jSONObject.optString("appusername");
                commodity.f169689w = jSONObject.optString("app_telephone");
                commodity.f169680n = jSONObject.optDouble("original_total_fee", -1.0d) / 100.0d;
                commodity.f169686t = jSONObject.optString("fee_type", "");
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("subscribe_biz_info");
                if (jSONObjectOptJSONObject != null) {
                    Orders.Promotions promotions = new Orders.Promotions();
                    promotions.f169741d = 0;
                    promotions.f169743f = jSONObjectOptJSONObject.optString("nickname");
                    String strOptString = jSONObjectOptJSONObject.optString(d4.COL_USERNAME);
                    promotions.f169746i = strOptString;
                    commodity.f169688v = strOptString;
                    promotions.f169742e = jSONObjectOptJSONObject.optString("logo_round_url");
                    promotions.f169745h = jSONObjectOptJSONObject.optString("subscribe_biz_url");
                    iOptInt = jSONObjectOptJSONObject.optInt("recommend_level");
                    commodity.f169692z = iOptInt;
                    if (!x8.K0(promotions.f169743f)) {
                        commodity.H.add(promotions);
                    }
                } else {
                    iOptInt = 1;
                }
                JSONArray jSONArray = jSONObject.getJSONArray("activity_info");
                int length = jSONArray.length();
                for (int i17 = 0; i17 < length; i17++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i17);
                    Orders.Promotions promotions2 = new Orders.Promotions();
                    promotions2.f169741d = 1;
                    promotions2.f169742e = jSONObject2.optString("icon");
                    promotions2.f169743f = jSONObject2.optString("wording");
                    promotions2.f169745h = jSONObject2.optString("url");
                    promotions2.f169744g = jSONObject2.optString("btn_text");
                    promotions2.f169748n = jSONObject2.optInt("type");
                    promotions2.f169747m = jSONObject2.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
                    promotions2.f169749o = jSONObject2.optLong(ConstantsAPI.WXWebPage.KEY_ACTIVITY_ID);
                    promotions2.f169750p = jSONObject2.optInt("activity_type", 0);
                    promotions2.f169751q = jSONObject2.optInt("award_id");
                    promotions2.f169752r = jSONObject2.optInt("send_record_id");
                    promotions2.f169753s = jSONObject2.optInt("user_record_id");
                    promotions2.f169755u = jSONObject2.optString("activity_tinyapp_username");
                    promotions2.f169756v = jSONObject2.optString("activity_tinyapp_path");
                    promotions2.f169757w = jSONObject2.optLong("activity_mch_id");
                    promotions2.f169758x = jSONObject2.optInt("activity_tinyapp_version");
                    promotions2.f169759y = jSONObject2.optString("get_award_params");
                    promotions2.f169760z = jSONObject2.optString("query_award_status_params");
                    Orders.d(promotions2, jSONObject2.optJSONObject("exposure_info"));
                    commodity.H.add(promotions2);
                }
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("discount_array");
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                    int length2 = jSONArrayOptJSONArray.length();
                    commodity.A = new ArrayList();
                    for (int i18 = 0; i18 < length2; i18++) {
                        JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i18);
                        Orders.DiscountInfo discountInfo = new Orders.DiscountInfo();
                        discountInfo.f169710d = jSONObjectOptJSONObject2.optDouble("payment_amount");
                        discountInfo.f169711e = jSONObjectOptJSONObject2.optString("favor_desc");
                        commodity.A.add(discountInfo);
                    }
                }
                commodity.B = jSONObject.optString("rateinfo");
                jSONObject.optString("discount_rateinfo");
                commodity.C = jSONObject.optString("original_feeinfo");
                this.f279686d.M = new ArrayList();
                this.f279686d.M.add(commodity);
                this.f279686d.C = jSONObject.optString("trade_state_name");
                this.f279686d.A = iOptInt;
            } catch (JSONException e16) {
                m2.n("MicroMsg.NetSceneTenpayQueryOrderInfo", e16, "", new Object[0]);
            } catch (Exception e17) {
                m2.n("MicroMsg.NetSceneTenpayQueryOrderInfo", e17, "", new Object[0]);
            }
        }
    }

    public f0(String str, int i16) {
        HashMap map = new HashMap();
        map.put("trans_id", str);
        map.put("pay_type", "" + i16);
        setRequestData(map);
    }
}
