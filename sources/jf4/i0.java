package jf4;

import java.util.HashMap;
import org.json.JSONObject;
import rf4.z0;

/* loaded from: classes10.dex */
public class i0 extends com.tencent.mm.wallet_core.tenpay.model.o {

    /* renamed from: d, reason: collision with root package name */
    public String f279695d;

    public i0(z0 z0Var, String str) {
        HashMap map = new HashMap();
        map.put("verify_code", z0Var.f345195c);
        map.put("token", z0Var.f345196d);
        map.put("passwd", z0Var.f345194b);
        map.put("relation_key", str);
        setRequestData(map);
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getFuncId() {
        return 1604;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getTenpayCgicmd() {
        return 124;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public String getUri() {
        return "/cgi-bin/mmpay-bin/tenpay/webankverifysms";
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        if (jSONObject == null || i16 != 0) {
            return;
        }
        jSONObject.optString("token_type");
        this.f279695d = jSONObject.optString("usertoken");
    }
}
