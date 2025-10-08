package h21;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import wq4.d27;

/* loaded from: classes8.dex */
public final class p4 {

    /* renamed from: c */
    public String f258290c;

    /* renamed from: d */
    public int f258291d;

    /* renamed from: e */
    public int f258292e;

    /* renamed from: f */
    public List f258293f;

    /* renamed from: g */
    public List f258294g;

    /* renamed from: h */
    public List f258295h;

    /* renamed from: i */
    public List f258296i;

    /* renamed from: j */
    public List f258297j;

    /* renamed from: k */
    public List f258298k;

    /* renamed from: l */
    public List f258299l;

    /* renamed from: m */
    public String f258300m;

    /* renamed from: n */
    public int f258301n;

    /* renamed from: o */
    public String f258302o;

    /* renamed from: p */
    public String f258303p;

    /* renamed from: u */
    public int f258308u;

    /* renamed from: v */
    public int f258309v;

    /* renamed from: w */
    public int f258310w;

    /* renamed from: y */
    public d27 f258312y;

    /* renamed from: z */
    public int f258313z;

    /* renamed from: a */
    public long f258288a = 0;

    /* renamed from: b */
    public long f258289b = 0;

    /* renamed from: q */
    public int f258304q = 0;

    /* renamed from: r */
    public int f258305r = 0;

    /* renamed from: s */
    public int f258306s = 0;

    /* renamed from: t */
    public int f258307t = 0;

    /* renamed from: x */
    public int[] f258311x = null;
    public long A = 0;

    public static p4 a(String str) {
        JSONArray jSONArrayOptJSONArray;
        if (x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.WxaAttributes", "getAppInfo, json is EMPTY", null);
            return null;
        }
        SystemClock.elapsedRealtime();
        try {
            JSONObject jSONObject = new JSONObject(str);
            p4 p4Var = new p4();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("RunningFlagInfo");
            if (jSONObjectOptJSONObject != null) {
                p4Var.f258288a = jSONObjectOptJSONObject.optLong("RunningFlag");
                jSONObjectOptJSONObject.optString("AppOpenForbiddenUrl");
                p4Var.f258289b = jSONObjectOptJSONObject.optLong("CanNotStarWxaBeforeTime", 0L);
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("Network");
            if (jSONObjectOptJSONObject2 != null) {
                p4Var.f258293f = g5.a(jSONObjectOptJSONObject2.optJSONArray("RequestDomain"));
                p4Var.f258294g = g5.a(jSONObjectOptJSONObject2.optJSONArray("WsRequestDomain"));
                p4Var.f258295h = g5.a(jSONObjectOptJSONObject2.optJSONArray("UploadDomain"));
                p4Var.f258296i = g5.a(jSONObjectOptJSONObject2.optJSONArray("DownloadDomain"));
                p4Var.f258297j = g5.a(jSONObjectOptJSONObject2.optJSONArray("UDPDomain"));
                p4Var.f258298k = g5.a(jSONObjectOptJSONObject2.optJSONArray("TCPDomain"));
                p4Var.f258299l = g5.a(jSONObjectOptJSONObject2.optJSONArray("PrefetchDNSDomain"));
            }
            p4Var.f258290c = jSONObject.optString("Appid");
            p4Var.f258292e = jSONObject.optInt("WechatPluginApp", 0);
            p4Var.f258291d = jSONObject.optInt("AppServiceType", 0);
            p4Var.f258300m = jSONObject.optString("fromBusinessUsername");
            p4Var.f258301n = jSONObject.optInt("OriginalFlag", 0);
            p4Var.f258302o = jSONObject.optString("OriginalRedirectUrl");
            p4Var.f258303p = jSONObject.optString("game_icon_flag_list");
            p4Var.f258304q = jSONObject.optInt("ShowRelievedBuyFlag", 0);
            p4Var.f258305r = jSONObject.optInt("ShowFlagshipFlag", 0);
            p4Var.f258306s = jSONObject.optInt("ShowFinancialLicenseFlag", 0);
            p4Var.f258307t = jSONObject.optInt("AgeAppropriateLevel", 0);
            p4Var.f258308u = jSONObject.optInt("SystemAuthBizScene", 0);
            p4Var.f258309v = jSONObject.optInt("SystemAuthFrequencyLimitFlag", 0);
            p4Var.f258310w = jSONObject.optInt("LaunchFallbackMinVersion", 0);
            p4Var.f258311x = new int[0];
            if (jSONObject.has("LaunchFallbackMinVersion_BlackScenes") && (jSONArrayOptJSONArray = jSONObject.optJSONArray("LaunchFallbackMinVersion_BlackScenes")) != null) {
                p4Var.f258311x = new int[jSONArrayOptJSONArray.length()];
                for (int i16 = 0; i16 < jSONArrayOptJSONArray.length(); i16++) {
                    p4Var.f258311x[i16] = jSONArrayOptJSONArray.optInt(i16);
                }
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("MigrateInfo");
            if (jSONObjectOptJSONObject3 != null) {
                d27 d27Var = new d27();
                p4Var.f258312y = d27Var;
                d27Var.f397007d = jSONObjectOptJSONObject3.optString("target_appid");
            }
            p4Var.f258313z = jSONObject.optInt("BatchPreFetchBusiFlag", 0);
            p4Var.A = jSONObject.optLong("depend_lib_bit_flag", 0L);
            return p4Var;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.WxaAttributes", "getAppInfo, json(%s) parse failed ex = %s", str, e16);
            return null;
        }
    }

    public boolean b() {
        return this.f258291d == 4;
    }

    public boolean c() {
        return this.f258292e > 0 || this.f258291d == 7;
    }
}
