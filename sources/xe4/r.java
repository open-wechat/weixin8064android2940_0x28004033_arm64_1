package xe4;

import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
import rf4.z0;

/* loaded from: classes10.dex */
public class r extends com.tencent.mm.wallet_core.tenpay.model.o implements com.tencent.mm.wallet_core.model.t {
    public r(z0 z0Var) {
        HashMap map = new HashMap();
        Map<String, String> map2 = new HashMap<>();
        map.put("flag", z0Var.f345193a);
        map.put("passwd", z0Var.f345194b);
        map.put("rpasswd", z0Var.f345194b);
        map.put("verify_code", z0Var.f345195c);
        map.put("token", z0Var.f345196d);
        setPayInfo(z0Var.f345206n, map, map2);
        setRequestData(map);
        setWXRequestData(map2);
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getFuncId() {
        return 478;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getTenpayCgicmd() {
        return 20;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public String getUri() {
        return "/cgi-bin/mmpay-bin/tenpay/resetpwd";
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
    }
}
