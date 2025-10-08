package h21;

import android.text.TextUtils;
import android.util.Log;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class r implements com.tencent.mm.plugin.appbrand.jsapi.f0 {
    public m A;
    public Set B;
    public JSONObject C;
    public JSONObject D;
    public JSONObject E;
    public JSONObject F;
    public JSONObject G;
    public JSONObject H;
    public String I;
    public String K;

    /* renamed from: d */
    public final boolean f258345d;

    /* renamed from: e */
    public JSONObject f258346e;

    /* renamed from: f */
    public d f258347f;

    /* renamed from: g */
    public d f258348g;

    /* renamed from: i */
    public Map f258350i;

    /* renamed from: m */
    public Map f258351m;

    /* renamed from: n */
    public Map f258352n;

    /* renamed from: o */
    public n f258353o;

    /* renamed from: p */
    public n f258354p;

    /* renamed from: q */
    public e f258355q;

    /* renamed from: r */
    public c f258356r;

    /* renamed from: t */
    public Set f258358t;

    /* renamed from: u */
    public JSONArray f258359u;

    /* renamed from: v */
    public ArrayList f258360v;

    /* renamed from: y */
    public h f258363y;

    /* renamed from: z */
    public j f258364z;

    /* renamed from: h */
    public final Object f258349h = new byte[0];

    /* renamed from: s */
    public Boolean f258357s = Boolean.FALSE;

    /* renamed from: w */
    public boolean f258361w = false;

    /* renamed from: x */
    public boolean f258362x = false;

    /* renamed from: J */
    public boolean f258344J = false;

    public r(boolean z16) {
        this.f258345d = z16;
    }

    public static r h(String str, String str2, String str3, boolean z16, boolean z17) {
        JSONObject jSONObject;
        m mVar;
        JSONObject jSONObject2;
        JSONArray jSONArrayOptJSONArray;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAppConfig", "parse appId:%s, json?:%b, darkJson?:%b, forceCustomNavigationStyle?:%b, isDarkModeByPlatform?:%b, stack:%s", str, Boolean.valueOf(!TextUtils.isEmpty(str2)), Boolean.valueOf(!TextUtils.isEmpty(str3)), Boolean.valueOf(z16), Boolean.valueOf(z17), Log.getStackTraceString(new Throwable()));
        r rVar = new r(z17);
        Map mapI = null;
        try {
            jSONObject = new JSONObject(str2);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandAppConfig", e16.getMessage(), null);
            jSONObject = new JSONObject();
        }
        JSONObject jSONObject3 = jSONObject;
        rVar.f258346e = jSONObject3;
        if (jSONObject3.length() != 0) {
            rVar.f258357s = Boolean.TRUE;
        }
        rVar.I = jSONObject3.optString("entryPagePath");
        rVar.K = jSONObject3.optString("referrerPolicy");
        rVar.f258347f = new d(jSONObject3.optJSONObject("global"), z16);
        rVar.f258364z = j.a(jSONObject3, null);
        Map mapI2 = i(jSONObject3.optJSONObject(WxaLiteAppInfo.KEY_PAGE), rVar.f258347f, rVar.f258364z);
        JSONObject jSONObjectOptJSONObject = jSONObject3.optJSONObject("permission");
        HashMap map = new HashMap();
        if (jSONObjectOptJSONObject != null) {
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(next);
                if (jSONObjectOptJSONObject2 != null) {
                    try {
                        map.put(next, new g(next, jSONObjectOptJSONObject2));
                    } catch (JSONException e17) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandAppConfig", e17.getMessage(), null);
                    }
                }
            }
        }
        rVar.f258352n = map;
        JSONObject jSONObjectOptJSONObject3 = jSONObject3.optJSONObject("tabBar");
        if (jSONObjectOptJSONObject3 == null) {
            jSONObjectOptJSONObject3 = new JSONObject();
        }
        rVar.f258353o = new n(jSONObjectOptJSONObject3, null);
        JSONObject jSONObjectOptJSONObject4 = jSONObject3.optJSONObject("networkTimeout");
        e eVar = new e();
        if (jSONObjectOptJSONObject4 == null) {
            jSONObjectOptJSONObject4 = new JSONObject();
        }
        eVar.f258148a = jSONObjectOptJSONObject4.optInt("request");
        eVar.f258149b = jSONObjectOptJSONObject4.optInt("connectSocket");
        eVar.f258151d = jSONObjectOptJSONObject4.optInt("downloadFile");
        eVar.f258150c = jSONObjectOptJSONObject4.optInt("uploadFile");
        rVar.f258355q = eVar;
        c cVar = new c();
        cVar.f258127a = jSONObject3.optString("deviceOrientation", "portrait");
        cVar.f258128b = jSONObject3.optBoolean("showStatusBar", false);
        rVar.f258356r = cVar;
        if (jSONObject3.has("useCommandBuffer")) {
            jSONObject3.optBoolean("useCommandBuffer", false);
        }
        JSONArray jSONArrayOptJSONArray2 = jSONObject3.optJSONArray("requiredBackgroundModes");
        HashSet hashSet = new HashSet();
        if (jSONArrayOptJSONArray2 != null) {
            for (int i16 = 0; i16 < jSONArrayOptJSONArray2.length(); i16++) {
                String strOptString = jSONArrayOptJSONArray2.optString(i16);
                if (!x8.K0(strOptString)) {
                    hashSet.add(strOptString);
                }
            }
        }
        rVar.f258358t = hashSet;
        rVar.f258359u = jSONObject3.optJSONArray("preloadResources");
        JSONArray jSONArrayOptJSONArray3 = jSONObject3.optJSONArray("preloadSubpackages");
        ArrayList arrayList = new ArrayList();
        if (jSONArrayOptJSONArray3 != null) {
            for (int i17 = 0; i17 < jSONArrayOptJSONArray3.length(); i17++) {
                JSONObject jSONObjectOptJSONObject5 = jSONArrayOptJSONArray3.optJSONObject(i17);
                if (jSONObjectOptJSONObject5 != null) {
                    String strOptString2 = jSONObjectOptJSONObject5.optString("root");
                    if (!x8.K0(strOptString2)) {
                        if (!strOptString2.startsWith("/")) {
                            strOptString2 = "/".concat(strOptString2);
                        }
                        if (!strOptString2.endsWith(".js") && !strOptString2.endsWith("/")) {
                            strOptString2 = strOptString2.concat("/");
                        }
                        arrayList.add(strOptString2);
                    }
                }
            }
        }
        rVar.f258360v = arrayList;
        rVar.f258361w = jSONObject3.optBoolean("manualHideSplashScreen", false);
        rVar.f258362x = jSONObject3.optBoolean("resizable", false);
        rVar.f258363y = new h(jSONObject3.optJSONObject("renderer"));
        rVar.f258364z = j.a(jSONObject3, null);
        JSONObject jSONObjectOptJSONObject6 = jSONObject3.optJSONObject("splashCache");
        if (jSONObjectOptJSONObject6 == null || (jSONArrayOptJSONArray = jSONObjectOptJSONObject6.optJSONArray("pages")) == null) {
            mVar = null;
        } else {
            HashMap map2 = new HashMap();
            for (int i18 = 0; i18 < jSONArrayOptJSONArray.length(); i18++) {
                Object objOpt = jSONArrayOptJSONArray.opt(i18);
                if (objOpt instanceof JSONObject) {
                    JSONObject jSONObject4 = (JSONObject) objOpt;
                    map2.put(jSONObject4.optString(ConstantsKinda.INTENT_LITEAPP_PATH), new l(jSONObject4.optInt("snapshotDelay", 0), jSONObject4.optInt("imageBlockingCount", -1)));
                } else if (objOpt instanceof String) {
                    map2.put((String) objOpt, new l());
                }
            }
            mVar = new m(map2);
        }
        rVar.A = mVar;
        JSONArray jSONArrayOptJSONArray4 = jSONObject3.optJSONArray("requiredPrivateInfos");
        HashSet hashSet2 = new HashSet();
        if (jSONArrayOptJSONArray4 != null) {
            for (int i19 = 0; i19 < jSONArrayOptJSONArray4.length(); i19++) {
                String strOptString3 = jSONArrayOptJSONArray4.optString(i19);
                if (!x8.K0(strOptString3)) {
                    hashSet2.add(strOptString3);
                }
            }
        }
        rVar.B = hashSet2;
        try {
            jSONObject2 = (TextUtils.isEmpty(str3) || "{}".equals(str3)) ? new JSONObject() : new JSONObject(str3);
        } catch (Exception e18) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandAppConfig", "parse darkMode appId:%s, e:%s", str, e18);
            jSONObject2 = new JSONObject();
        }
        StringBuilder sb6 = new StringBuilder("darkModeJson is Empty = ");
        sb6.append(jSONObject2.length() == 0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAppConfig", sb6.toString(), null);
        if (jSONObject2.length() != 0) {
            rVar.f258348g = new d(jSONObject2.optJSONObject("global"), z16);
            JSONObject jSONObjectOptJSONObject7 = jSONObject2.optJSONObject("tabBar");
            if (jSONObjectOptJSONObject7 == null) {
                jSONObjectOptJSONObject7 = new JSONObject();
            }
            rVar.f258354p = new n(jSONObjectOptJSONObject7, null);
            mapI = i(jSONObject2.optJSONObject(WxaLiteAppInfo.KEY_PAGE), rVar.f258348g, rVar.f258364z);
        }
        synchronized (rVar.f258349h) {
            rVar.f258350i = mapI2;
            rVar.f258351m = mapI;
        }
        rVar.C = jSONObject3;
        rVar.E = jSONObject3.optJSONObject(WxaLiteAppInfo.KEY_PAGE);
        rVar.G = jSONObject3.optJSONObject("preloadRule");
        JSONObject jSONObject5 = rVar.C;
        if (jSONObject5 != null) {
            s.a(str, jSONObject5);
        }
        rVar.D = jSONObject2;
        rVar.F = jSONObject2.optJSONObject(WxaLiteAppInfo.KEY_PAGE);
        rVar.H = jSONObject2.optJSONObject("preloadRule");
        if (jSONObject2.length() > 0) {
            try {
                String str4 = rVar.f258345d ? "dark" : "light";
                rVar.D.put("theme", str4);
                rVar.C.put("theme", str4);
            } catch (JSONException e19) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrandAppConfig", e19, "", new Object[0]);
            }
        }
        JSONObject jSONObject6 = rVar.D;
        if (jSONObject6 != null) {
            s.a(str, jSONObject6);
        }
        return rVar;
    }

    public static Map i(JSONObject jSONObject, d dVar, j jVar) {
        if (jSONObject == null || jSONObject.length() <= 0) {
            return new HashMap();
        }
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            map.put(next, new f(jSONObject.optJSONObject(next), dVar, jVar));
        }
        return map;
    }

    public d a() {
        d dVar;
        return (!this.f258345d || (dVar = this.f258348g) == null) ? this.f258347f : dVar;
    }

    public String b() {
        return !x8.K0(this.I) ? this.I : "index.html";
    }

    public f c(String str) {
        Map map;
        if (!TextUtils.isEmpty(str)) {
            synchronized (this.f258349h) {
                if (!((HashMap) this.f258350i).containsKey(str)) {
                    str = com.tencent.mm.plugin.appbrand.appstorage.k1.i(str);
                }
                if (((HashMap) this.f258350i).containsKey(str)) {
                    return (this.f258345d && (map = this.f258351m) != null && map.containsKey(str)) ? (f) this.f258351m.get(str) : (f) ((HashMap) this.f258350i).get(str);
                }
            }
        }
        return new f(null, this.f258347f, this.f258364z);
    }

    public l d(String str) {
        m mVar = this.A;
        if (mVar == null || mVar.f258244a == null || x8.K0(str)) {
            return null;
        }
        if (str.endsWith(".html")) {
            str = str.substring(0, str.indexOf(".html"));
        }
        return (l) this.A.f258244a.get(str);
    }

    public n e() {
        n nVar;
        return (!this.f258345d || (nVar = this.f258354p) == null) ? this.f258353o : nVar;
    }

    public final boolean f() {
        JSONObject jSONObject = this.D;
        return jSONObject != null && jSONObject.length() > 0;
    }

    public final boolean g() {
        return f() && this.f258345d;
    }
}
