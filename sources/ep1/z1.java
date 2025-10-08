package ep1;

import com.tencent.mapsdk.internal.rv;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class z1 extends com.tencent.mm.wallet_core.tenpay.model.o {

    /* renamed from: d */
    public String f222929d = null;

    /* renamed from: e */
    public final double f222930e;

    /* renamed from: f */
    public final String f222931f;

    /* renamed from: g */
    public String f222932g;

    /* renamed from: h */
    public int f222933h;

    public z1(double d16, String str, String str2) {
        HashMap map = new HashMap();
        try {
            map.put("fee", Math.round(100.0d * d16) + "");
            map.put("fee_type", str);
            map.put("desc", URLEncoder.encode(str2, rv.f32703b));
        } catch (UnsupportedEncodingException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("Micromsg.NetSceneTenpayRemittanceQuery", e16, "", new Object[0]);
        }
        this.f222930e = d16;
        this.f222931f = str;
        this.f222932g = str2;
        setRequestData(map);
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getFuncId() {
        return 1623;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getTenpayCgicmd() {
        return 0;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public String getUri() {
        return "/cgi-bin/mmpay-bin/transfersetf2ffee";
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        int i17;
        if (i16 != 0) {
            return;
        }
        this.f222929d = jSONObject.optString("pay_url");
        int iOptInt = jSONObject.optInt("qrcode_level");
        if (iOptInt != 0) {
            i17 = 1;
            if (iOptInt != 1) {
                i17 = 2;
                if (iOptInt != 2) {
                    i17 = 3;
                }
            }
        } else {
            i17 = 0;
        }
        this.f222933h = i17;
        this.f222932g = jSONObject.optString("desc");
        com.tencent.mm.sdk.platformtools.m2.j("Micromsg.NetSceneTenpayRemittanceQuery", "qrcodeLevel:%s ", Integer.valueOf(this.f222933h));
    }
}
