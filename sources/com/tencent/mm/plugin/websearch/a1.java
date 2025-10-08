package com.tencent.mm.plugin.websearch;

import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.repairer.config.search.RepairerConfigAppSearchNewStyle;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import mh4.d2;
import mh4.e2;
import mh4.l2;
import org.json.JSONException;
import org.json.JSONObject;
import xb0.p3;
import yb0.a3;

/* loaded from: classes9.dex */
public class a1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d2 f171449d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d1 f171450e;

    public a1(d1 d1Var, d2 d2Var) {
        this.f171450e = d1Var;
        this.f171449d = d2Var;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException, NumberFormatException {
        int iD1;
        String str;
        String strEncode;
        Object obj;
        long jCurrentTimeMillis;
        Map map;
        if (!o1.g(0)) {
            m2.e("MicroMsg.WebSearch.StartWebSearchService", "fts h5 template not avail", null);
            return;
        }
        d2 d2Var = this.f171449d;
        m2.j("MicroMsg.WebSearch.StartWebSearchService", "startWebSearch, scene: %s, query: %s, parentSearchId: %s", Integer.valueOf(d2Var.f305076b), d2Var.f305078d, d2Var.f305093s);
        d1 d1Var = this.f171450e;
        d1Var.getClass();
        if (d2Var.f305081g != null && (map = d2Var.f305096v) != null && ((HashMap) map).size() > 0) {
            JSONObject jSONObject = new JSONObject();
            try {
                for (Map.Entry entry : ((HashMap) map).entrySet()) {
                    jSONObject.put((String) entry.getKey(), entry.getValue());
                }
                ((HashMap) d2Var.f305081g).put("extClientParams", Uri.encode(jSONObject.toString()));
            } catch (JSONException e16) {
                m2.m("MicroMsg.WebSearch.StartWebSearchService", "", e16);
            }
        }
        Map map2 = d2Var.f305096v;
        if (map2 != null && d2Var.f305083i) {
            if (!TextUtils.isEmpty((CharSequence) ((HashMap) map2).get("exposedFingerWord")) || !TextUtils.isEmpty((CharSequence) ((HashMap) d2Var.f305096v).get("matchedFingerWord"))) {
                d2Var.f305083i = false;
            }
            if (d2Var.f305076b == 77) {
                d2Var.f305083i = false;
            }
        }
        String strValueOf = String.valueOf(System.currentTimeMillis());
        String strF = l2.f(d2Var.f305076b);
        Map map3 = d2Var.f305081g;
        if (map3 != null) {
            iD1 = x8.D1((String) ((HashMap) map3).get("chatSearch"), 0);
            str = (String) ((HashMap) d2Var.f305081g).get("reqKey");
        } else {
            iD1 = 0;
            str = null;
        }
        if (!x8.K0(d2Var.f305098x)) {
            strEncode = Uri.encode(d2Var.f305098x);
        } else if (x8.K0(d2Var.f305093s)) {
            strEncode = "";
        } else {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("parentSearchID", d2Var.f305093s);
            } catch (Exception unused) {
            }
            strEncode = Uri.encode(jSONObject2.toString());
        }
        if (d2Var.f305097w) {
            m2.j("MicroMsg.WebSearch.StartWebSearchService", "preload web search data", null);
            HashMap map4 = new HashMap(d2Var.f305081g);
            if (!x8.K0(d2Var.f305098x)) {
                try {
                    JSONObject jSONObject3 = new JSONObject(d2Var.f305098x);
                    Iterator<String> itKeys = jSONObject3.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        map4.put(next, jSONObject3.optString(next, ""));
                    }
                } catch (Exception unused2) {
                }
            }
            if (!x8.K0(d2Var.f305099y)) {
                map4.put("extReqParams", d2Var.f305099y);
            }
            map4.put("isHomePage", Objects.equals(Boolean.valueOf(d2Var.f305080f), Boolean.TRUE) ? "1" : "0");
            obj = "parentSearchID";
            l2.n(strValueOf, d2Var.f305079e, strF, d2Var.f305078d, d2Var.f305076b, "", -1, d2Var.f305077c, d2Var.f305093s, iD1, str, map4);
        } else {
            obj = "parentSearchID";
        }
        Map mapD = l2.d(d2Var.f305076b, d2Var.f305080f, d2Var.f305077c, strEncode, "", d2Var.f305079e, d2Var.f305078d, "", strF, "", strValueOf);
        Map map5 = d2Var.f305081g;
        if (map5 != null) {
            ((HashMap) mapD).putAll(map5);
        }
        try {
            ((HashMap) mapD).put("query", eo.r0.b(d2Var.f305078d, rv.f32703b));
        } catch (Exception unused3) {
            ((HashMap) mapD).put("query", d2Var.f305078d);
        }
        HashMap map6 = (HashMap) mapD;
        map6.put("sessionId", d2Var.f305079e);
        map6.put(obj, d2Var.f305093s);
        if (!ym5.l.e(d2Var.f305074J)) {
            map6.put("thirdExtParam", eo.r0.a(d2Var.f305074J));
        }
        d1Var.getClass();
        if (d2Var.H) {
            try {
                String str2 = (String) map6.get("pRequestId");
                Objects.requireNonNull(str2);
                jCurrentTimeMillis = Long.parseLong(str2);
            } catch (NullPointerException | NumberFormatException e17) {
                m2.e("MicroMsg.WebSearch.StartWebSearchService", "parse parallelRequestId failed", e17);
                jCurrentTimeMillis = 0;
            }
            if (jCurrentTimeMillis == 0) {
                jCurrentTimeMillis = System.currentTimeMillis();
                map6.put("pRequestId", String.valueOf(jCurrentTimeMillis));
            }
            m2.j("MicroMsg.WebSearch.StartWebSearchService", "[fts] prefetch search teach data, requestId=" + jCurrentTimeMillis, null);
            ((d0) ((t0) bv4.n0.c(t0.class)).Ca()).e(String.valueOf(jCurrentTimeMillis), d2Var.f305079e, d2Var.I, d2Var.f305076b, d2Var.f305077c);
        }
        String strE = l2.e(mapD, 0);
        Intent intentA = l2.a();
        intentA.putExtra("searchPlaceHolder", TextUtils.isEmpty(d2Var.f305100z) ? "" : d2Var.f305100z);
        intentA.putExtra("ftsType", d2Var.f305077c);
        intentA.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, d2Var.f305091q);
        intentA.putExtra("ftsbizscene", d2Var.f305076b);
        intentA.putExtra("ftsQuery", d2Var.f305078d);
        intentA.putExtra("ftsInitToSearch", !TextUtils.isEmpty(d2Var.f305078d) || d2Var.f305082h);
        intentA.putExtra("sessionId", d2Var.f305079e);
        intentA.putExtra("subSessionId", strF);
        intentA.putExtra("rawUrl", strE);
        int i16 = d2Var.f305076b;
        d1Var.getClass();
        intentA.putExtra("key_preload_biz", 4);
        intentA.putExtra("key_weapp_url", d1.aa(d1Var, 22, d2Var.f305079e));
        intentA.putExtra("hideSearchInput", d2Var.f305083i);
        intentA.putExtra("hideSearchInputBackgroundRes", d2Var.f305087m);
        intentA.putExtra("fts_need_sos_edittext_tobe_touch_only", d2Var.f305095u);
        intentA.putExtra("key_back_btn_type", d2Var.f305088n);
        intentA.putExtra("key_hide_shadow_view", d2Var.f305090p);
        intentA.putExtra("first_page_result", d2Var.f305092r);
        intentA.putExtra("fts_float_ball_key", d2Var.E);
        if (!d2Var.E.isEmpty()) {
            xh1.m.b(d2Var.f305075a, intentA, true);
        }
        intentA.putExtra("fts_multi_task_info", d2Var.F);
        intentA.putExtra("key_multi_task_common_info", d2Var.G);
        d2Var.getClass();
        int i17 = d2Var.f305089o;
        if (i17 != Integer.MAX_VALUE) {
            intentA.putExtra("customize_status_bar_color", i17);
        }
        intentA.putExtra("key_load_js_without_delay", true);
        intentA.putExtra("ftsneedkeyboard", d2Var.A);
        intentA.putExtra("forceUseThemeMode", d2Var.f305086l);
        if (d2Var.f305094t) {
            intentA.addFlags(67108864);
        }
        if ((d2Var.f305076b == 14 && qy1.d.g().c(new RepairerConfigAppSearchNewStyle()) == 1) || d2Var.f305085k) {
            intentA.putExtra("key_back_and_clear_query", true);
        }
        if (d2Var.f305084j) {
            intentA.putExtra("hideSearchInput", true);
            intentA.putExtra("hideSearchTitle", true);
        }
        ((p3) ((a3) bv4.n0.c(a3.class))).aa(d2Var.f305075a, intentA, d2Var.B, false);
        d1.da(d1Var, d2Var.f305076b);
        e2.a(d2Var.f305076b, d2Var.f305079e, strF, d2Var.f305080f, d2Var.f305078d, d2Var.f305077c, "", false, "");
    }
}
