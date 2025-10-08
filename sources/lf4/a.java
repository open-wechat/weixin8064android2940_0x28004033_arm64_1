package lf4;

import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.s;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.model.f1;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import rf4.v1;

/* loaded from: classes10.dex */
public class a extends x95.a {

    /* renamed from: d */
    public final boolean f298061d;

    public a() {
        this("", true);
    }

    @Override // x95.a
    public int K() {
        return 1;
    }

    public final Bankcard L(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() <= 0) {
            return null;
        }
        Bankcard bankcard = new Bankcard(1);
        bankcard.H2 = jSONObject.optInt("avail_balance") / 100.0d;
        bankcard.J2 = jSONObject.optInt("fetch_balance") / 100.0d;
        bankcard.field_bankcardType = jSONObject.optString("balance_bank_type");
        bankcard.field_bindSerial = jSONObject.optString("balance_bind_serial");
        bankcard.field_forbidWord = jSONObject.optString("balance_forbid_word");
        bankcard.field_desc = a3.f181960a.getString(R.string.kmd);
        bankcard.field_cardType |= 8;
        return bankcard;
    }

    public final ArrayList M(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null && jSONArray.length() > 0) {
            int length = jSONArray.length();
            for (int i16 = 0; i16 < length; i16++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i16);
                jSONObject.put("extra_bind_flag", "NORMAL");
                if (tf4.a.f364288b == null) {
                    tf4.a.f364288b = new tf4.a();
                }
                arrayList.add(tf4.a.f364288b.c(jSONObject));
            }
        }
        return arrayList;
    }

    public final v1 N(JSONObject jSONObject) {
        v1 v1Var = new v1();
        if (jSONObject == null || jSONObject.length() <= 0) {
            return null;
        }
        v1Var.field_is_reg = x8.O(jSONObject.optString("is_reg"), 0);
        v1Var.field_true_name = jSONObject.optString("true_name");
        v1Var.field_main_card_bind_serialno = jSONObject.optString("main_card_bind_serialno");
        v1Var.field_ftf_pay_url = jSONObject.optString("transfer_url");
        ((pb0.a3) n0.c(pb0.a3.class)).Ma().D(v1Var.field_main_card_bind_serialno);
        return v1Var;
    }

    @Override // x95.a, com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        return super.doScene(sVar, u0Var);
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        m2.j("MicroMsg.NetScenePayUQueryBoundBankcard", "hy: payu query bind on gy net end. errCode: %d, errMsg: %s", Integer.valueOf(i16), str);
        if (i16 != 0) {
            return;
        }
        try {
            long jOptLong = jSONObject.optLong("time_stamp");
            if (jOptLong > 0) {
                f1.b("" + jOptLong);
            } else {
                m2.s("MicroMsg.NetScenePayUQueryBoundBankcard", "no time_stamp in bindquerynew.", null);
            }
            v1 v1VarN = N(jSONObject.getJSONObject("user_info"));
            v1VarN.field_switchConfig = jSONObject.getJSONObject("switch_info").getInt("switch_bit");
            ((pb0.a3) n0.c(pb0.a3.class)).Ma().C(v1VarN, M(jSONObject.optJSONArray("Array")), null, L(jSONObject.optJSONObject("balance_info")), null, null, null, null, 0, 0, null);
        } catch (Exception e16) {
            m2.n("MicroMsg.NetScenePayUQueryBoundBankcard", e16, "", new Object[0]);
        }
        if (!this.f298061d || ((pb0.a3) n0.c(pb0.a3.class)).Ma().w()) {
            return;
        }
        this.callback.onSceneEnd(1000, -100869, "", this);
        this.isChildConsume = true;
    }

    public a(String str, boolean z16) {
        HashMap map = new HashMap();
        map.put("req_key", str);
        setRequestData(map);
        this.f298061d = z16;
    }
}
