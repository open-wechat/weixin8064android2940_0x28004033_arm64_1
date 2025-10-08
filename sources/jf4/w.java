package jf4;

import com.tencent.mm.plugin.wallet_core.model.BindCardOrder;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.model.i1;
import java.util.HashMap;
import org.json.JSONObject;
import rf4.z0;

/* loaded from: classes10.dex */
public class w extends com.tencent.mm.wallet_core.tenpay.model.o {

    /* renamed from: d */
    public BindCardOrder f279753d;

    /* renamed from: e */
    public String f279754e;

    public w(z0 z0Var) {
        this(z0Var, -1, "");
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getFuncId() {
        return com.tencent.mm.plugin.appbrand.jsapi.sensor.u.CTRL_INDEX;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getTenpayCgicmd() {
        return 13;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public String getUri() {
        return "/cgi-bin/mmpay-bin/tenpay/bindverify";
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        BindCardOrder bindCardOrder = new BindCardOrder();
        this.f279753d = bindCardOrder;
        bindCardOrder.a(jSONObject);
        this.f279754e = jSONObject.optString("action");
    }

    public w(z0 z0Var, int i16, String str) {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        setPayInfo(z0Var.f345206n, map, map2);
        map.put("flag", z0Var.f345193a);
        if ("2".equals(z0Var.f345193a)) {
            map.put("passwd", z0Var.f345194b);
        }
        map.put("verify_code", z0Var.f345195c);
        map.put("token", z0Var.f345196d);
        PayInfo payInfo = z0Var.f345206n;
        if (payInfo != null && !x8.K0(payInfo.f181654m)) {
            map.put("req_key", z0Var.f345206n.f181654m);
        }
        if (i16 >= 0) {
            map.put("realname_scene", i16 + "");
            m2.j(com.tencent.mm.wallet_core.tenpay.model.o.TAG, "realname_scene=%d", Integer.valueOf(i16));
        }
        if (!x8.K0(z0Var.f345197e)) {
            map.put("bank_type", z0Var.f345197e + "");
        }
        if (z0Var.f345193a == "2" && z0Var.f345207o == 1 && !x8.K0(z0Var.f345208p)) {
            map.put("verify_user_token", "1");
            map.put("usertoken", z0Var.f345208p);
        }
        map.put("session_id", str);
        if (i1.f200557a) {
            map2.put("uuid_for_bindcard", i1.f200559c);
            map2.put("bindcard_scene", "" + i1.f200558b);
        }
        setRequestData(map);
        setWXRequestData(map2);
    }
}
