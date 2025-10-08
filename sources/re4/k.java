package re4;

import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.s;
import com.tencent.mm.plugin.report.service.g0;
import java.util.Map;
import org.json.JSONObject;
import v61.o;

/* loaded from: classes10.dex */
public class k extends c {
    @Override // re4.c, re4.b
    public void M(Map map) {
        map.put("busi_scene", this.B.f169526g);
    }

    @Override // re4.c, com.tencent.mm.wallet_core.tenpay.model.o, com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        g0.INSTANCE.idkeyStat(663L, 24L, 1L, false);
        return super.doScene(sVar, u0Var);
    }

    @Override // re4.c, re4.b, com.tencent.mm.wallet_core.tenpay.model.o
    public int getFuncId() {
        return o.CTRL_INDEX;
    }

    @Override // re4.c, re4.b, com.tencent.mm.wallet_core.tenpay.model.o
    public String getUri() {
        return "/cgi-bin/mmpay-bin/tenpay/snslqtpaybindauthen";
    }

    @Override // re4.c, re4.b, com.tencent.mm.wallet_core.tenpay.model.p, com.tencent.mm.wallet_core.tenpay.model.r, com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        super.onGYNetEnd(i16, str, jSONObject);
        if (i16 != 0) {
            g0.INSTANCE.idkeyStat(663L, 25L, 1L, false);
        }
    }
}
