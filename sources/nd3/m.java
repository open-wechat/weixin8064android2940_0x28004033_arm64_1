package nd3;

import com.google.android.gms.measurement.AppMeasurement;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.storage.y2;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
import rg0.j1;
import vn.w0;

/* loaded from: classes10.dex */
public class m extends com.tencent.mm.wallet_core.tenpay.model.o {

    /* renamed from: m, reason: collision with root package name */
    public static String f310330m = "";

    /* renamed from: n, reason: collision with root package name */
    public static String f310331n = "";

    /* renamed from: d, reason: collision with root package name */
    public int f310332d = -1;

    /* renamed from: e, reason: collision with root package name */
    public String f310333e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f310334f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f310335g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f310336h = "";

    /* renamed from: i, reason: collision with root package name */
    public final Map f310337i;

    public m(String str, int i16) {
        HashMap map = new HashMap();
        this.f310337i = map;
        map.put(TPDownloadProxyEnum.USER_DEVICE_ID, w0.k());
        map.put(AppMeasurement.Param.TIMESTAMP, str);
        map.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "" + i16);
        map.put("sign", z2.a(w0.k() + "&" + str));
        StringBuilder sb6 = new StringBuilder("");
        j1.i();
        sb6.append(j1.u().d().m(y2.USERINFO_WALLET_OFFLINE_CODE_VER_STRING, ""));
        map.put("code_ver", sb6.toString());
        setRequestData(map);
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getFuncId() {
        return 568;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getTenpayCgicmd() {
        return 49;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public String getUri() {
        return "/cgi-bin/mmpay-bin/tenpay/offlinequeryuser";
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        if (jSONObject != null) {
            f310330m = jSONObject.optString("limit_fee");
            f310331n = jSONObject.optString("is_show_order_detail");
            String strOptString = jSONObject.optString("pay_amount");
            String strOptString2 = jSONObject.optString("pay_number");
            String strOptString3 = jSONObject.optString("card_logos");
            com.tencent.mm.plugin.offline.c0.da().Ba(196629, f310330m);
            com.tencent.mm.plugin.offline.c0.da().Ba(196641, f310331n);
            com.tencent.mm.plugin.offline.c0.da().Ba(196645, strOptString);
            com.tencent.mm.plugin.offline.c0.da().Ba(196646, strOptString2);
            com.tencent.mm.plugin.offline.c0.da().Ba(196615, strOptString3);
            pd3.l.f326662e = strOptString3;
            jSONObject.optInt("retcode");
            jSONObject.optString("retmsg");
            this.f310332d = jSONObject.optInt("wx_error_type");
            this.f310333e = jSONObject.optString("wx_error_msg");
            this.f310334f = jSONObject.optString("get_code_flag");
            this.f310335g = jSONObject.optString("micropay_pause_flag");
            this.f310336h = jSONObject.optString("micropay_pause_word");
        }
    }
}
