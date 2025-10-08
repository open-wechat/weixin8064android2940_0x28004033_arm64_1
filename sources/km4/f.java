package km4;

import com.tencent.mm.wallet_core.tenpay.model.o;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class f extends o {
    public f(String str, String str2, String str3) {
        HashMap map = new HashMap();
        map.put("bank_type", str);
        map.put("bind_serial", str2);
        map.put("passwd", str3);
        setRequestData(map);
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getTenpayCgicmd() {
        return 62;
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
    }
}
