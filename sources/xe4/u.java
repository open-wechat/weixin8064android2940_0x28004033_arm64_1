package xe4;

import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
import rf4.z0;

/* loaded from: classes10.dex */
public class u extends com.tencent.mm.wallet_core.tenpay.model.o {
    public u(z0 z0Var) {
        HashMap map = new HashMap();
        Map<String, String> map2 = new HashMap<>();
        map.put("verify_code", z0Var.f345195c);
        map.put("token", z0Var.f345196d);
        setPayInfo(z0Var.f345206n, map, map2);
        setRequestData(map);
        setWXRequestData(map2);
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getFuncId() {
        return 470;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getTenpayCgicmd() {
        return 11;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public String getUri() {
        return "/cgi-bin/mmpay-bin/tenpay/resetpwdverify";
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
    }
}
