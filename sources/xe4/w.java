package xe4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import eo.r0;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class w extends com.tencent.mm.wallet_core.tenpay.model.o {

    /* renamed from: d */
    public final String f422936d;

    /* renamed from: e */
    public final int f422937e;

    /* renamed from: f */
    public final String f422938f;

    /* renamed from: g */
    public int f422939g = -1;

    /* renamed from: h */
    public int f422940h = -1;

    /* renamed from: i */
    public String f422941i = "";

    /* renamed from: m */
    public int f422942m = -1;

    /* renamed from: n */
    public String f422943n = "";

    public w(String str, int i16, String str2, int i17) {
        this.f422936d = str;
        this.f422937e = i16;
        this.f422938f = str2;
        HashMap map = new HashMap();
        map.put("cre_id", r0.a(str));
        map.put("cre_type", r0.a(i16 + ""));
        map.put("true_name", r0.a(str2));
        map.put("verifyScene", i17 + "");
        setRequestData(map);
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getFuncId() {
        return 2784;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getTenpayCgicmd() {
        return 2784;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public String getUri() {
        return "/cgi-bin/mmpay-bin/verifyuserrealnameinfo";
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        m2.j("MicroMsg.NetSceneVerifyUserRealNameInfo", "onGYNetEnd, errCode: %s, errMsg: %s, json: %s", Integer.valueOf(i16), str, jSONObject);
        if (i16 == 0) {
            jSONObject.optString("retcode");
            jSONObject.optString("retmsg");
            this.f422939g = jSONObject.optInt("is_support_face", 0);
            this.f422940h = jSONObject.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
            this.f422941i = jSONObject.optString("package");
            this.f422942m = jSONObject.optInt("is_need_cert");
            this.f422943n = jSONObject.optString("packagesign");
        }
    }
}
