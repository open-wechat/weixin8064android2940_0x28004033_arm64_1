package km4;

import com.tencent.mm.wallet_core.tenpay.model.o;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class b extends o {

    /* renamed from: d, reason: collision with root package name */
    public String f291526d;

    /* renamed from: e, reason: collision with root package name */
    public String f291527e;

    /* renamed from: f, reason: collision with root package name */
    public String f291528f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f291529g = true;

    public b(String str, int i16, String str2) {
        HashMap map = new HashMap();
        map.put("passwd", str);
        map.put("bank_type", str2);
        map.put("check_pwd_scene", i16 + "");
        setRequestData(map);
        HashMap map2 = new HashMap();
        map2.put("check_pwd_scene", i16 + "");
        setWXRequestData(map2);
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getTenpayCgicmd() {
        return 63;
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        if (i16 != 0) {
            return;
        }
        this.f291526d = jSONObject.optString("session_key");
        if ("1".equals(jSONObject.optString("all_info"))) {
            this.f291529g = false;
            return;
        }
        this.f291529g = true;
        this.f291527e = jSONObject.optString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
        this.f291528f = jSONObject.optString("cre_id");
    }
}
