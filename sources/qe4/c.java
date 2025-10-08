package qe4;

import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.tenpay.model.o;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import pb0.a3;
import rf4.i;
import rf4.t1;

/* loaded from: classes10.dex */
public class c extends o {

    /* renamed from: d */
    public double f336352d;

    /* renamed from: e */
    public String f336353e;

    /* renamed from: f */
    public String f336354f;

    public c(String str) {
        HashMap map = new HashMap();
        map.put("token", str);
        setRequestData(map);
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getFuncId() {
        return 1603;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getTenpayCgicmd() {
        return 123;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public String getUri() {
        return "/cgi-bin/mmpay-bin/tenpay/webankloanordershow";
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) throws UnsupportedEncodingException {
        JSONObject jSONObject2;
        if (i16 == 0) {
            this.f336353e = jSONObject.optString("fee_type");
            this.f336352d = jSONObject.optDouble("total_fee") / 100.0d;
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("Array");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                this.f336354f = ((JSONObject) jSONArrayOptJSONArray.opt(0)).optString("desc");
            }
            t1 t1VarIa = ((a3) n0.c(a3.class)).Ia();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("bindqueryresp");
            t1VarIa.f345144a.clear();
            if (jSONObjectOptJSONObject == null) {
                m2.e("MicroMsg.WalletRepaymentBankcardMgr", "parse from json error,json is null", null);
                return;
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("Array");
            if (jSONArrayOptJSONArray2 == null || jSONArrayOptJSONArray2.length() <= 0) {
                m2.e("MicroMsg.WalletRepaymentBankcardMgr", "repayment bankcard list is null", null);
            } else {
                for (int i17 = 0; i17 < jSONArrayOptJSONArray2.length(); i17++) {
                    i iVarA = i.a();
                    try {
                        jSONObject2 = (JSONObject) jSONArrayOptJSONArray2.get(i17);
                    } catch (JSONException e16) {
                        m2.n("MicroMsg.WalletRepaymentBankcardMgr", e16, "", new Object[0]);
                        jSONObject2 = null;
                    }
                    if (jSONObject2 != null) {
                        Bankcard bankcardC = iVarA.c(jSONObject2);
                        if (bankcardC.E0()) {
                            bankcardC.field_desc = bankcardC.field_bankName;
                        } else if (bankcardC.F0()) {
                            bankcardC.field_desc = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.kkj, bankcardC.field_bankName, bankcardC.field_bankcardTail);
                        } else if (bankcardC.L0()) {
                            bankcardC.field_desc = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.l28, bankcardC.field_bankName, bankcardC.field_bankcardTail);
                        } else {
                            bankcardC.field_desc = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.kl9, bankcardC.field_bankName, bankcardC.field_bankcardTail);
                        }
                        t1VarIa.f345144a.add(bankcardC);
                    }
                }
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("user_info");
            if (jSONObjectOptJSONObject2 != null) {
                t1VarIa.f345145b = jSONObjectOptJSONObject2.optString("last_card_bind_serialno");
            } else {
                m2.e("MicroMsg.WalletRepaymentBankcardMgr", "user_info is null", null);
            }
        }
    }
}
