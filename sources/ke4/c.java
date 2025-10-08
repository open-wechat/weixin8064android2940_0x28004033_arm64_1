package ke4;

import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.tenpay.model.o;
import gl.d4;
import ht4.e0;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import rf4.i;
import rg0.j1;
import rj.v;

/* loaded from: classes10.dex */
public class c extends o {

    /* renamed from: d */
    public ArrayList f288955d = null;

    /* renamed from: e */
    public String f288956e;

    /* renamed from: f */
    public String f288957f;

    /* renamed from: g */
    public String f288958g;

    /* renamed from: h */
    public final String f288959h;

    public c(String str, PayInfo payInfo) {
        HashMap map = new HashMap();
        Map<String, String> map2 = new HashMap<>();
        setPayInfo(payInfo, map, map2);
        j1.i();
        v vVar = new v(x8.j1((Integer) j1.u().d().l(9, null), 0));
        this.f288959h = str;
        map.put("import_code", str);
        map.put("qqid", "" + vVar.toString());
        setRequestData(map);
        setWXRequestData(map2);
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getTenpayCgicmd() {
        return 37;
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) throws JSONException, UnsupportedEncodingException {
        if (i16 != 0) {
            return;
        }
        this.f288955d = new ArrayList();
        try {
            "1".equals(jSONObject.optString("is_reg", "0"));
            this.f288956e = jSONObject.optString("token", "");
            JSONArray jSONArray = jSONObject.getJSONArray("Array");
            int length = jSONArray.length();
            for (int i17 = 0; i17 < length; i17++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i17);
                Bankcard bankcardC = i.a().c(jSONObject2);
                if (bankcardC != null) {
                    if (2 == jSONObject2.optInt("bank_acc_type", 2)) {
                        int i18 = bankcardC.field_cardType;
                        e0 e0Var = Bankcard.f169543t3;
                        bankcardC.field_cardType = i18 | 2;
                    }
                    bankcardC.field_bankcardTail = jSONObject2.optString("bank_tail");
                    bankcardC.C2 = "************" + bankcardC.field_bankcardTail;
                    bankcardC.field_trueName = jSONObject2.optString("true_name");
                    bankcardC.B2 = jSONObject2.optString("cre_id");
                    bankcardC.Q2 = jSONObject2.optInt("cre_type", -1);
                    bankcardC.R2 = this.f288959h;
                    bankcardC.S2 = 1 == jSONObject2.optInt("samecardexist", 0);
                    if (bankcardC.E0()) {
                        bankcardC.field_desc = bankcardC.field_bankName;
                    } else if (bankcardC.F0()) {
                        bankcardC.field_desc = a3.f181960a.getString(R.string.kkj, bankcardC.field_bankName, bankcardC.field_bankcardTail);
                    } else if (bankcardC.L0()) {
                        bankcardC.field_desc = a3.f181960a.getString(R.string.l28, bankcardC.field_bankName, bankcardC.field_bankcardTail);
                    } else {
                        bankcardC.field_desc = a3.f181960a.getString(R.string.kl9, bankcardC.field_bankName, bankcardC.field_bankcardTail);
                    }
                    JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("bankappservice");
                    if (jSONObjectOptJSONObject != null) {
                        this.f288957f = jSONObjectOptJSONObject.optString(d4.COL_USERNAME);
                        this.f288958g = jSONObjectOptJSONObject.optString("app_recommend_desc");
                    }
                    this.f288955d.add(bankcardC);
                }
            }
            this.f288955d.size();
        } catch (JSONException e16) {
            m2.n("MicroMsg.NetSceneTenpayQueryBindBankcard", e16, "", new Object[0]);
        }
    }
}
