package xe4;

import com.google.android.gms.measurement.AppMeasurement;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class m extends com.tencent.mm.wallet_core.tenpay.model.o {
    public m(String str, String str2) {
        HashMap map = new HashMap();
        map.put("auth_token", str);
        map.put("passwd", str2 + "");
        map.put(AppMeasurement.Param.TIMESTAMP, System.currentTimeMillis() + "");
        setRequestData(map);
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getFuncId() {
        return 2514;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getTenpayCgicmd() {
        return 2514;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public String getUri() {
        return "/cgi-bin/mmpay-bin/resetpaypwdbyface";
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        m2.j("MicroMsg.NetSceneResetPayPwdByFace", "onGYNetEnd, errCode: %s, errMsg: %s, json: %s", Integer.valueOf(i16), str, jSONObject);
        if (i16 == 0) {
            jSONObject.optString("retcode");
            jSONObject.optString("retmsg");
        }
    }
}
