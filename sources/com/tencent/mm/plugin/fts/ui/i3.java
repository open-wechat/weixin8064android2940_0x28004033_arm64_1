package com.tencent.mm.plugin.fts.ui;

import android.content.Context;
import com.google.android.gms.measurement.AppMeasurement;
import com.tencent.mm.autogen.events.SearchClickBizItemEvent;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import gl.d4;
import java.util.Iterator;
import nt0.kc;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.d10;

@cv4.b
/* loaded from: classes9.dex */
public class i3 extends bv4.w implements androidx.lifecycle.m1, es2.a0 {
    public void aa(final String str, final String str2, final String str3, final int i16, final JSONObject jSONObject) {
        ((rd5.t0) rd5.t0.f344539d).h(new Runnable() { // from class: com.tencent.mm.plugin.fts.ui.i3$$a
            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                String str4;
                boolean z16 = x8.f182599a;
                String str5 = str2;
                if (str5 == null) {
                    str5 = "";
                }
                String str6 = str3;
                String str7 = str6 != null ? str6 : "";
                String username = str;
                kotlin.jvm.internal.o.g(username, "username");
                JSONObject extParmas = jSONObject;
                kotlin.jvm.internal.o.g(extParmas, "extParmas");
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    oh5.g gVar = ti4.l.f364831d;
                    String strT = ((r4) ((oh5.n) ti4.l.f364831d).getValue()).t("FTSBizClickFlow", "{}");
                    if (strT != null) {
                        JSONObject jSONObject3 = new JSONObject(strT);
                        Iterator<String> itKeys = jSONObject3.keys();
                        kotlin.jvm.internal.o.f(itKeys, "keys(...)");
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            jSONObject2.put(next, jSONObject3.opt(next));
                        }
                    }
                    JSONArray jSONArrayOptJSONArray = extParmas.optJSONArray("checkboxes");
                    JSONArray jSONArrayOptJSONArray2 = extParmas.optJSONArray("extReqParams");
                    JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject(username);
                    int i17 = i16;
                    try {
                        if (jSONObjectOptJSONObject != null) {
                            jSONObjectOptJSONObject.put(d4.COL_USERNAME, username).put("nickname", str5).put("headUrl", str7).put(AppMeasurement.Param.TIMESTAMP, kc.e()).put("type", i17);
                            if (jSONArrayOptJSONArray != null) {
                                jSONObjectOptJSONObject.put("checkboxes", jSONArrayOptJSONArray);
                            }
                            if (jSONArrayOptJSONArray2 != null) {
                                jSONObjectOptJSONObject.put("extReqParams", jSONArrayOptJSONArray2);
                            }
                        } else {
                            JSONObject jSONObjectPut = new JSONObject().put(d4.COL_USERNAME, username).put("nickname", str5).put("headUrl", str7).put(AppMeasurement.Param.TIMESTAMP, kc.e()).put("type", i17);
                            if (jSONArrayOptJSONArray != null) {
                                jSONObjectPut.put("checkboxes", jSONArrayOptJSONArray);
                            }
                            if (jSONArrayOptJSONArray2 != null) {
                                jSONObjectPut.put("extReqParams", jSONArrayOptJSONArray2);
                            }
                            jSONObject2.put(username, jSONObjectPut);
                        }
                        String string = jSONObject2.toString();
                        kotlin.jvm.internal.o.f(string, "toString(...)");
                        oh5.g gVar2 = ti4.l.f364831d;
                        str4 = "MicroMsg.FTS.FTSBizClickFlow";
                        try {
                            com.tencent.mm.sdk.platformtools.m2.j(str4, "encode: " + ((r4) ((oh5.n) ti4.l.f364831d).getValue()).A("FTSBizClickFlow", string) + ", clickInfo: " + string, null);
                        } catch (Exception e16) {
                            e = e16;
                            com.tencent.mm.sdk.platformtools.m2.n(str4, e, "addClickFlow", new Object[0]);
                        }
                    } catch (Exception e17) {
                        e = e17;
                        str4 = "MicroMsg.FTS.FTSBizClickFlow";
                    }
                } catch (Exception e18) {
                    e = e18;
                    str4 = "MicroMsg.FTS.FTSBizClickFlow";
                }
            }
        }, "FTSBizClickFlow");
    }

    public void da(js2.g gVar) {
        int i16 = gVar.f283903a;
        if (i16 == 4) {
            if (gVar.f283914l == 2097171) {
                SearchClickBizItemEvent searchClickBizItemEvent = new SearchClickBizItemEvent();
                d10 d10Var = new d10();
                d10Var.f396954e = gVar.d();
                d10Var.f396953d = 34;
                d10Var.f396955f = gVar.f283911i;
                searchClickBizItemEvent.f52090g.f213082a = d10Var;
                searchClickBizItemEvent.e();
                return;
            }
            SearchClickBizItemEvent searchClickBizItemEvent2 = new SearchClickBizItemEvent();
            d10 d10Var2 = new d10();
            d10Var2.f396954e = gVar.d();
            d10Var2.f396953d = 5;
            d10Var2.f396955f = gVar.f283911i;
            searchClickBizItemEvent2.f52090g.f213082a = d10Var2;
            searchClickBizItemEvent2.e();
            return;
        }
        if (i16 == 9) {
            SearchClickBizItemEvent searchClickBizItemEvent3 = new SearchClickBizItemEvent();
            d10 d10Var3 = new d10();
            d10Var3.f396954e = gVar.d();
            d10Var3.f396953d = 19;
            d10Var3.f396955f = gVar.f283911i;
            searchClickBizItemEvent3.f52090g.f213082a = d10Var3;
            searchClickBizItemEvent3.e();
            return;
        }
        if (i16 == 17) {
            SearchClickBizItemEvent searchClickBizItemEvent4 = new SearchClickBizItemEvent();
            d10 d10Var4 = new d10();
            d10Var4.f396954e = gVar.d();
            d10Var4.f396953d = 31;
            d10Var4.f396955f = gVar.f283911i;
            searchClickBizItemEvent4.f52090g.f213082a = d10Var4;
            searchClickBizItemEvent4.e();
        }
    }

    @Override // androidx.lifecycle.m1
    /* renamed from: getViewModelStore */
    public androidx.lifecycle.l1 getViewModel() {
        return ((o10.a0) bv4.n0.c(o10.a0.class)).f315892d.f207366f;
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        super.onAccountInitialized(context);
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        super.onAccountReleased(context);
        ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).vb(16);
        ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).vb(32);
        ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).vb(48);
        ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).vb(64);
        ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).vb(112);
        ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).vb(4112);
        ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).vb(4128);
        ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).vb(4176);
        ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).vb(8192);
        ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).vb(160);
        ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).vb(256);
    }
}
