package ki4;

import android.content.Context;
import android.content.res.Resources;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import mh4.z0;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.p0;
import sb0.g2;

/* loaded from: classes9.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public static final s f290460a = new s();

    /* renamed from: b, reason: collision with root package name */
    public static WeakReference f290461b = null;

    /* renamed from: c, reason: collision with root package name */
    public static int f290462c = 0;

    /* renamed from: d, reason: collision with root package name */
    public static String f290463d = "";

    /* renamed from: e, reason: collision with root package name */
    public static WeakReference f290464e;

    public final void a(JSONObject jSONObject, Context context, String str, boolean z16) throws JSONException, Resources.NotFoundException {
        JSONObject jSONObjectOptJSONObject;
        boolean z17;
        String str2;
        String string;
        String string2;
        y yVar;
        String str3;
        String str4 = "";
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("data");
            if (jSONArrayOptJSONArray == null || (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) == null) {
                return;
            }
            int iOptInt = jSONObjectOptJSONObject.optInt("client_expire_time", 600);
            String strOptString = jSONObjectOptJSONObject.optString("ctx", "");
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("guessInfo");
            if (jSONObjectOptJSONObject2 == null) {
                return;
            }
            int iOptInt2 = jSONObjectOptJSONObject2.optInt("showCount", 4);
            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("refresh");
            if (jSONObjectOptJSONObject3 == null) {
                return;
            }
            boolean zOptBoolean = jSONObjectOptJSONObject3.optBoolean("canShow", false);
            String strOptString2 = jSONObjectOptJSONObject3.optString("docInfo", "");
            String strOptString3 = jSONObjectOptJSONObject3.optString(MimeTypes.BASE_TYPE_TEXT, "");
            JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject2.optJSONObject("config");
            if (jSONObjectOptJSONObject4 != null) {
                str2 = strOptString3;
                z17 = zOptBoolean;
                string = jSONObjectOptJSONObject4.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE, context.getResources().getString(R.string.nv6));
            } else {
                z17 = zOptBoolean;
                str2 = strOptString3;
                string = null;
            }
            if (string == null) {
                string = context.getResources().getString(R.string.nv6);
                kotlin.jvm.internal.o.f(string, "getString(...)");
            }
            String strOptString4 = jSONObject.optString("searchID", "");
            if (z16) {
                WeakReference weakReference = f290464e;
                if (weakReference != null && (yVar = (y) weakReference.get()) != null && (str3 = yVar.f229609a) != null) {
                    str4 = str3;
                }
                m2.j("MicroMsg.FTSGlobalTeachHotSearchDataSource", "extractAndSaveConfigInfo: refreshCacheKey=true, using current session.sessionId: ".concat(str4), null);
            } else {
                String strT = ((g2) ((z0) n0.c(z0.class))).aa().t("websearch:hotsearch:config", "");
                m2.j("[FTSNativeGlobalTeach] FTSGlobalTeachDataMgr", "getHotSearchConfig: " + strT, null);
                kotlin.jvm.internal.o.d(strT);
                JSONObject jSONObjectF = ii4.a.f(strT);
                String strOptString5 = jSONObjectF != null ? jSONObjectF.optString("cache_key", "") : null;
                if (strOptString5 != null) {
                    str4 = strOptString5;
                }
                m2.j("MicroMsg.FTSGlobalTeachHotSearchDataSource", "extractAndSaveConfigInfo: refreshCacheKey=false, keeping existing cache_key: ".concat(str4), null);
            }
            c cVar = c.f290355a;
            JSONObject jSONObjectA = cVar.a();
            if (jSONObjectA == null || (string2 = jSONObjectA.toString()) == null) {
                string2 = "{}";
            }
            JSONObject jSONObject2 = new JSONObject(string2);
            jSONObject2.put("client_expire_time", iOptInt);
            jSONObject2.put("ctx", strOptString);
            jSONObject2.put("guessTitle", string);
            jSONObject2.put("searchID", strOptString4);
            jSONObject2.put("requestId", str);
            jSONObject2.put("lastUpdateTime", System.currentTimeMillis());
            jSONObject2.put("showCount", iOptInt2);
            jSONObject2.put("refreshCanShow", z17);
            jSONObject2.put("refreshDocInfo", strOptString2);
            jSONObject2.put("refreshText", str2);
            jSONObject2.put("cache_key", str4);
            cVar.c(jSONObject2);
            m2.j("MicroMsg.FTSGlobalTeachHotSearchDataSource", "extractAndSaveConfigInfo: clientExpireTime=" + iOptInt + ", ctx=" + strOptString + ", guessTitle=" + string + ", searchId=" + strOptString4 + ", requestId=" + str + ", cacheKey=" + str4 + ", refreshCacheKey=" + z16, null);
        } catch (Exception e16) {
            m2.e("MicroMsg.FTSGlobalTeachHotSearchDataSource", "extractAndSaveConfigInfo error", e16);
        }
    }

    public final void b(String json) {
        r rVar;
        r rVar2;
        kotlin.jvm.internal.o.g(json, "json");
        long jCurrentTimeMillis = System.currentTimeMillis();
        WeakReference weakReference = f290461b;
        if (weakReference != null && (rVar2 = (r) weakReference.get()) != null) {
            q qVar = ((p) rVar2).f290439a;
            qVar.f290452k = jCurrentTimeMillis;
            m2.j("MicroMsg.FTSGlobalTeachHotSearchData", "[ftshotsearch] Response received at " + jCurrentTimeMillis + ", duration: " + (jCurrentTimeMillis - qVar.f290451j) + "ms", null);
        }
        m2.j("MicroMsg.FTSGlobalTeachHotSearchDataSource", "[ftshotword] handleNetworkResponse: jsonLength=" + json.length() + ", responseTime=" + jCurrentTimeMillis, null);
        try {
            m2.j("MicroMsg.FTSGlobalTeachHotSearchDataSource", "[ftshotword] handleNetworkResponse: json=".concat(json), null);
            d(json);
            m2.j("MicroMsg.FTSGlobalTeachHotSearchDataSource", "[ftshotword] handleNetworkResponse: success", null);
        } catch (Exception e16) {
            m2.e("MicroMsg.FTSGlobalTeachHotSearchDataSource", "[ftshotword] handleNetworkResponse error", e16);
            WeakReference weakReference2 = f290461b;
            if (weakReference2 != null && (rVar = (r) weakReference2.get()) != null) {
                ((p) rVar).a(p0.f327427d, null);
            }
            f290461b = null;
        }
    }

    public final List c(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONArray jSONArrayOptJSONArray;
        String str;
        int iOptInt;
        String str2;
        JSONObject jSONObjectOptJSONObject3;
        p0 p0Var = p0.f327427d;
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("data");
            if (jSONArrayOptJSONArray2 == null || (jSONObjectOptJSONObject = jSONArrayOptJSONArray2.optJSONObject(0)) == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("guessInfo")) == null || (jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("items")) == null) {
                return p0Var;
            }
            int length = jSONArrayOptJSONArray.length();
            for (int i16 = 0; i16 < length; i16++) {
                JSONObject jSONObjectOptJSONObject4 = jSONArrayOptJSONArray.optJSONObject(i16);
                if (jSONObjectOptJSONObject4 != null) {
                    String strOptString = jSONObjectOptJSONObject4.optString("word", "");
                    String strOptString2 = jSONObjectOptJSONObject4.optString("query", "");
                    String strOptString3 = jSONObjectOptJSONObject4.optString("docInfo", "");
                    int iOptInt2 = jSONObjectOptJSONObject4.optInt("type", 0);
                    JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject4.optJSONObject("imgInfo");
                    if (jSONObjectOptJSONObject5 != null) {
                        String strOptString4 = jSONObjectOptJSONObject5.optString("url", "");
                        kotlin.jvm.internal.o.f(strOptString4, "optString(...)");
                        iOptInt = jSONObjectOptJSONObject5.optInt("iconType", 0);
                        str = strOptString4;
                    } else {
                        str = "";
                        iOptInt = 0;
                    }
                    JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject4.optJSONArray("tag");
                    if (jSONArrayOptJSONArray3 == null || jSONArrayOptJSONArray3.length() <= 0 || (jSONObjectOptJSONObject3 = jSONArrayOptJSONArray3.optJSONObject(0)) == null) {
                        str2 = "";
                    } else {
                        String strOptString5 = jSONObjectOptJSONObject3.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE, "");
                        kotlin.jvm.internal.o.f(strOptString5, "optString(...)");
                        str2 = strOptString5;
                    }
                    kotlin.jvm.internal.o.d(strOptString);
                    if (strOptString.length() > 0) {
                        j0 j0Var = k0.f290424h;
                        kotlin.jvm.internal.o.d(strOptString2);
                        kotlin.jvm.internal.o.d(strOptString3);
                        arrayList.add(j0Var.a(strOptString, strOptString2, str2, strOptString3, iOptInt2, str, iOptInt));
                    }
                }
            }
            return arrayList;
        } catch (Exception e16) {
            m2.e("MicroMsg.FTSGlobalTeachHotSearchDataSource", "parse hot search json error", e16);
            return p0Var;
        }
    }

    public final void d(String json) {
        r rVar;
        r rVar2;
        kotlin.jvm.internal.o.g(json, "json");
        boolean z16 = true;
        if (json.length() == 0) {
            m2.e("MicroMsg.FTSGlobalTeachHotSearchDataSource", "saveSearchGuideResponse: json is empty", null);
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(json);
            c cVar = c.f290355a;
            cVar.d(json);
            String str = f290463d;
            if (f290462c != 0) {
                z16 = false;
            }
            Context context = a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            a(jSONObject, context, str, z16);
            List listC = c(jSONObject);
            m2.j("MicroMsg.FTSGlobalTeachHotSearchDataSource", "saveSearchGuideResponse: parsed " + listC.size() + " hot search items", null);
            JSONObject jSONObjectA = cVar.a();
            WeakReference weakReference = f290461b;
            if (weakReference != null && (rVar2 = (r) weakReference.get()) != null) {
                ((p) rVar2).a(listC, jSONObjectA);
            }
            f290461b = null;
        } catch (Exception e16) {
            m2.e("MicroMsg.FTSGlobalTeachHotSearchDataSource", "saveSearchGuideResponse error", e16);
            WeakReference weakReference2 = f290461b;
            if (weakReference2 != null && (rVar = (r) weakReference2.get()) != null) {
                ((p) rVar).a(p0.f327427d, null);
            }
            f290461b = null;
        }
    }

    public final List e(int i16) {
        if (i16 != 1) {
            c cVar = c.f290355a;
            JSONObject jSONObjectA = cVar.a();
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jOptLong = jSONObjectA != null ? jSONObjectA.optLong("lastUpdateTime", 0L) : 0L;
            int iOptInt = jSONObjectA != null ? jSONObjectA.optInt("client_expire_time", 600) : 600;
            int iOptInt2 = jSONObjectA != null ? jSONObjectA.optInt("showCount", 4) : 4;
            long j16 = iOptInt * 1000;
            long j17 = jCurrentTimeMillis - jOptLong;
            List listI0 = p0.f327427d;
            if (j17 > j16) {
                m2.j("MicroMsg.FTSGlobalTeachHotSearchDataSource", "[ftshotword] cache expired, need refresh", null);
            } else {
                try {
                    String strB = cVar.b();
                    if (!(strB instanceof String)) {
                        strB = null;
                    }
                    if (!(strB == null || strB.length() == 0)) {
                        List listC = c(new JSONObject(strB));
                        if (!listC.isEmpty()) {
                            listI0 = ph5.n0.I0(listC, iOptInt2);
                        }
                    }
                } catch (Exception e16) {
                    m2.e("MicroMsg.FTSGlobalTeachHotSearchDataSource", "tryGetFromMMKV parse json error", e16);
                }
            }
            if (!listI0.isEmpty()) {
                m2.j("MicroMsg.FTSGlobalTeachHotSearchDataSource", "[ftshotword] tryGetFromCache: hit MMKV cache, returning " + listI0.size() + " items", null);
                return listI0;
            }
        }
        m2.j("MicroMsg.FTSGlobalTeachHotSearchDataSource", "[ftshotword] tryGetFromCache: cache miss or actionType=1", null);
        return null;
    }
}
