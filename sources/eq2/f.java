package eq2;

import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.tenpay.model.o;
import cq2.m0;
import java.net.URLEncoder;
import java.util.HashMap;
import org.json.JSONObject;
import vn.w0;

/* loaded from: classes10.dex */
public class f extends o {
    public f(String str, String str2, String str3, int i16) {
        HashMap map = new HashMap();
        map.put("encrypted_open_info", URLEncoder.encode(str));
        map.put("encrypted_rsa_sign", URLEncoder.encode(str2));
        map.put("passwd", str3);
        setRequestData(map);
        HashMap map2 = new HashMap();
        map2.put("device_type", w0.m());
        map2.put("open_scene", "" + i16);
        setWXRequestData(map2);
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getFuncId() {
        return 1599;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getTenpayCgicmd() {
        return 119;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public String getUri() {
        return "/cgi-bin/mmpay-bin/tenpay/androidopentouch";
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
    }

    @Override // com.tencent.mm.wallet_core.model.d1, com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        super.onGYNetEnd(i16, i17, i18, str, v0Var, bArr);
        if (i17 != 0 || i18 != 0) {
            m2.e("MicroMsg.NetSceneTenpayOpenTouch", "open fingerprintpay failed", null);
        } else {
            m2.j("MicroMsg.NetSceneTenpayOpenTouch", "open fingerprintpay success", null);
            m0.b(true);
        }
    }
}
