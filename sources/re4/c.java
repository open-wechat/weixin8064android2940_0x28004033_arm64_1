package re4;

import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.s;
import com.tencent.mm.plugin.wallet_core.model.Authen;
import com.tencent.mm.plugin.wallet_core.model.Orders;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class c extends b {
    public c(Authen authen, Orders orders, boolean z16) {
        super(authen, orders, false);
    }

    @Override // re4.b
    public void M(Map map) {
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o, com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        return super.doScene(sVar, u0Var);
    }

    @Override // re4.b, com.tencent.mm.wallet_core.tenpay.model.o
    public int getFuncId() {
        return 1600;
    }

    @Override // re4.b, com.tencent.mm.wallet_core.tenpay.model.o
    public int getTenpayCgicmd() {
        return 120;
    }

    @Override // re4.b, com.tencent.mm.wallet_core.tenpay.model.o
    public String getUri() {
        return "/cgi-bin/mmpay-bin/tenpay/banpaybindauthen";
    }

    @Override // re4.b, com.tencent.mm.wallet_core.tenpay.model.p, com.tencent.mm.wallet_core.tenpay.model.r, com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        super.onGYNetEnd(i16, str, jSONObject);
    }
}
