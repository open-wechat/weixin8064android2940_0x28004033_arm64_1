package pf4;

import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.wallet_core.id_verify.model.RealNameBundle;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class f extends com.tencent.mm.wallet_core.tenpay.model.o {

    /* renamed from: d */
    public String f326926d;

    /* renamed from: e */
    public String f326927e;

    /* renamed from: f */
    public String f326928f;

    /* renamed from: g */
    public int f326929g;

    public f(int i16, String str, String str2, String str3, int i17, String str4, RealNameBundle realNameBundle, boolean z16) {
        HashMap map = new HashMap();
        map.put("flag", i16 + "");
        map.put("passwd", str);
        map.put("token", str2);
        map.put("face_token", str3);
        map.put("realname_scene", i17 + "");
        map.put("session_id", str4);
        if (z16) {
            map.put("is_close_marketing", z16 + "");
        }
        m2.j("MicroMsg.NetSceneRealNameReg", "realname_scene=%d", Integer.valueOf(i17));
        if (realNameBundle != null) {
            realNameBundle.a(map);
        }
        setRequestData(map);
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getFuncId() {
        return 1648;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getTenpayCgicmd() {
        return 1648;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public String getUri() {
        return "/cgi-bin/mmpay-bin/tenpay/realnamereg";
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        m2.j("MicroMsg.NetSceneRealNameReg", "errCode=" + str + ";errMsg=" + str, null);
        this.f326926d = jSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        this.f326927e = jSONObject.optString("desc");
        this.f326928f = jSONObject.optString(WxaLiteAppInfo.KEY_PAGE);
        this.f326929g = jSONObject.optInt("err_jump_page");
    }
}
