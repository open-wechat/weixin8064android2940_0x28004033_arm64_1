package ue4;

import com.tencent.mm.plugin.wallet_core.model.Orders;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.model.i1;
import com.tencent.mm.wallet_core.tenpay.model.p;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;
import rf4.z0;

/* loaded from: classes10.dex */
public class g extends p {

    /* renamed from: x, reason: collision with root package name */
    public Orders f372596x;

    /* renamed from: y, reason: collision with root package name */
    public final z0 f372597y;

    /* renamed from: z, reason: collision with root package name */
    public final int f372598z;

    public g(z0 z0Var, Orders orders) {
        this.f372598z = -1;
        this.f372596x = orders;
        this.f372597y = z0Var;
        ArrayList arrayList = (ArrayList) orders.M;
        String str = arrayList.size() > 0 ? ((Orders.Commodity) arrayList.get(0)).f169684r : null;
        PayInfo payInfo = z0Var.f345206n;
        if (payInfo == null) {
            m2.e("MicroMsg.NetSceneTenpayPayVertify", "empty payInfo", null);
            return;
        }
        int i16 = payInfo.f181649e;
        this.f372598z = i16;
        L(orders.f169643e, str, i16, payInfo.f181651g, z0Var.f345197e, z0Var.f345198f);
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        map.put("flag", z0Var.f345193a);
        map.put("passwd", z0Var.f345194b);
        boolean z16 = !x8.K0(z0Var.f345194b);
        m2.j("MicroMsg.NetSceneTenpayPayVertify", "hy: has pwd: %b", Boolean.valueOf(z16));
        setPayInfo(z0Var.f345206n, map, map2, z16);
        map.put("verify_type", "" + z0Var.f345203k);
        if (z0Var.f345203k == 0) {
            map.put("verify_code", z0Var.f345195c);
        } else {
            map.put("cre_tail", z0Var.f345204l);
            map.put("cre_type", z0Var.f345205m);
        }
        map.put("token", z0Var.f345196d);
        map.put("bank_type", z0Var.f345197e);
        map.put("bind_serial", z0Var.f345198f);
        map.put("arrive_type", z0Var.f345200h);
        map.put("default_favorcomposedid", z0Var.f345201i);
        map.put("favorcomposedid", z0Var.f345202j);
        M(map);
        if (i1.f200557a) {
            map2.put("uuid_for_bindcard", i1.f200559c);
            map2.put("bindcard_scene", "" + i1.f200558b);
        }
        setRequestData(map);
        setWXRequestData(map2);
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.p
    public boolean K() {
        int i16 = this.f372598z;
        return i16 == 11 || i16 == 21;
    }

    public void M(Map map) {
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getFuncId() {
        int i16 = this.f372598z;
        if (i16 == 11) {
            return 1607;
        }
        return i16 == 21 ? 1606 : 462;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getTenpayCgicmd() {
        return 1;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public String getUri() {
        int i16 = this.f372598z;
        return i16 == 11 ? "/cgi-bin/mmpay-bin/tenpay/saveverify" : i16 == 21 ? "/cgi-bin/mmpay-bin/tenpay/fetchverify" : "/cgi-bin/mmpay-bin/tenpay/verify";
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
            Orders orders = this.f372596x;
            Orders.g(jSONObject, orders);
            this.f372596x = orders;
        } else {
            setPaySuccess(false);
        }
        StringBuilder sb6 = new StringBuilder("mPayScene:");
        int i17 = this.f372598z;
        sb6.append(i17);
        m2.j("MicroMsg.NetSceneTenpayPayVertify", sb6.toString(), null);
        if (i17 == 39) {
            m2.j("MicroMsg.NetSceneTenpayPayVertify", "it's the sns scene, parse the sns pay data", null);
            com.tencent.mm.plugin.wallet_core.utils.z0.a(jSONObject);
        } else {
            m2.j("MicroMsg.NetSceneTenpayPayVertify", "it's not the sns scene", null);
        }
        Iterator it = ((ArrayList) com.tencent.mm.wallet_core.a.f("PayProcess")).iterator();
        while (it.hasNext()) {
            ((com.tencent.mm.wallet_core.h) it.next()).f200444c.putInt("key_is_clear_failure", this.f200708w);
        }
    }
}
