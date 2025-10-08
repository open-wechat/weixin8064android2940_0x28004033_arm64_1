package nd3;

import android.text.TextUtils;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class i extends com.tencent.mm.wallet_core.tenpay.model.o {

    /* renamed from: d, reason: collision with root package name */
    public String f310298d = "0";

    /* renamed from: e, reason: collision with root package name */
    public final String f310299e;

    public i(Bankcard bankcard, String str, String str2, int i16, String str3) {
        this.f310299e = "";
        HashMap map = new HashMap();
        map.put("passwd", str);
        map.put("oper", str2);
        if (str2.equals("changeto")) {
            if (TextUtils.isEmpty(str3)) {
                map.put("verify_code", "");
            } else {
                map.put("verify_code", str3);
            }
            map.put("chg_fee", "" + i16);
            map.put("bind_serialno", bankcard.field_bindSerial);
            map.put("bank_type", bankcard.field_bankcardType);
            map.put("card_tail", bankcard.field_bankcardTail);
        }
        this.f310299e = bankcard.field_mobile;
        setRequestData(map);
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getTenpayCgicmd() {
        return 50;
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        if (jSONObject != null) {
            this.f310298d = jSONObject.optString("verify_flag");
            jSONObject.optString("limit_fee");
        }
    }
}
