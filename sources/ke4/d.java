package ke4;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.tenpay.model.o;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class d extends o {
    public d(String str, String str2, String str3, boolean z16, String str4) {
        HashMap map = new HashMap();
        map.put("bank_type", str);
        map.put("bind_serial", str2);
        map.put("passwd", str3);
        if (z16) {
            map.put("unbind_scene", "1");
        }
        if (!x8.K0(str4)) {
            map.put("support_quick_bind", str4);
        }
        setRequestData(map);
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getFuncId() {
        return 473;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getTenpayCgicmd() {
        return 14;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public String getUri() {
        return "/cgi-bin/mmpay-bin/tenpay/unbind";
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
    }

    public d(String str, String str2, boolean z16) {
        HashMap map = new HashMap();
        map.put("bank_type", str);
        map.put("bind_serial", str2);
        map.put("expired_flag", "1");
        if (z16) {
            map.put("unbind_scene", "1");
        }
        setRequestData(map);
    }
}
