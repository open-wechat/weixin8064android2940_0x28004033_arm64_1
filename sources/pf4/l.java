package pf4;

import com.tencent.mm.plugin.wallet_core.id_verify.model.Profession;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class l extends com.tencent.mm.wallet_core.tenpay.model.o {
    public l(String str, String str2, String str3, Profession profession, String str4) {
        HashMap map = new HashMap();
        if (!x8.K0(str)) {
            map.put("user_country", str);
        }
        if (!x8.K0(str2)) {
            map.put("user_province", str2);
        }
        if (!x8.K0(str3)) {
            map.put("user_city", str3);
        }
        if (profession != null) {
            map.put("profession_name", profession.f169402d);
            map.put("profession_type", String.valueOf(profession.f169403e));
        }
        if (!x8.K0(str4)) {
            map.put("nationality", str4);
        }
        setRequestData(map);
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getFuncId() {
        return 1978;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getTenpayCgicmd() {
        return 1978;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public String getUri() {
        return "/cgi-bin/mmpay-bin/tenpay/setuserexinfo";
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        m2.j("MicroMsg.NetSceneTenpaySetUserExInfo", "errCode: %s, errMsg: %s", Integer.valueOf(i16), str);
    }
}
