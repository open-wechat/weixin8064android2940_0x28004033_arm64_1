package nd3;

import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import java.util.HashMap;
import org.json.JSONObject;
import rg0.j1;

/* loaded from: classes10.dex */
public class n extends com.tencent.mm.wallet_core.tenpay.model.o {
    public n(int i16, int i17, int i18, int i19, String str, String str2) {
        HashMap map = new HashMap();
        map.put("residue_num", "" + i16);
        map.put("entry_scene", i17 + "");
        map.put("is_snapshot", i18 + "");
        map.put("user_view_digit", i19 + "");
        StringBuilder sb6 = new StringBuilder("");
        j1.i();
        sb6.append(j1.u().d().m(y2.USERINFO_WALLET_OFFLINE_CODE_VER_STRING, ""));
        map.put("code_ver", sb6.toString());
        map.put("card_id", pd3.l.f326668k);
        map.put("user_card_id", pd3.l.f326669l);
        map.put("card_code", pd3.l.f326670m);
        map.put("ext_business_attach", str);
        map.put("is_new_authcodes", str2);
        Bankcard bankcardA = pd3.e.f326649a.a(false);
        if (bankcardA != null) {
            map.put("prefer_bind_serial", bankcardA.field_bindSerial);
            map.put("prefer_bank_type", bankcardA.field_bankcardType);
        }
        setRequestData(map);
        m2.j("MicroMsg.NetSceneTenpayWxOfflineShowCode", "hy: residue_num == %d, entryscene = %d,is_snapshot = %d, user_view_digit: %d", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), Integer.valueOf(i19));
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getFuncId() {
        return 1645;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getTenpayCgicmd() {
        return 102;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public String getUri() {
        return "/cgi-bin/mmpay-bin/tenpay/offlineshowcode";
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        m2.j("MicroMsg.NetSceneTenpayWxOfflineShowCode", "onGynetEnd %s %s", Integer.valueOf(i16), str);
    }
}
