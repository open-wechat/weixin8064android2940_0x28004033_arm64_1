package eq2;

import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.tenpay.model.o;
import i14.u;
import i14.v;
import java.util.HashMap;
import org.json.JSONObject;
import rg0.j1;

/* loaded from: classes10.dex */
public class d extends o {
    public d(int i16) {
        HashMap map = new HashMap();
        v vVarA = u.a();
        map.put("cpu_id", vVarA.f266270a);
        map.put("uid", vVarA.f266271b);
        if (i16 == 0) {
            cq2.a aVar = (cq2.a) ((fq2.a) j1.s(fq2.a.class));
            i16 = aVar.b() ? 2 : aVar.a() ? 1 : -1;
        }
        map.put("soter_type", "" + i16);
        setRequestData(map);
        m2.j("MicroMsg.NetSceneTenpayCloseTouchPay", "soter_type: %s", Integer.valueOf(i16));
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getFuncId() {
        return 1597;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getTenpayCgicmd() {
        return 116;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public String getUri() {
        return "/cgi-bin/mmpay-bin/tenpay/closetouchpay";
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        if (i16 == 0) {
            ((dq2.o) j1.s(dq2.o.class)).P0(Integer.valueOf(jSONObject != null ? jSONObject.optInt("clear_rsa_key_level", 0) : 0));
        } else {
            m2.e("MicroMsg.NetSceneTenpayCloseTouchPay", "do close fingerprint cgi failed!", null);
        }
    }

    @Override // com.tencent.mm.wallet_core.model.d1, com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        super.onGYNetEnd(i16, i17, i18, str, v0Var, bArr);
        cq2.a aVar = (cq2.a) ((fq2.a) j1.s(fq2.a.class));
        if (aVar.a()) {
            g0.INSTANCE.c(13686, Integer.valueOf(i17), Integer.valueOf(i18));
        } else if (aVar.b()) {
            g0.INSTANCE.c(16994, Integer.valueOf(i17), Integer.valueOf(i18));
        }
        if (i17 == 0 && i18 == 0) {
            aVar.e(false);
            aVar.d(false);
            m2.e("MicroMsg.NetSceneTenpayCloseTouchPay", "hy: do close fingerprint cgi success!", null);
            return;
        }
        m2.e("MicroMsg.NetSceneTenpayCloseTouchPay", "hy: do close fingerprint cgi failed!", null);
    }
}
