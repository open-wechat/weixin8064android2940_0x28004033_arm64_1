package jf4;

import bv4.n0;
import com.tencent.mm.storage.y2;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class h0 extends e0 {
    public m0 D;

    @Override // jf4.e0, com.tencent.mm.wallet_core.tenpay.model.o
    public int getFuncId() {
        return 2750;
    }

    @Override // jf4.e0, com.tencent.mm.wallet_core.tenpay.model.o
    public int getTenpayCgicmd() {
        return 2750;
    }

    @Override // jf4.e0, com.tencent.mm.wallet_core.tenpay.model.o
    public String getUri() {
        return "/cgi-bin/mmpay-bin/tenpay/savebindquery";
    }

    @Override // jf4.e0, com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        super.onGYNetEnd(i16, str, jSONObject);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("save_to_lqt_entry");
        if (jSONObjectOptJSONObject != null) {
            ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) n0.c(qm4.f.class))).aa().j(y2.USERINFO_BALANCE_LQT_OPERATION_STRING_SYNC, jSONObjectOptJSONObject.toString());
            this.D = m0.a(jSONObjectOptJSONObject);
        } else {
            ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) n0.c(qm4.f.class))).aa().j(y2.USERINFO_BALANCE_LQT_OPERATION_STRING_SYNC, "");
            this.D = null;
        }
    }
}
