package sh4;

import android.content.Context;
import android.util.Base64;
import android.util.Pair;
import android.webkit.JavascriptInterface;
import bv4.n0;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.feature.emoji.api.p5;
import com.tencent.mm.feature.emoji.api.p6;
import com.tencent.mm.feature.emoji.t3;
import com.tencent.mm.feature.emoji.z;
import com.tencent.mm.feature.emoji.z3;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.newtips.model.q;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.storage.r4;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.r7;
import com.tencent.mm.vfs.w6;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import h90.h1;
import h90.w0;
import i90.r0;
import i90.x0;
import java.io.File;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import kotlin.jvm.internal.o;
import mh4.g1;
import mh4.l2;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import rg0.j1;
import th4.p;
import ti4.y;
import vk5.d0;
import wq4.ae3;
import wq4.ef0;
import wq4.xj5;

/* loaded from: classes9.dex */
public final class d extends y {

    /* renamed from: h */
    public com.tencent.mm.plugin.gif.a f356480h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(p uiComponent) {
        super(uiComponent);
        o.g(uiComponent, "uiComponent");
    }

    @Override // vh4.j
    public String c(String str) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        try {
            JSONObject jSONObject = new JSONObject(str);
            Method method = d.class.getMethod(jSONObject.getString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME), String.class);
            method.setAccessible(true);
            Object objInvoke = method.invoke(this, jSONObject.getJSONObject("params").toString());
            o.e(objInvoke, "null cannot be cast to non-null type kotlin.String");
            return (String) objInvoke;
        } catch (Exception unused) {
            String string = f().toString();
            o.f(string, "toString(...)");
            return string;
        }
    }

    @JavascriptInterface
    public final String createEmoticonStream(String str) throws JSONException {
        boolean z16;
        m2.j("MicroMsg.WebSearch.BaseWebSearchJSApi", "emoticonRecentSend: " + str, null);
        String string = f().toString();
        o.f(string, "toString(...)");
        if (str == null) {
            return string;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            try {
                z16 = true;
                if (!jSONObject.has("key")) {
                    z16 = false;
                }
            } catch (Exception e16) {
                m2.m("safeGetString", "", e16);
            }
            String string2 = z16 ? jSONObject.getString("key") : null;
            if (string2 == null) {
                string2 = "default";
            }
            r7 r7Var = q7.f199827a;
            r6 r6VarI0 = vj0.b.i0("SearchEmoji");
            if (!r6VarI0.m()) {
                r6VarI0.H();
            }
            String outputPath = r6VarI0.o() + '/' + string2 + ".gif";
            long j16 = jSONObject.getLong("duration");
            int i16 = jSONObject.getInt("width");
            int i17 = jSONObject.getInt("height");
            ((z) ((p5) n0.c(p5.class))).getClass();
            o.g(outputPath, "outputPath");
            com.tencent.mm.plugin.gif.p pVar = new com.tencent.mm.plugin.gif.p(outputPath, i16, i17, j16);
            this.f356480h = pVar;
            if (pVar.init()) {
                return g().toString();
            }
            m2.e("MicroMsg.WebSearch.BaseWebSearchJSApi", "init gifEncoder failed", null);
            return string;
        } catch (Exception e17) {
            m2.e("MicroMsg.WebSearch.BaseWebSearchJSApi", oh5.a.b(e17), null);
            return string;
        }
    }

    @JavascriptInterface
    public final String emoticonImg(String str) throws JSONException {
        m2.j("MicroMsg.WebSearch.BaseWebSearchJSApi", "emoticonImg: " + str, null);
        if (str == null) {
            return "emoticonImg:failed";
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObject2 = new JSONObject();
            String strOptString = jSONObject.optString("md5");
            if (!(strOptString == null || strOptString.length() == 0)) {
                com.tencent.mm.feature.emoji.api.r6 r6Var = (com.tencent.mm.feature.emoji.api.r6) n0.c(com.tencent.mm.feature.emoji.api.r6.class);
                o.d(strOptString);
                String strI = w6.i(((z3) r6Var).aa(strOptString), false);
                return jSONObject2.put("retCode", 0).put("url", "weixin://fts/emoji?path=" + strI).toString();
            }
        } catch (Exception unused) {
        }
        return "emoticonImg:failed";
    }

    @JavascriptInterface
    public final String emoticonRecentSend(String str) {
        LinkedList linkedListDa;
        LinkedList linkedListDa2;
        m2.j("MicroMsg.WebSearch.BaseWebSearchJSApi", "emoticonRecentSend: " + str, null);
        if (str == null) {
            return "emoticonRecentSend:failed";
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt("operation", 0);
            com.tencent.mm.feature.emoji.api.r6 r6Var = (com.tencent.mm.feature.emoji.api.r6) n0.c(com.tencent.mm.feature.emoji.api.r6.class);
            JSONObject jSONObject2 = new JSONObject();
            if (iOptInt == 1) {
                String strOptString = jSONObject.optString("md5");
                if (strOptString == null || strOptString.length() == 0) {
                    return "emoticonRecentSend:failed";
                }
                o.d(strOptString);
                z3 z3Var = (z3) r6Var;
                z3Var.getClass();
                synchronized (z3Var.da()) {
                    linkedListDa = z3Var.da();
                }
                return jSONObject2.put("isInList", linkedListDa.contains(strOptString) ? 1 : 0).toString();
            }
            if (iOptInt == 2) {
                JSONArray jSONArray = new JSONArray();
                z3 z3Var2 = (z3) r6Var;
                synchronized (z3Var2.da()) {
                    linkedListDa2 = z3Var2.da();
                }
                Iterator it = linkedListDa2.iterator();
                while (it.hasNext()) {
                    jSONArray.put((String) it.next());
                }
                return g().put("md5InOrder", jSONArray.toString()).toString();
            }
            if (iOptInt != 3) {
                if (iOptInt != 4) {
                    return "emoticonRecentSend:ok";
                }
                z3 z3Var3 = (z3) r6Var;
                synchronized (z3Var3.da()) {
                    z3Var3.da().clear();
                    r4.f().e().f376157d.delete("GetEmotionListCache", "reqType=?", new String[]{"cache_type_send_list"});
                }
                return "emoticonRecentSend:ok";
            }
            String strOptString2 = jSONObject.optString("md5");
            if (strOptString2 == null || strOptString2.length() == 0) {
                return "emoticonRecentSend:failed";
            }
            o.d(strOptString2);
            z3 z3Var4 = (z3) r6Var;
            z3Var4.getClass();
            synchronized (z3Var4.da()) {
                z3Var4.da().remove(strOptString2);
                z3Var4.fa(z3Var4.da());
            }
            return "emoticonRecentSend:ok";
        } catch (Exception unused) {
            return "emoticonRecentSend:failed";
        }
        return "emoticonRecentSend:failed";
    }

    @JavascriptInterface
    public final String endEmoticonStream(String str) throws Throwable {
        com.tencent.mm.plugin.gif.a aVar;
        boolean z16;
        m2.j("MicroMsg.WebSearch.BaseWebSearchJSApi", "endEmoticonStream: " + str, null);
        String string = f().toString();
        o.f(string, "toString(...)");
        if (str == null || (aVar = this.f356480h) == null) {
            return string;
        }
        try {
            o.d(aVar);
            if (!((com.tencent.mm.plugin.gif.p) aVar).b()) {
                return string;
            }
            JSONObject jSONObject = new JSONObject(str);
            try {
                z16 = true;
                if (!jSONObject.has("key")) {
                    z16 = false;
                }
            } catch (Exception e16) {
                m2.m("safeGetString", "", e16);
            }
            String string2 = z16 ? jSONObject.getString("key") : null;
            if (string2 == null) {
                string2 = "default";
            }
            r7 r7Var = q7.f199827a;
            String str2 = vj0.b.i0("SearchEmoji").o() + '/' + string2 + ".gif";
            byte[] bArrO = w6.O(str2, 0, -1);
            String strB = z2.b(bArrO);
            o.f(strB, "getMD5String(...)");
            JSONObject jSONObjectG = g();
            int length = bArrO.length;
            jSONObjectG.put("md5", strB);
            jSONObjectG.put("size", length);
            jSONObjectG.put(ConstantsKinda.INTENT_LITEAPP_PATH, str2);
            return jSONObjectG.toString();
        } catch (Exception e17) {
            m2.e("MicroMsg.WebSearch.BaseWebSearchJSApi", oh5.a.b(e17), null);
            return string;
        }
    }

    @JavascriptInterface
    public final String enterEmojiStore(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt("searchScene", 24);
            m2.j("MicroMsg.WebSearch.BaseWebSearchJSApi", "searchScene = %s, requestObj = %s.", Integer.valueOf(iOptInt), jSONObject);
            vj.z zVar = new vj.z();
            zVar.f383100g = iOptInt;
            zVar.f383170a = 13;
            zVar.f383101h = 17;
            String strOptString = jSONObject.optString("talker");
            if (!x8.K0(strOptString)) {
                o.d(strOptString);
                zVar.f383102i = strOptString;
            }
            p6 p6Var = (p6) n0.c(p6.class);
            if (p6Var == null) {
                m2.e("MicroMsg.WebSearch.BaseWebSearchJSApi", "unable to get emoticon liteapp feature service", null);
            } else {
                p pVarU = u();
                ((t3) p6Var).aa(pVarU != null ? pVarU.I() : null, zVar);
            }
            g0.INSTANCE.c(12065, 9);
            String string = g().toString();
            o.f(string, "toString(...)");
            return string;
        } catch (Exception unused) {
            String string2 = f().toString();
            o.f(string2, "toString(...)");
            return string2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JavascriptInterface
    public final String enterKeyboardPlugin(String str) throws JSONException {
        String str2;
        try {
            m2.j("MicroMsg.WebSearch.BaseWebSearchJSApi", "enterKeyboardPlugin onClick", null);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 5);
                ((i60.m) ((j60.p) n0.c(j60.p.class))).getClass();
                Pair pairC = jc3.i.ga().c(new nc3.c(48));
                if (pairC.first == q.MMNEWTIPS_SHOWTYPE_REDPOINT && pairC.second != null) {
                    jSONObject.put("redDot", 1);
                }
                n nVar = n.f356494a;
                nVar.c();
                m mVarB = nVar.b();
                if (mVarB == null || (str2 = mVarB.f356489a) == null) {
                    str2 = "";
                }
                jSONObject.put("wording", str2);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("wetype", jSONObject);
                m2.j("MicroMsg.WebSearch.BaseWebSearchJSApi", "query:%s", jSONObject2.toString());
                x0 x0Var = (x0) n0.c(x0.class);
                Context context = a3.f181960a;
                o.f(context, "getContext(...)");
                String string = jSONObject2.toString();
                o.f(string, "toString(...)");
                ((h1) x0Var).Fa(context, string);
                ((w0) ((r0) n0.c(r0.class))).aa(7, str2, Integer.valueOf((x8.K0(str) || o.b(str, "{}")) ? 0 : new JSONObject(str).optBoolean("hasRedDot")), 1);
            } catch (JSONException e16) {
                m2.n("MicroMsg.WebSearch.BaseWebSearchJSApi", e16, "", new Object[0]);
            }
            com.tencent.mm.sdk.platformtools.r4.H("mmkv_wetype_scene_emoji_search").putBoolean("mmkv_key_scene_emoji_search_config_has_click", true);
            ((i60.m) ((j60.p) n0.c(j60.p.class))).getClass();
            jc3.i.ga().a(48);
            String string2 = g().toString();
            o.f(string2, "toString(...)");
            return string2;
        } catch (Exception unused) {
            String string3 = f().toString();
            o.f(string3, "toString(...)");
            return string3;
        }
    }

    @JavascriptInterface
    public final String getCurrentSearchInputQuery(String str) throws JSONException {
        String strC4;
        m2.j("MicroMsg.WebSearch.BaseWebSearchJSApi", "getCurrentSearchInputQuery: " + str, null);
        try {
            p pVarU = u();
            if (pVarU != null && (strC4 = pVarU.c4()) != null) {
                JSONObject jSONObjectG = g();
                jSONObjectG.put("query", strC4);
                String string = jSONObjectG.toString();
                o.f(string, "toString(...)");
                return string;
            }
        } catch (Exception unused) {
        }
        String string2 = f().toString();
        o.f(string2, "toString(...)");
        return string2;
    }

    @JavascriptInterface
    public final String openSearchWebView(String str) {
        ef0 ef0Var;
        String str2;
        String str3 = "";
        m2.j("MicroMsg.WebSearch.BaseWebSearchJSApi", "openSearchWebView " + str, null);
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("query");
            int iOptInt = jSONObject.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
            int iOptInt2 = jSONObject.optInt("type", 0);
            int iOptInt3 = jSONObject.optInt("subType", 0);
            String strOptString2 = jSONObject.optString("searchId", "");
            String strOptString3 = jSONObject.optString("sessionId", "");
            int iOptInt4 = jSONObject.optInt("actionType", 0);
            String strOptString4 = jSONObject.optString("extParams", "");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("nativeConfig");
            if (jSONObjectOptJSONObject != null) {
                jSONObjectOptJSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
            }
            if (iOptInt4 == 3) {
                Map mapC = l2.c(iOptInt, false, iOptInt2, strOptString4);
                HashMap map = (HashMap) mapC;
                map.put("query", strOptString);
                map.put("searchId", strOptString2);
                map.put("subType", String.valueOf(iOptInt3));
                map.put("sessionId", strOptString3);
                map.put("subSessionId", l2.f(iOptInt));
                ef0 ef0Var2 = new ef0();
                p pVarU = u();
                if (pVarU != null && (ef0Var = (ef0) pVarU.o4()) != null && (str2 = ef0Var.f398158o) != null) {
                    str3 = str2;
                }
                ef0Var2.f398158o = str3;
                ef0Var2.f398153g = g.f356484a.a(mapC);
                ef0Var2.f398155i = strOptString;
                ef0Var2.f398152f = iOptInt;
                ef0Var2.f398150d = strOptString2;
                ef0Var2.f398151e = strOptString3;
                ef0Var2.f398154h = l2.f(iOptInt);
                p pVarU2 = u();
                if (pVarU2 != null) {
                    pVarU2.D5(ef0Var2);
                }
            }
            return g().toString();
        } catch (Exception unused) {
            return f().toString();
        }
    }

    @JavascriptInterface
    public final String sendEmoticonStream(String str) {
        m2.j("MicroMsg.WebSearch.BaseWebSearchJSApi", "sendEmoticonStream: " + str, null);
        String string = f().toString();
        o.f(string, "toString(...)");
        if (str != null && this.f356480h != null) {
            try {
                String strOptString = new JSONObject(str).optString("images");
                o.d(strOptString);
                vk5.f fVar = new vk5.f((vk5.g) d0.h(d0.n(d0.h(wk5.n0.d0(strOptString, new String[]{","}, false, 0, 6, null), a.f356477d), b.f356478d), c.f356479d));
                while (fVar.hasNext()) {
                    byte[] bArr = (byte[]) fVar.next();
                    com.tencent.mm.plugin.gif.a aVar = this.f356480h;
                    o.d(aVar);
                    ((com.tencent.mm.plugin.gif.p) aVar).a(bArr, 500L);
                }
                return g().toString();
            } catch (Exception e16) {
                m2.e("MicroMsg.WebSearch.BaseWebSearchJSApi", oh5.a.b(e16), null);
            }
        }
        return string;
    }

    @JavascriptInterface
    public final String setRecommendSearchHint(String params) {
        o.g(params, "params");
        m2.j("MicroMsg.WebSearch.BaseWebSearchJSApi", "setRecommendSearchHint: ".concat(params), null);
        try {
            if (x8.K0(params) || o.b(params, "{}")) {
                String string = f().toString();
                o.f(string, "toString(...)");
                return string;
            }
            JSONObject jSONObject = new JSONObject(params);
            p pVarU = u();
            if (pVarU != null) {
                String strOptString = jSONObject.optString("recommendSearchHint");
                o.f(strOptString, "optString(...)");
                pVarU.S1(strOptString);
            }
            String string2 = g().toString();
            o.f(string2, "toString(...)");
            return string2;
        } catch (Exception unused) {
            String string3 = f().toString();
            o.f(string3, "toString(...)");
            return string3;
        }
    }

    @JavascriptInterface
    public final String setSearchTagResult(String str) {
        h hVarD;
        JSONArray jSONArrayOptJSONArray;
        InputStream inputStreamF = null;
        m2.j("MicroMsg.WebSearch.BaseWebSearchJSApi", "setSearchTagResult " + str, null);
        if (str == null) {
            return f().toString();
        }
        p pVarU = u();
        if (pVarU != null && (hVarD = pVarU.d()) != null) {
            try {
                g1 g1Var = hVarD.f356485i;
                if (g1Var != null) {
                    j1.d().d(g1Var);
                    hVarD.f356485i = null;
                }
                JSONObject jSONObject = new JSONObject(str);
                ae3 ae3Var = new ae3();
                ae3Var.f394696d = jSONObject.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
                ae3Var.f394697e = jSONObject.optString("sessionId", "");
                ae3Var.f394698f = jSONObject.optString("requestId", "");
                ae3Var.f394699g = jSONObject.optString("searchId", "");
                ae3Var.f394701i = jSONObject.optString("query", "");
                ae3Var.f394702m = jSONObject.optString("content", "");
                ae3Var.f394700h = jSONObject.optInt("h5Version", 0);
                JSONObject jSONObject2 = new JSONObject(jSONObject.optString("content"));
                int iOptInt = jSONObject2.optInt("type");
                if ((iOptInt == 128 || iOptInt == 256) && (jSONArrayOptJSONArray = jSONObject2.optJSONArray("items")) != null && jSONArrayOptJSONArray.length() > 0) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0);
                    xj5 xj5Var = new xj5();
                    xj5Var.f414388e = jSONObjectOptJSONObject.optInt("type");
                    xj5Var.f414387d = jSONObjectOptJSONObject.optString("md5");
                    xj5Var.f414398r = jSONObjectOptJSONObject.optString("encryptUrl");
                    xj5Var.f414399s = jSONObjectOptJSONObject.optString("aesKey");
                    xj5Var.f414391h = jSONObjectOptJSONObject.optString("designerId");
                    xj5Var.f414389f = jSONObjectOptJSONObject.optString("productID");
                    xj5Var.f414392i = jSONObjectOptJSONObject.optString("activityId");
                    xj5Var.f414390g = jSONObjectOptJSONObject.optString("thumb");
                    xj5Var.f414389f = jSONObjectOptJSONObject.optString("productID");
                    try {
                    } catch (Exception e16) {
                        m2.m("safeGetString", "", e16);
                    }
                    String string = jSONObjectOptJSONObject.has("base64Img") ? jSONObjectOptJSONObject.getString("base64Img") : null;
                    byte[] bArrDecode = string != null ? Base64.decode(string, 0) : null;
                    String strOptString = jSONObjectOptJSONObject.optString("emoticonFilePath");
                    o.d(strOptString);
                    if ((strOptString.length() > 0) && new File(strOptString).exists()) {
                        try {
                            inputStreamF = w6.F(strOptString);
                        } catch (Exception unused) {
                        }
                        if (inputStreamF != null) {
                            bArrDecode = ai5.a.c(inputStreamF);
                        }
                    }
                    hVarD.k().a6(xj5Var, ae3Var, bArrDecode);
                } else {
                    g1 g1Var2 = new g1(ae3Var, hVarD.a());
                    j1.d().g(g1Var2);
                    hVarD.f356485i = g1Var2;
                    p pVarK = hVarD.k();
                    String RequestId = ae3Var.f394698f;
                    o.f(RequestId, "RequestId");
                    pVarK.E(RequestId);
                }
            } catch (Exception unused2) {
            }
        }
        return g().toString();
    }

    public final p u() {
        vh4.c cVar = this.f381850a;
        if (cVar instanceof p) {
            return (p) cVar;
        }
        return null;
    }
}
