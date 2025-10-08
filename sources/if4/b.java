package if4;

import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.plugin.appbrand.jsapi.appdownload.x;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.wallet_core.id_verify.model.RealNameBundle;
import com.tencent.mm.plugin.wallet_core.model.BindCardOrder;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.model.i1;
import com.tencent.mm.wallet_core.model.t;
import com.tencent.mm.wallet_core.tenpay.model.o;
import java.util.HashMap;
import org.json.JSONObject;
import rf4.z0;

/* loaded from: classes10.dex */
public class b extends o implements t {

    /* renamed from: d */
    public BindCardOrder f269782d;

    /* renamed from: e */
    public String f269783e;

    /* renamed from: f */
    public String f269784f;

    /* renamed from: g */
    public String f269785g;

    /* renamed from: h */
    public int f269786h;

    public b(z0 z0Var) {
        this(z0Var, -1, "", null);
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getFuncId() {
        return x.CTRL_INDEX;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getTenpayCgicmd() {
        return 17;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public String getUri() {
        return "/cgi-bin/mmpay-bin/tenpay/bindverifyreg";
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        BindCardOrder bindCardOrder = new BindCardOrder();
        this.f269782d = bindCardOrder;
        bindCardOrder.a(jSONObject);
        this.f269783e = jSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        this.f269784f = jSONObject.optString("desc");
        this.f269785g = jSONObject.optString(WxaLiteAppInfo.KEY_PAGE);
        this.f269786h = jSONObject.optInt("err_jump_page");
    }

    public b(z0 z0Var, int i16, String str, RealNameBundle realNameBundle) {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        map.put("flag", z0Var.f345193a);
        map.put("passwd", z0Var.f345194b);
        map.put("verify_code", z0Var.f345195c);
        map.put("token", z0Var.f345196d);
        map.put("bind_flag", z0Var.f345199g ? "1" : "0");
        if (i16 > 0) {
            map.put("realname_scene", i16 + "");
            m2.j(o.TAG, "realname_scene=%d", Integer.valueOf(i16));
        }
        if (realNameBundle != null) {
            realNameBundle.a(map);
        }
        if (!x8.K0(z0Var.f345197e)) {
            map.put("bank_type", z0Var.f345197e + "");
        }
        map.put("session_id", str);
        if (i1.f200557a) {
            map2.put("uuid_for_bindcard", i1.f200559c);
            map2.put("bindcard_scene", "" + i1.f200558b);
        }
        setPayInfo(z0Var.f345206n, map, map2);
        setRequestData(map);
        setWXRequestData(map2);
    }
}
