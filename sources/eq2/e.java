package eq2;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.tenpay.model.o;
import java.net.URLEncoder;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class e extends o {

    /* renamed from: d */
    public String f223115d = "";

    /* renamed from: e */
    public String f223116e = "";

    /* renamed from: f */
    public String f223117f = "";

    public e(String str) {
        HashMap map = new HashMap();
        if (TextUtils.isEmpty(str)) {
            m2.e("MicroMsg.NetSceneTenpayGetOpenTouchCert", "encrypted_cert_info is empty", null);
        } else {
            m2.j("MicroMsg.NetSceneTenpayGetOpenTouchCert", "encrypted_cert_info is not empty", null);
        }
        map.put("encrypted_cert_info", URLEncoder.encode(str));
        map.put("ver", "0x1.0");
        setRequestData(map);
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getFuncId() {
        return 1598;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getTenpayCgicmd() {
        return 118;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public String getUri() {
        return "/cgi-bin/mmpay-bin/tenpay/getopentouchcert";
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        if (jSONObject != null) {
            this.f223115d = jSONObject.optString("encrypted_device_info");
            this.f223116e = jSONObject.optString("encrypted_rsa_sign");
            this.f223117f = jSONObject.optString("cert");
            if (TextUtils.isEmpty(this.f223115d)) {
                m2.e("MicroMsg.NetSceneTenpayGetOpenTouchCert", "encrypted_device_info is empty", null);
            } else {
                m2.j("MicroMsg.NetSceneTenpayGetOpenTouchCert", "encrypted_device_info is not empty", null);
            }
            if (TextUtils.isEmpty(this.f223116e)) {
                m2.e("MicroMsg.NetSceneTenpayGetOpenTouchCert", "encrypted_rsa_sign is empty", null);
            } else {
                m2.j("MicroMsg.NetSceneTenpayGetOpenTouchCert", "encrypted_rsa_sign is not empty", null);
            }
            if (TextUtils.isEmpty(this.f223117f)) {
                m2.e("MicroMsg.NetSceneTenpayGetOpenTouchCert", "cert is empty", null);
            } else {
                m2.j("MicroMsg.NetSceneTenpayGetOpenTouchCert", "cert is not empty", null);
            }
        }
    }
}
