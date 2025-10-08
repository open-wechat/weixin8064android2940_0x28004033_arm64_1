package ve4;

import com.tencent.mm.plugin.appbrand.jsapi.appdownload.q;
import com.tencent.mm.plugin.wallet_core.model.Orders;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.tenpay.model.p;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;
import rf4.z0;

/* loaded from: classes10.dex */
public class j extends p {

    /* renamed from: x, reason: collision with root package name */
    public Orders f381301x;

    /* renamed from: y, reason: collision with root package name */
    public final int f381302y;

    public j(z0 z0Var, Orders orders) {
        int i16 = -1;
        this.f381302y = -1;
        this.f381301x = orders;
        PayInfo payInfo = z0Var.f345206n;
        if (payInfo != null) {
            this.f381302y = payInfo.f181649e;
            i16 = payInfo.f181651g;
        }
        int i17 = i16;
        ArrayList arrayList = (ArrayList) orders.M;
        L(orders.f169643e, arrayList.size() > 0 ? ((Orders.Commodity) arrayList.get(0)).f169684r : null, this.f381302y, i17, z0Var.f345197e, z0Var.f345198f);
        HashMap map = new HashMap();
        Map<String, String> map2 = new HashMap<>();
        boolean z16 = !x8.K0(z0Var.f345194b);
        m2.j("MicroMsg.NetSceneTenpayVertifyReg", "hy: has pwd: %b", Boolean.valueOf(z16));
        setPayInfo(z0Var.f345206n, map, map2, z16);
        map.put("flag", z0Var.f345193a);
        map.put("passwd", z0Var.f345194b);
        map.put("verify_code", z0Var.f345195c);
        map.put("token", z0Var.f345196d);
        map.put("favorcomposedid", z0Var.f345202j);
        map.put("default_favorcomposedid", z0Var.f345201i);
        setRequestData(map);
        setWXRequestData(map2);
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.p
    public boolean K() {
        int i16 = this.f381302y;
        return i16 == 11 || i16 == 21;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getFuncId() {
        int i16 = this.f381302y;
        if (i16 == 11) {
            return 1684;
        }
        if (i16 == 21) {
            return 1608;
        }
        return q.CTRL_INDEX;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getTenpayCgicmd() {
        return 16;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public String getUri() {
        int i16 = this.f381302y;
        return i16 == 11 ? "/cgi-bin/mmpay-bin/tenpay/saveverifyreg" : i16 == 21 ? "/cgi-bin/mmpay-bin/tenpay/fetchverifyreg" : "/cgi-bin/mmpay-bin/tenpay/verifyreg";
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.p, com.tencent.mm.wallet_core.tenpay.model.r, com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        super.onGYNetEnd(i16, str, jSONObject);
        if (i16 != 0) {
            return;
        }
        jSONObject.optString("bind_serial");
        if ("1".equals(jSONObject.optString("pay_flag"))) {
            setPaySuccess(true);
            Orders orders = this.f381301x;
            Orders.g(jSONObject, orders);
            this.f381301x = orders;
        } else {
            setPaySuccess(false);
        }
        StringBuilder sb6 = new StringBuilder("mPayScene:");
        int i17 = this.f381302y;
        sb6.append(i17);
        m2.j("MicroMsg.NetSceneTenpayVertifyReg", sb6.toString(), null);
        if (i17 == 39) {
            m2.j("MicroMsg.NetSceneTenpayVertifyReg", "it's the sns scene, parse the sns pay data", null);
            com.tencent.mm.plugin.wallet_core.utils.z0.a(jSONObject);
        } else {
            m2.j("MicroMsg.NetSceneTenpayVertifyReg", "it's not the sns scene", null);
        }
        Iterator it = ((ArrayList) com.tencent.mm.wallet_core.a.f("PayProcess")).iterator();
        while (it.hasNext()) {
            ((com.tencent.mm.wallet_core.h) it.next()).f200444c.putInt("key_is_clear_failure", this.f200708w);
        }
    }
}
