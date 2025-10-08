package ke4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.tenpay.model.o;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class a extends o {

    /* renamed from: d */
    public int f288953d;

    /* renamed from: e */
    public String f288954e;

    public a(String str, String str2) {
        HashMap map = new HashMap();
        map.put("bankcard_type", str);
        map.put("bind_serial", str2);
        setRequestData(map);
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getFuncId() {
        return 1540;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getTenpayCgicmd() {
        return 1540;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public String getUri() {
        return "/cgi-bin/mmpay-bin/tenpay/unbindbanner";
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        if (i16 == 0) {
            if (jSONObject == null) {
                m2.e("MicroMsg.NetSceneGetUnbindInfo", "json is null", null);
            } else {
                this.f288953d = jSONObject.optInt("unbindbannerlevel", 0);
                this.f288954e = jSONObject.optString("unbindbannerwording");
            }
        }
    }
}
