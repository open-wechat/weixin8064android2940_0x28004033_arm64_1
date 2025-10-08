package km4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.tenpay.model.o;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class a extends o {

    /* renamed from: d, reason: collision with root package name */
    public final Map f291521d;

    /* renamed from: e, reason: collision with root package name */
    public String f291522e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f291523f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f291524g = false;

    /* renamed from: h, reason: collision with root package name */
    public String f291525h;

    public a(String str, String str2, String str3, String str4) {
        HashMap map = new HashMap();
        this.f291521d = map;
        map.put("session_key", str3);
        map.put("bank_type", str4);
        map.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, str);
        map.put("cre_id", str2);
        setRequestData(map);
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getTenpayCgicmd() {
        return 64;
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        if (i16 != 0) {
            return;
        }
        try {
            this.f291522e = jSONObject.optString("session_key");
            this.f291523f = "1".equals(jSONObject.getString("need_bind"));
            this.f291524g = "1".equals(jSONObject.getString("bank_user"));
            this.f291525h = jSONObject.optString("mobile_no");
        } catch (JSONException e16) {
            m2.n("Micromsg.NetSceneTenpayCheckPwd", e16, "", new Object[0]);
        }
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public boolean resend() {
        super.resend();
        Map<String, String> map = this.f291521d;
        ((HashMap) map).put("retry", "1");
        setRequestData(map);
        return true;
    }
}
