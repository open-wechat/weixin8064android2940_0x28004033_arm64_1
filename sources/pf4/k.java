package pf4;

import com.tencent.mm.plugin.wallet_core.id_verify.model.Profession;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class k extends com.tencent.mm.wallet_core.tenpay.model.o {

    /* renamed from: d */
    public int f326947d;

    /* renamed from: e */
    public int f326948e;

    /* renamed from: f */
    public Profession[] f326949f = null;

    /* renamed from: g */
    public String[] f326950g = null;

    public k(String str) {
        HashMap map = new HashMap();
        if (!x8.K0(str)) {
            map.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, str);
        }
        setRequestData(map);
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getFuncId() {
        return 1976;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getTenpayCgicmd() {
        return 1976;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public String getUri() {
        return "/cgi-bin/mmpay-bin/tenpay/getuserexinfo";
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        m2.j("MicroMsg.NetSceneTenpayGetUserExInfo", "errCode: %s, errMsg: %s", Integer.valueOf(i16), str);
        jSONObject.toString();
        this.f326947d = jSONObject.optInt("need_area");
        this.f326948e = jSONObject.optInt("need_profession");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("array");
        if (jSONArrayOptJSONArray != null) {
            this.f326949f = new Profession[jSONArrayOptJSONArray.length()];
            for (int i17 = 0; i17 < jSONArrayOptJSONArray.length(); i17++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i17);
                if (jSONObjectOptJSONObject != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("profession_name");
                    int iOptInt = jSONObjectOptJSONObject.optInt("profession_type");
                    if (x8.K0(strOptString)) {
                        m2.j("MicroMsg.NetSceneTenpayGetUserExInfo", "empty profession_name!", null);
                    } else {
                        this.f326949f[i17] = new Profession(strOptString, iOptInt);
                    }
                }
            }
        }
        jSONObject.optInt("need_nationality");
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("nationality_exclude_array");
        if (jSONArrayOptJSONArray2 != null) {
            this.f326950g = new String[jSONArrayOptJSONArray2.length()];
            for (int i18 = 0; i18 < jSONArrayOptJSONArray2.length(); i18++) {
                this.f326950g[i18] = jSONArrayOptJSONArray2.optString(i18);
            }
        }
    }
}
