package km4;

import com.tencent.mm.wallet_core.tenpay.model.o;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class g extends o {

    /* renamed from: d, reason: collision with root package name */
    public String f291535d = null;

    public g(String str, String str2, String str3, String str4, String str5) {
        HashMap map = new HashMap();
        map.put("verify_code", str);
        map.put("session_key", str2);
        map.put("passwd", str3);
        map.put("bind_serialno", str4);
        map.put("bank_type", str5);
        setRequestData(map);
        HashMap map2 = new HashMap();
        map2.put("banktype", str5);
        setWXRequestData(map2);
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getTenpayCgicmd() {
        return 65;
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        if (i16 != 0) {
            return;
        }
        this.f291535d = jSONObject.optString("app_username");
    }
}
