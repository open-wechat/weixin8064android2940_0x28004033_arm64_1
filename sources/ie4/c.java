package ie4;

import com.tencent.mm.wallet_core.model.i1;
import com.tencent.mm.wallet_core.tenpay.model.o;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class c extends o {

    /* renamed from: d */
    public final boolean f269607d;

    public c(int i16, String str, String str2, String str3, int i17, String str4) {
        this.f269607d = false;
        HashMap map = new HashMap();
        map.put("flag", "" + i16);
        map.put("passwd", str);
        map.put("req_key", str3);
        map.put("verify_code", str2);
        map.put("pay_scene", "" + i17);
        map.put("ignore_bind", str4);
        if ("0".equals(str4)) {
            this.f269607d = true;
        }
        setRequestData(map);
        HashMap map2 = new HashMap();
        if (i1.f200557a) {
            map2.put("uuid_for_bindcard", i1.f200559c);
            map2.put("bindcard_scene", "" + i1.f200558b);
        }
        setWXRequestData(map2);
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getFuncId() {
        return 1506;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getTenpayCgicmd() {
        return 76;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public String getUri() {
        return "/cgi-bin/mmpay-bin/tenpay/verifybind";
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        if (i16 != 0) {
            return;
        }
        jSONObject.optString("req_key");
    }
}
