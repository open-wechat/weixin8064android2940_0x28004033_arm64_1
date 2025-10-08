package tf4;

import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.sdk.platformtools.m2;
import ht4.e0;
import java.io.UnsupportedEncodingException;
import org.json.JSONException;
import org.json.JSONObject;
import rf4.i;

/* loaded from: classes10.dex */
public class a extends i {

    /* renamed from: b, reason: collision with root package name */
    public static a f364288b;

    @Override // rf4.i
    public Bankcard c(JSONObject jSONObject) throws JSONException, UnsupportedEncodingException {
        Bankcard bankcardC = super.c(jSONObject);
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("cvv_length", jSONObject.optInt("cvv_length"));
            jSONObject2.put("information", jSONObject.optString("information"));
            jSONObject2.put("verified", jSONObject.optBoolean("verified"));
            jSONObject2.put("card_expiry", jSONObject.optString("card_expiry"));
            jSONObject2.put("is_credit", jSONObject.optString("bank_type").equals("CREDITCARD_PAYU"));
        } catch (JSONException e16) {
            m2.n("MicroMsg.BankcardPayUWrapper", e16, "", new Object[0]);
        }
        bankcardC.field_ext_msg = jSONObject2.toString();
        bankcardC.field_bankcardClientType = 1;
        bankcardC.field_desc = jSONObject.optString("description");
        bankcardC.field_trueName = jSONObject.optString("name_on_card");
        if ("CREDITCARD_PAYU".equals(jSONObject.optString("bank_type"))) {
            int i16 = bankcardC.field_cardType;
            e0 e0Var = Bankcard.f169543t3;
            bankcardC.field_cardType = i16 | 2;
        } else {
            int i17 = bankcardC.field_cardType;
            e0 e0Var2 = Bankcard.f169543t3;
            bankcardC.field_cardType = i17 | 8;
        }
        return bankcardC;
    }
}
