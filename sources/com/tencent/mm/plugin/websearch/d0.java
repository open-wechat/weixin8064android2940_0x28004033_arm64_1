package com.tencent.mm.plugin.websearch;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.mm.plugin.webview.ui.tools.jsapi.h8;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.d2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import mh4.i2;
import mh4.v1;
import mh4.x1;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.ej6;
import wq4.gm;
import wq4.ql4;
import wq4.r27;
import wq4.rx6;
import wq4.t20;
import wq4.v66;
import wq4.wx6;
import yb0.g3;

/* loaded from: classes9.dex */
public class d0 implements com.tencent.mm.modelbase.u0, mh4.q0 {

    /* renamed from: u */
    public static final long f171491u = d2.f195381c + 500;

    /* renamed from: v */
    public static final /* synthetic */ int f171492v = 0;

    /* renamed from: e */
    public rx6 f171494e;

    /* renamed from: f */
    public rx6 f171495f;

    /* renamed from: h */
    public volatile mh4.l1 f171497h;

    /* renamed from: i */
    public long f171498i;

    /* renamed from: n */
    public final q3 f171500n;

    /* renamed from: o */
    public final mh4.u0 f171501o;

    /* renamed from: s */
    public fs2.c f171505s;

    /* renamed from: d */
    public int f171493d = 0;

    /* renamed from: g */
    public final Map f171496g = new HashMap();

    /* renamed from: m */
    public final yh4.k f171499m = new yh4.f();

    /* renamed from: p */
    public final b0 f171502p = new b0(this, null);

    /* renamed from: q */
    public final mh4.d1 f171503q = new x(this);

    /* renamed from: r */
    public final c0 f171504r = new c0(this, null);

    /* renamed from: t */
    public final es2.x f171506t = new y(this);

    public d0() {
        q3 q3Var = new q3("WebSearchLogic_worker");
        this.f171500n = q3Var;
        this.f171501o = new z0(q3Var);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:73|75|(11:77|78|123|(1:125)|(1:127)|128|136|129|(1:131)|(1:133)|134)(6:108|(4:110|(4:113|(3:142|115|145)(1:144)|143|111)|141|116)|140|117|(1:119)(1:120)|121)|87|122|123|(0)|(0)|128|136|129|(0)|(0)|134) */
    /* JADX WARN: Removed duplicated region for block: B:125:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01a0 A[Catch: JSONException -> 0x01ad, TryCatch #0 {JSONException -> 0x01ad, blocks: (B:129:0x018a, B:131:0x01a0, B:133:0x01a8), top: B:136:0x018a }] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01a8 A[Catch: JSONException -> 0x01ad, TRY_LEAVE, TryCatch #0 {JSONException -> 0x01ad, blocks: (B:129:0x018a, B:131:0x01a0, B:133:0x01a8), top: B:136:0x018a }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static org.json.JSONObject a(fs2.w r17, fs2.q r18) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 460
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.websearch.d0.a(fs2.w, fs2.q):org.json.JSONObject");
    }

    public final mh4.l1 b(Map map) throws JSONException {
        rx6 rx6Var;
        int iD = o1.d(map, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
        mh4.l1 l1Var = new mh4.l1();
        LinkedList linkedList = l1Var.f305208o;
        l1Var.f305195b = o1.e(map, "query");
        l1Var.f305196c = o1.d(map, "offset", 0);
        l1Var.f305197d = o1.d(map, "type", 0);
        l1Var.f305199f = iD;
        l1Var.f305202i = o1.e(map, "sugId");
        l1Var.f305204k = o1.d(map, "sugType", 0);
        l1Var.f305203j = o1.e(map, "prefixSug");
        l1Var.f305217x = o1.e(map, "poiInfo");
        l1Var.f305194a = o1.c(map, "isHomePage", false) ? 1 : 0;
        l1Var.f305200g = o1.e(map, "searchId");
        if (map.containsKey("sessionId")) {
            l1Var.f305215v = o1.e(map, "sessionId");
        }
        l1Var.f305201h = o1.d(map, "sceneActionType", 1);
        o1.d(map, "displayPattern", 2);
        l1Var.f305206m = o1.d(map, "sugPosition", 0);
        o1.e(map, "sugBuffer");
        l1Var.f305218y = o1.e(map, "requestId");
        l1Var.f305215v = o1.e(map, "sessionId");
        l1Var.f305216w = o1.e(map, "subSessionId");
        o1.e(map, "tagId");
        l1Var.D = o1.c(map, "fromTagSearch", false);
        try {
            JSONObject jSONObject = new JSONObject(URLDecoder.decode(o1.e(map, "extClientParams"), ProtocolPackage.ServerEncoding));
            l1Var.F = jSONObject.optString("ShareSceneId");
            l1Var.G = jSONObject.optInt("SnsContentType");
            String strOptString = jSONObject.optString("exposedFingerWord");
            String strOptString2 = jSONObject.optString("matchedFingerWord");
            if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2)) {
                t20 t20Var = new t20();
                t20Var.f410410d = "exposedFingerWord";
                t20Var.f410412f = strOptString;
                t20 t20Var2 = new t20();
                t20Var2.f410410d = "matchedFingerWord";
                t20Var2.f410412f = strOptString2;
                linkedList.add(t20Var);
                linkedList.add(t20Var2);
            }
        } catch (Throwable unused) {
        }
        String strE = o1.e(map, "extReqParams");
        if (!x8.K0(strE)) {
            try {
                JSONArray jSONArray = new JSONArray(strE);
                for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i16);
                    t20 t20Var3 = new t20();
                    t20Var3.f410410d = jSONObject2.optString("key", "");
                    t20Var3.f410411e = jSONObject2.optInt("uintValue", 0);
                    t20Var3.f410412f = jSONObject2.optString("textValue", "");
                    linkedList.add(t20Var3);
                }
            } catch (Exception e16) {
                m2.n("MicroMsg.WebSearch.FTSWebSearchLogic", e16, "commKvJSONArray", new Object[0]);
            }
        }
        String strE2 = o1.e(map, "matchUser");
        if (!x8.K0(strE2)) {
            try {
                JSONObject jSONObject3 = new JSONObject(strE2);
                ej6 ej6Var = new ej6();
                ej6Var.f398238d = jSONObject3.optString("userName");
                ej6Var.f398239e = jSONObject3.optString("matchWord");
                if (!TextUtils.isEmpty(ej6Var.f398238d)) {
                    l1Var.f305198e.add(ej6Var);
                }
            } catch (Exception e17) {
                m2.n("MicroMsg.WebSearch.FTSWebSearchLogic", e17, "matchUserJSONArray", new Object[0]);
            }
        }
        String strE3 = o1.e(map, "prefixQuery");
        if (!x8.K0(strE3)) {
            try {
                JSONArray jSONArray2 = new JSONArray(strE3);
                for (int i17 = 0; i17 < jSONArray2.length(); i17++) {
                    l1Var.f305205l.add(jSONArray2.getString(i17));
                }
            } catch (Exception e18) {
                m2.n("MicroMsg.WebSearch.FTSWebSearchLogic", e18, "prefixQueryJSONArray", new Object[0]);
            }
        }
        String strE4 = o1.e(map, "tagInfo");
        if (!x8.K0(strE4)) {
            try {
                JSONObject jSONObject4 = new JSONObject(strE4);
                v66 v66Var = new v66();
                l1Var.f305207n = v66Var;
                v66Var.f412309e = jSONObject4.optString("tagText");
                l1Var.f305207n.f412308d = jSONObject4.optInt("tagType");
                l1Var.f305207n.f412310f = jSONObject4.optString("tagExtValue");
            } catch (Exception e19) {
                m2.n("MicroMsg.WebSearch.FTSWebSearchLogic", e19, "tagInfoObj", new Object[0]);
            }
        }
        String strE5 = o1.e(map, "numConditions");
        if (!x8.K0(strE5)) {
            try {
                JSONArray jSONArray3 = new JSONArray(strE5);
                for (int i18 = 0; i18 < jSONArray3.length(); i18++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray3.optJSONObject(i18);
                    ql4 ql4Var = new ql4();
                    ql4Var.f408382e = jSONObjectOptJSONObject.optLong("from");
                    ql4Var.f408383f = jSONObjectOptJSONObject.optLong("to");
                    ql4Var.f408381d = jSONObjectOptJSONObject.optInt("field");
                    l1Var.f305209p.add(ql4Var);
                }
            } catch (Exception e26) {
                m2.n("MicroMsg.WebSearch.FTSWebSearchLogic", e26, "numConditionsArray", new Object[0]);
            }
        }
        l1Var.f305210q = x8.o1(map.get("webview_instance_id"), -1);
        l1Var.f305211r = k2.f(a3.f181960a);
        o1.d(map, "subType", 0);
        int iD2 = o1.d(map, "isWeAppMore", 0);
        l1Var.f305212s = iD2;
        if (iD2 == 1) {
            r27 r27Var = new r27();
            l1Var.f305213t = r27Var;
            r27Var.f408670d = o1.a(3);
            r27 r27Var2 = l1Var.f305213t;
            r27Var2.f408673g = vt0.l.f385984a;
            r27Var2.f408671e = o1.d(map, "subType", 0);
            r27 r27Var3 = l1Var.f305213t;
            r27Var3.f408672f = null;
            r27Var3.f408675i = l1Var.f305206m;
            Object objM = rg0.j1.u().d().m(y2.USERINFO_WXA_SEARCH_INPUT_HINT_CONTENT_ID_STRING_SYNC, null);
            if (objM != null && (objM instanceof String)) {
                l1Var.f305213t.f408674h = (String) objM;
            }
        }
        if (this.f171493d == 1) {
            l1Var.f305214u = this.f171494e;
        } else {
            l1Var.f305214u = null;
        }
        if (l1Var.f305199f == 33 && this.f171495f != null) {
            if (l1Var.f305214u == null) {
                l1Var.f305214u = new rx6();
            }
            rx6 rx6Var2 = l1Var.f305214u;
            if (rx6Var2.f409389e == null) {
                rx6Var2.f409389e = new gm();
            }
            gm gmVar = this.f171495f.f409389e;
            if (gmVar != null) {
                l1Var.f305214u.f409389e.f400042p = gmVar.f400042p;
                m2.j("MicroMsg.WebSearch.FTSWebSearchLogic", "websearch from url [%s]", gmVar.f400042p);
            }
            this.f171495f = null;
        }
        if (l1Var.f305197d == 262144 && (rx6Var = this.f171495f) != null && rx6Var.f409389e.f400039m == 1) {
            Bundle bundle = new Bundle();
            bundle.putInt("isRefresh", 1);
            bundle.putString("widgetId", o1.e(map, "widgetId"));
            l1Var.f305219z = bundle;
            l1Var.f305214u = this.f171495f;
            this.f171495f = null;
        }
        String strE6 = o1.e(map, "specialSearch");
        if (!x8.K0(strE6)) {
            try {
                JSONObject jSONObject5 = new JSONObject(strE6);
                l1Var.A = jSONObject5.optInt("type", 0);
                l1Var.B = jSONObject5.optJSONObject("params").optString("reqKey");
            } catch (Exception unused2) {
            }
        }
        l1Var.H = o1.d(map, ProviderConstants.API_COLNAME_FEATURE_VERSION, 0);
        return l1Var;
    }

    public boolean c(Map map) {
        int iO1 = x8.o1(map.get("webview_instance_id"), -1);
        String strE = o1.e(map, "requestId");
        if (o1.c(map, "isBackButtonClick", false)) {
            g3 g3Var = (g3) bv4.n0.c(g3.class);
            int iD = o1.d(map, "type", 0);
            String strE2 = o1.e(map, "query");
            ((cj4.e) g3Var).getClass();
            h8.a(iO1).K6(iD, strE2, map, true);
        } else {
            g3 g3Var2 = (g3) bv4.n0.c(g3.class);
            int iD2 = o1.d(map, "type", 0);
            String strE3 = o1.e(map, "query");
            ((cj4.e) g3Var2).getClass();
            h8.a(iO1).K6(iD2, strE3, map, false);
        }
        m2.j("MicroMsg.WebSearch.FTSWebSearchLogic", "getSearchData: %s,wid: %s,rid: %s", map.toString(), Integer.valueOf(iO1), strE);
        ((z0) this.f171501o).d(1, strE, Integer.valueOf(iO1), new v(this, map), this.f171503q);
        ((rd5.t0) rd5.t0.f344539d).g(new w(this, map));
        return false;
    }

    public boolean d(String str, String str2, String str3, String str4, int i16, String str5, String str6, int i17, int i18, int i19, String str7, String str8, Map map) throws JSONException {
        JSONArray jSONArray;
        String str9;
        HashMap map2 = new HashMap();
        map2.put("displayPattern", "2");
        map2.put("query", str4);
        map2.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "" + i16);
        map2.put("type", Integer.valueOf(i18));
        map2.put("isHomePage", "1");
        map2.put("sugId", str6);
        map2.put("sceneActionType", Integer.valueOf(i17));
        String str10 = (!x8.K0(str5) || map == null) ? str5 : (String) map.get("parentSearchID");
        if (TextUtils.isEmpty(str8)) {
            jSONArray = null;
        } else {
            try {
                jSONArray = new JSONArray(str8);
            } catch (Throwable unused) {
            }
        }
        if (jSONArray == null) {
            jSONArray = new JSONArray();
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("key", DownloadInfo.NETTYPE);
            jSONObject.put("textValue", o1.b());
            jSONArray.put(jSONObject);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("key", "currentPage");
            jSONObject2.put("textValue", 1);
            jSONArray.put(jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("key", "requestId");
            jSONObject3.put("textValue", str);
            jSONArray.put(jSONObject3);
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("key", "parentSearchID");
            jSONObject4.put("textValue", str10);
            jSONArray.put(jSONObject4);
        } catch (JSONException e16) {
            m2.n("MicroMsg.WebSearch.FTSWebSearchLogic", e16, "", new Object[0]);
        }
        if (map != null) {
            String str11 = (String) map.get("crossExtReqParams");
            if (!TextUtils.isEmpty(str11)) {
                try {
                    JSONArray jSONArray2 = new JSONArray(Uri.decode(str11));
                    for (int i26 = 0; i26 < jSONArray2.length(); i26++) {
                        JSONObject jSONObjectOptJSONObject = jSONArray2.optJSONObject(i26);
                        if (jSONObjectOptJSONObject != null) {
                            jSONArray.put(jSONObjectOptJSONObject);
                        }
                    }
                } catch (Throwable unused2) {
                }
            }
            String str12 = (String) map.get("cachePageResult");
            if (!x8.K0(str12)) {
                try {
                    JSONObject jSONObject5 = new JSONObject();
                    jSONObject5.put("key", "cachePageResult");
                    jSONObject5.put("textValue", str12);
                    jSONArray.put(jSONObject5);
                } catch (Exception unused3) {
                }
            }
        }
        if (map == null || !map.containsKey("extReqParams")) {
            map2.put("extReqParams", jSONArray.toString());
        } else {
            String str13 = (String) map.get("extReqParams");
            JSONArray jSONArray3 = new JSONArray();
            if (!TextUtils.isEmpty(str13)) {
                try {
                    JSONArray jSONArray4 = new JSONArray(str13);
                    HashMap map3 = new HashMap();
                    for (int i27 = 0; i27 < jSONArray.length(); i27++) {
                        JSONObject jSONObjectOptJSONObject2 = jSONArray.optJSONObject(i27);
                        if (jSONObjectOptJSONObject2 != null) {
                            map3.put(jSONObjectOptJSONObject2.optString("key", ""), jSONObjectOptJSONObject2);
                        }
                    }
                    for (int i28 = 0; i28 < jSONArray4.length(); i28++) {
                        JSONObject jSONObjectOptJSONObject3 = jSONArray4.optJSONObject(i28);
                        if (jSONObjectOptJSONObject3 != null) {
                            map3.put(jSONObjectOptJSONObject3.optString("key", ""), jSONObjectOptJSONObject3);
                        }
                    }
                    Iterator it = map3.keySet().iterator();
                    while (it.hasNext()) {
                        jSONArray3.put(map3.get((String) it.next()));
                    }
                    jSONArray = jSONArray3;
                } catch (Throwable th6) {
                    m2.n("MicroMsg.WebSearch.FTSWebSearchLogic", th6, "", new Object[0]);
                }
            }
            map.put("extReqParams", jSONArray.toString());
        }
        map2.put("sessionId", str2);
        map2.put("subSessionId", str3);
        map2.put("requestId", str);
        if (map != null) {
            map2.putAll(map);
        }
        m2.j("MicroMsg.WebSearch.FTSWebSearchLogic", "preGetSearchData, " + map2.toString(), null);
        mh4.l1 l1VarB = b(map2);
        if (i19 == 1 || i19 == 2) {
            l1VarB.A = i19;
        }
        if (TextUtils.isEmpty(str7)) {
            str9 = null;
        } else {
            try {
                String strDecode = URLDecoder.decode(str7);
                l1VarB.B = strDecode;
                str9 = strDecode;
            } catch (Throwable unused4) {
            }
        }
        boolean zIsEmpty = TextUtils.isEmpty(str9);
        mh4.u0 u0Var = this.f171501o;
        if (!zIsEmpty && i19 == 2) {
            m2.j("MicroMsg.WebSearch.FTSWebSearchLogic", "preGetChatSearchData:%s", str);
            mh4.l1 l1Var = new mh4.l1();
            l1Var.f305199f = 0;
            l1Var.f305218y = str;
            l1Var.A = i19;
            l1Var.B = str9;
            JSONObject jSONObject6 = new JSONObject();
            try {
                jSONObject6.put("req_key", l1Var.B);
                jSONObject6.put("action", "chatimgsearch_by_req_key");
                jSONObject6.put("sessionid64", str2);
                String string = jSONObject6.toString();
                l1Var.C = string;
                ((z0) u0Var).c(0, ((z0) u0Var).a(string));
                rg0.j1.d().g(new mh4.r1(l1Var));
            } catch (Throwable unused5) {
            }
        }
        ((z0) u0Var).c(1, str);
        this.f171502p.a(l1VarB);
        return false;
    }

    public void e(String str, String str2, String str3, int i16, int i17) {
        m2.j("MicroMsg.WebSearch.FTSWebSearchLogic", "preGetTeachSearchData requestId:%s, sessionId:%s scene:%d", str, str2, Integer.valueOf(i16));
        r0 r0VarFa = ((t0) bv4.n0.c(t0.class)).Fa();
        if (r0VarFa.b(i16, i17, true).c() && i16 != 123) {
            m2.j("MicroMsg.WebSearch.FTSWebSearchLogic", "preGetTeachSearchData cache available", null);
            return;
        }
        m2.j("MicroMsg.WebSearch.FTSWebSearchLogic", "do real preGetTeachSearchData", null);
        ((z0) this.f171501o).c(2, str);
        rg0.j1.d().a(1048, r0VarFa);
        rg0.j1.d().g(new mh4.t1(i16, i17, o1.a(0), -1, k2.f(a3.f181960a), i2.d("discoverSearchEntry").optLong("guideParam"), str, str2, str3));
    }

    /* JADX WARN: Removed duplicated region for block: B:221:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x035c A[Catch: all -> 0x037c, TRY_LEAVE, TryCatch #6 {all -> 0x037c, blocks: (B:357:0x0349, B:366:0x035c, B:363:0x0352), top: B:403:0x0349 }] */
    /* JADX WARN: Removed duplicated region for block: B:368:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x03b4  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x044e  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x0452  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x0482 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String f(mh4.p0 r21, int r22, int r23, java.lang.String r24, java.lang.String r25, java.lang.String r26, java.lang.String r27, java.lang.String r28) {
        /*
            Method dump skipped, instructions count: 1155
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.websearch.d0.f(mh4.p0, int, int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String):java.lang.String");
    }

    public Map g(String str) {
        x1 x1Var;
        HashMap map = new HashMap();
        z0 z0Var = (z0) this.f171501o;
        z0Var.getClass();
        m2.j("MicroMsg.WebSearch.PGetController", "tryGet type:%s, reqTag:%s", 1, str);
        Object obj = null;
        if (str != null && (x1Var = (x1) ((Map) ((ArrayList) z0Var.f171710b).get(1)).get(str)) != null && x1Var.f305319c) {
            obj = x1Var.f305321e;
        }
        z zVar = (z) obj;
        if (zVar != null) {
            String str2 = zVar.f171705b;
            if (!TextUtils.isEmpty(str2)) {
                map.put("data", str2);
            }
        }
        return map;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) throws JSONException {
        if (n1Var != null) {
            n1Var.getType();
        }
        if (!(n1Var instanceof mh4.a)) {
            if (n1Var instanceof mh4.b) {
                rg0.j1.d().s(n1Var.getType(), this);
                mh4.b bVar = (mh4.b) n1Var;
                if (i16 != 0 || i17 != 0) {
                    m2.j("MicroMsg.WebSearch.FTSWebSearchLogic", "net scene fail %s", bVar.f305017d);
                    ((cj4.e) ((g3) bv4.n0.c(g3.class))).Ca(bVar.f305018e, "{}");
                    return;
                } else {
                    wx6 wx6Var = ((v1) bVar).f305312h;
                    String str2 = wx6Var != null ? wx6Var.f413832f : "";
                    ((cj4.e) ((g3) bv4.n0.c(g3.class))).Ca(bVar.f305018e, x8.K0(str2) ? "{}" : str2);
                    return;
                }
            }
            return;
        }
        rg0.j1.d().s(n1Var.getType(), this);
        mh4.a aVar = (mh4.a) n1Var;
        mh4.d1 d1Var = this.f171503q;
        mh4.u0 u0Var = this.f171501o;
        if (i16 != 0 || i17 != 0) {
            m2.j("MicroMsg.WebSearch.FTSWebSearchLogic", "net scene fail %s", aVar.f305003e);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("ret", -1);
            } catch (JSONException unused) {
            }
            String string = jSONObject.toString();
            int i18 = aVar.f305002d;
            boolean z16 = aVar.f305004f == 0;
            String str3 = aVar.f305005g;
            ((z0) u0Var).b(1, str3, new z(i18, string, z16, str3, null), d1Var);
            return;
        }
        String strK = aVar.K();
        String str4 = x8.K0(strK) ? "{}" : strK;
        int iL = aVar.L();
        m2.j("MicroMsg.WebSearch.FTSWebSearchLogic", "callback %s", aVar.f305003e);
        int i19 = aVar.f305002d;
        boolean z17 = aVar.f305004f == 0;
        String str5 = aVar.f305005g;
        ((z0) u0Var).b(1, str5, new z(i19, str4, z17, str5, aVar.f305006h), d1Var);
        if (iL > 0) {
            m2.j("MicroMsg.WebSearch.FTSWebSearchLogic", "updateCode %d, need update", Integer.valueOf(iL));
            ((qw.a) ((rw.r) bv4.n0.c(rw.r.class))).aa(27);
        }
    }
}
