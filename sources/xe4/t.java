package xe4;

import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class t extends com.tencent.mm.wallet_core.tenpay.model.o {
    public t(String str, String str2) {
        HashMap map = new HashMap();
        Map<String, String> map2 = new HashMap<>();
        map.put("resetpwd_token", str2);
        map.put("passwd", str);
        setRequestData(map);
        setWXRequestData(map2);
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getFuncId() {
        return d41.a.CTRL_INDEX;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getTenpayCgicmd() {
        return d41.a.CTRL_INDEX;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public String getUri() {
        return "/cgi-bin/mmpay-bin/tenpay/resetpwdbytoken";
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        jSONObject.toString();
    }
}
