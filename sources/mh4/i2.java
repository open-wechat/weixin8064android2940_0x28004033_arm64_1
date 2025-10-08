package mh4;

import android.content.res.AssetManager;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tav.asset.Asset;
import gl.d4;
import java.io.Closeable;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public abstract class i2 {

    /* renamed from: a */
    public static final HashMap f305174a;

    /* renamed from: b */
    public static final Map f305175b;

    /* renamed from: c */
    public static s1 f305176c;

    /* renamed from: d */
    public static HashMap f305177d;

    /* renamed from: e */
    public static String f305178e;

    /* renamed from: f */
    public static final com.tencent.mm.modelbase.u0 f305179f;

    static {
        HashMap map = new HashMap();
        f305174a = map;
        f305175b = new HashMap();
        map.put("zh_CN", com.tencent.mm.storage.y2.USERINFO_WEB_SEARCH_CONFIG_ZH_CN_STRING);
        map.put("zh_HK", com.tencent.mm.storage.y2.USERINFO_WEB_SEARCH_CONFIG_ZH_HK_STRING);
        map.put("zh_TW", com.tencent.mm.storage.y2.USERINFO_WEB_SEARCH_CONFIG_ZH_TW_STRING);
        map.put("en", com.tencent.mm.storage.y2.USERINFO_WEB_SEARCH_CONFIG_EN_STRING);
        map.put("ar", com.tencent.mm.storage.y2.USERINFO_WEB_SEARCH_CONFIG_AR_STRING);
        map.put("de", com.tencent.mm.storage.y2.USERINFO_WEB_SEARCH_CONFIG_DE_STRING);
        map.put("de_DE", com.tencent.mm.storage.y2.USERINFO_WEB_SEARCH_CONFIG_DE_DE_STRING);
        map.put("es", com.tencent.mm.storage.y2.USERINFO_WEB_SEARCH_CONFIG_ES_STRING);
        map.put("fr", com.tencent.mm.storage.y2.USERINFO_WEB_SEARCH_CONFIG_FR_STRING);
        map.put("he", com.tencent.mm.storage.y2.USERINFO_WEB_SEARCH_CONFIG_HE_STRING);
        map.put("hi", com.tencent.mm.storage.y2.USERINFO_WEB_SEARCH_CONFIG_HI_STRING);
        map.put(d4.COL_ID, com.tencent.mm.storage.y2.USERINFO_WEB_SEARCH_CONFIG_ID_STRING);
        map.put("in", com.tencent.mm.storage.y2.USERINFO_WEB_SEARCH_CONFIG_IN_STRING);
        map.put("it", com.tencent.mm.storage.y2.USERINFO_WEB_SEARCH_CONFIG_IT_STRING);
        map.put("iw", com.tencent.mm.storage.y2.USERINFO_WEB_SEARCH_CONFIG_IW_STRING);
        map.put("ja", com.tencent.mm.storage.y2.USERINFO_WEB_SEARCH_CONFIG_JA_STRING);
        map.put("ko", com.tencent.mm.storage.y2.USERINFO_WEB_SEARCH_CONFIG_KO_STRING);
        map.put("lo", com.tencent.mm.storage.y2.USERINFO_WEB_SEARCH_CONFIG_LO_STRING);
        map.put("ms", com.tencent.mm.storage.y2.USERINFO_WEB_SEARCH_CONFIG_MS_STRING);
        map.put("my", com.tencent.mm.storage.y2.USERINFO_WEB_SEARCH_CONFIG_MY_STRING);
        map.put("pl", com.tencent.mm.storage.y2.USERINFO_WEB_SEARCH_CONFIG_PL_STRING);
        map.put("pt", com.tencent.mm.storage.y2.USERINFO_WEB_SEARCH_CONFIG_PT_STRING);
        map.put("ru", com.tencent.mm.storage.y2.USERINFO_WEB_SEARCH_CONFIG_RU_STRING);
        map.put("th", com.tencent.mm.storage.y2.USERINFO_WEB_SEARCH_CONFIG_TH_STRING);
        map.put("tr", com.tencent.mm.storage.y2.USERINFO_WEB_SEARCH_CONFIG_TR_STRING);
        map.put("vi", com.tencent.mm.storage.y2.USERINFO_WEB_SEARCH_CONFIG_VI_STRING);
        f305178e = "";
        f305179f = new g2();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    public static String a() throws Throwable {
        InputStream inputStreamOpen;
        ?? r06 = "webconfig/default.";
        AssetManager assets = com.tencent.mm.sdk.platformtools.a3.f181960a.getAssets();
        Closeable closeable = null;
        String strN1 = null;
        try {
            try {
                inputStreamOpen = assets.open("webconfig/default." + com.tencent.mm.sdk.platformtools.k2.f(com.tencent.mm.sdk.platformtools.a3.f181960a));
            } catch (Exception e16) {
                e = e16;
                inputStreamOpen = null;
            } catch (Throwable th6) {
                th = th6;
                x8.v1(closeable);
                throw th;
            }
            try {
                strN1 = x8.N1(inputStreamOpen);
                r06 = inputStreamOpen;
            } catch (Exception e17) {
                e = e17;
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WebSearch.WebSearchConfigLogic", e, e.getMessage(), new Object[0]);
                r06 = inputStreamOpen;
                x8.v1(r06);
                return strN1;
            }
            x8.v1(r06);
            return strN1;
        } catch (Throwable th7) {
            th = th7;
            closeable = r06;
            x8.v1(closeable);
            throw th;
        }
    }

    public static com.tencent.mm.storage.y2 b(String str) {
        com.tencent.mm.storage.y2 y2Var = (com.tencent.mm.storage.y2) f305174a.get(str);
        return y2Var == null ? com.tencent.mm.storage.y2.USERINFO_WEB_SEARCH_CONFIG_EN_STRING : y2Var;
    }

    public static JSONObject c(String str) {
        Map map = f305175b;
        if (((HashMap) map).containsKey(str) && ((HashMap) map).get(str) != null) {
            return (JSONObject) ((HashMap) map).get(str);
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            ((HashMap) map).put(str, jSONObject);
            return jSONObject;
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WebSearch.WebSearchConfigLogic", e16, "", new Object[0]);
            return null;
        }
    }

    public static JSONObject d(String str) {
        String str2 = "";
        String strF = com.tencent.mm.sdk.platformtools.k2.f(com.tencent.mm.sdk.platformtools.a3.f181960a);
        JSONObject jSONObjectOptJSONObject = null;
        try {
            String str3 = (String) rg0.j1.u().d().m(b(strF), null);
            if (!x8.K0(str3)) {
                jSONObjectOptJSONObject = c(str3).optJSONObject("data").optJSONObject(str);
                str2 = "Config Storage";
            }
        } catch (Exception unused) {
        }
        if (jSONObjectOptJSONObject == null) {
            try {
                String strA = a();
                if (strA != null) {
                    jSONObjectOptJSONObject = new JSONObject(strA).optJSONObject("data").optJSONObject(str);
                    str2 = Asset.TAG;
                }
            } catch (Exception unused2) {
            }
        }
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.WebSearchConfigLogic", "getWebSearchConfigKeyObj %s %s %s", strF, str, str2);
        return jSONObjectOptJSONObject;
    }

    public static String e(String str) throws Throwable {
        String str2;
        String str3;
        String strF = com.tencent.mm.sdk.platformtools.k2.f(com.tencent.mm.sdk.platformtools.a3.f181960a);
        JSONObject jSONObject = null;
        try {
            str3 = (String) rg0.j1.u().d().m(b(strF), null);
        } catch (Exception unused) {
        }
        if (x8.K0(str3)) {
            str2 = "";
        } else {
            jSONObject = c(str3);
            str2 = "Config Storage";
        }
        if (jSONObject == null) {
            try {
                String strA = a();
                if (strA != null) {
                    JSONObject jSONObject2 = new JSONObject(strA);
                    str2 = Asset.TAG;
                    jSONObject = jSONObject2;
                }
            } catch (Exception unused2) {
            }
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.WebSearchConfigLogic", "getWebSearchConfigMetaKeyObj %s %s %s", strF, str, str2);
        Object objOpt = jSONObject.opt(str);
        return objOpt == null ? "" : objOpt.toString();
    }

    public static boolean f(List list, int i16, long j16, List list2, boolean z16) {
        String str;
        if (f305177d == null) {
            f305177d = new HashMap();
        }
        String strF = com.tencent.mm.sdk.platformtools.k2.f(com.tencent.mm.sdk.platformtools.a3.f181960a);
        if (z16 || !((str = f305178e) == null || str.equalsIgnoreCase(strF))) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.WebSearchConfigLogic", "force update cfg %s %s %s, scene: %d, businness: %d", f305178e, strF, Boolean.valueOf(z16), Integer.valueOf(i16), Long.valueOf(j16));
        } else {
            Long l16 = (Long) f305177d.get(strF);
            if (l16 == null) {
                l16 = 0L;
            }
            if (System.currentTimeMillis() - l16.longValue() < 600000) {
                return false;
            }
            f305177d.put(strF, Long.valueOf(System.currentTimeMillis()));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.WebSearchConfigLogic", "startToRequestConfig %s %d %d", strF, Integer.valueOf(i16), Long.valueOf(j16));
            String str2 = (String) rg0.j1.u().d().m(b(strF), null);
            JSONObject jSONObjectC = !x8.K0(str2) ? c(str2) : null;
            h2 h2Var = h2.Valid;
            if ((jSONObjectC == null ? h2.Invalid : jSONObjectC.optLong(d4.COL_UPDATETIME) + (jSONObjectC.optLong("timevalSec") * 1000) < System.currentTimeMillis() ? h2.Expired : h2Var) == h2Var) {
                return false;
            }
        }
        f305178e = strF;
        if (f305176c != null) {
            rg0.j1.d().d(f305176c);
            f305176c = null;
        }
        f305176c = new s1(list, i16, j16, list2);
        rg0.j1.d().a(1948, f305179f);
        rg0.j1.d().g(f305176c);
        return true;
    }
}
