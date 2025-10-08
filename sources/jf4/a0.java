package jf4;

import com.google.android.gms.measurement.AppMeasurement;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class a0 extends com.tencent.mm.wallet_core.tenpay.model.o {
    public a0(String str, String str2, String str3, String str4, String str5) {
        HashMap map = new HashMap();
        try {
            map.put("appid", URLEncoder.encode(str, rv.f32703b));
            map.put(AppMeasurement.Param.TIMESTAMP, URLEncoder.encode(str2, rv.f32703b));
            map.put("noncestr", URLEncoder.encode(str3, rv.f32703b));
            map.put("package", URLEncoder.encode(str4, rv.f32703b));
            map.put("sign", URLEncoder.encode(str5, rv.f32703b));
            setRequestData(map);
        } catch (UnsupportedEncodingException e16) {
            m2.n("MicroMsg.NetSceneTenpayF2fJsapiCheck", e16, "", new Object[0]);
        }
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getFuncId() {
        return 1973;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getTenpayCgicmd() {
        return 0;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public String getUri() {
        return "/cgi-bin/mmpay-bin/f2frcvdlistjsapicheck";
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
    }
}
