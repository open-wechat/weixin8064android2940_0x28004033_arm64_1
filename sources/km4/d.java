package km4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.tenpay.model.o;
import gl.d4;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class d extends o {

    /* renamed from: d, reason: collision with root package name */
    public k f291531d;

    public d(String str, boolean z16, String str2) {
        HashMap map = new HashMap();
        map.put("bind_serialno", str);
        map.put("bank_type", str2);
        if (z16) {
            map.put("query_method", "1");
        } else {
            map.put("query_method", "0");
        }
        setRequestData(map);
        HashMap map2 = new HashMap();
        map2.put("banktype", str2);
        setWXRequestData(map2);
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getTenpayCgicmd() {
        return 57;
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) throws JSONException {
        if (i16 != 0) {
            return;
        }
        try {
            k kVar = new k();
            this.f291531d = kVar;
            kVar.f291539a = jSONObject.optInt("credit_state");
            this.f291531d.f291540b = jSONObject.optInt("credit_amount") / 100.0d;
            this.f291531d.f291541c = jSONObject.optInt("credit_usable") / 100.0d;
            this.f291531d.f291542d = jSONObject.optInt("bill_amount") / 100.0d;
            k kVar2 = this.f291531d;
            jSONObject.optInt("bill_date");
            kVar2.getClass();
            this.f291531d.f291543e = jSONObject.optInt("repay_amount") / 100.0d;
            k kVar3 = this.f291531d;
            jSONObject.optInt("repay_minimum");
            kVar3.getClass();
            k kVar4 = this.f291531d;
            boolean z16 = true;
            if (jSONObject.optInt("upgrade_amount") != 1) {
                z16 = false;
            }
            kVar4.f291544f = z16;
            k kVar5 = this.f291531d;
            jSONObject.optInt("bill_month");
            kVar5.getClass();
            this.f291531d.f291545g = jSONObject.optString("repay_url");
            this.f291531d.f291546h = jSONObject.optString("repay_lasttime");
            this.f291531d.f291550l = jSONObject.optString("lasttime");
            JSONArray jSONArray = jSONObject.getJSONArray("jump_url_array");
            if (jSONArray != null && jSONArray.length() > 0) {
                int length = jSONArray.length();
                for (int i17 = 0; i17 < length; i17++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i17);
                    String string = jSONObject2.getString("jump_name");
                    if ("account_rights_url".equals(string)) {
                        this.f291531d.f291548j = jSONObject2.getString("jump_url");
                    } else if ("bill_url".equals(string)) {
                        this.f291531d.f291549k = jSONObject2.getString("jump_url");
                    } else if ("card_detail_url".equals(string)) {
                        this.f291531d.f291547i = jSONObject2.getString("jump_url");
                    } else if ("know_more_url".equals(string)) {
                        this.f291531d.f291551m = jSONObject2.getString("jump_url");
                    }
                }
            }
            JSONObject jSONObject3 = jSONObject.getJSONObject("appservice");
            if (jSONObject3 != null) {
                this.f291531d.f291552n = new j();
                jSONObject3.getString("app_telephone");
                j jVar = this.f291531d.f291552n;
                jSONObject3.getString("nickname");
                jVar.getClass();
                this.f291531d.f291552n.f291538a = jSONObject3.getString(d4.COL_USERNAME);
                j jVar2 = this.f291531d.f291552n;
                jSONObject3.getString("jump_url");
                jVar2.getClass();
            }
        } catch (Exception e16) {
            m2.n("Micromsg.NetSceneTenpayCheckPwd", e16, "", new Object[0]);
        }
    }
}
