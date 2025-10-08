package com.tencent.mm.plugin.appbrand.jsapi.auth;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.jsapi.oe;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.vi5;

/* loaded from: classes8.dex */
public abstract class n0 extends com.tencent.mm.plugin.appbrand.jsapi.f implements com.tencent.mm.plugin.appbrand.jsapi.g {
    public static LinkedList I(LinkedList linkedList) {
        LinkedList linkedList2 = new LinkedList();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            vi5 vi5Var = (vi5) it.next();
            wd1.j jVar = new wd1.j();
            jVar.f390675a = vi5Var.f412557d;
            jVar.f390677c = vi5Var.f412558e;
            jVar.f390676b = vi5Var.f412559f;
            linkedList2.add(jVar);
        }
        return linkedList2;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public final void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        throw new UnsupportedOperationException();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public final void B(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16, com.tencent.mm.plugin.appbrand.jsruntime.c0 c0Var) {
        throw new UnsupportedOperationException();
    }

    public abstract void C(oe oeVar, o oVar);

    public void D(com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16, String str, f51.d dVar) {
        if (x8.K0(str)) {
            lVar.a(i16, q(null, dVar, null));
        } else {
            lVar.a(i16, q(str, dVar, null));
        }
    }

    public void E(com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16, String str, f51.d dVar, JSONObject jSONObject) {
        if (x8.K0(str)) {
            lVar.a(i16, q(null, dVar, jSONObject));
        } else {
            lVar.a(i16, q(str, dVar, jSONObject));
        }
    }

    public void F(com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16, String str, JSONObject jSONObject) {
        lVar.a(i16, s(str, jSONObject));
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x003b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0044 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean G(org.json.JSONArray r7, com.tencent.mm.plugin.appbrand.AppBrandRuntime r8) {
        /*
            r6 = this;
            r0 = 0
            if (r7 == 0) goto L47
            int r1 = r7.length()
            if (r1 <= 0) goto L47
            r1 = r0
        La:
            int r2 = r7.length()
            if (r1 >= r2) goto L47
            java.lang.Object r2 = r7.get(r1)     // Catch: org.json.JSONException -> L3c
            java.lang.String r2 = r2.toString()     // Catch: org.json.JSONException -> L3c
            org.json.JSONArray r3 = r8.f70495y1     // Catch: org.json.JSONException -> L3c
            r4 = 1
            if (r3 != 0) goto L1f
        L1d:
            r2 = r0
            goto L39
        L1f:
            r3 = r0
        L20:
            org.json.JSONArray r5 = r8.f70495y1     // Catch: org.json.JSONException -> L3c
            int r5 = r5.length()     // Catch: org.json.JSONException -> L3c
            if (r3 >= r5) goto L1d
            org.json.JSONArray r5 = r8.f70495y1     // Catch: org.json.JSONException -> L3c
            java.lang.String r5 = r5.optString(r3)     // Catch: org.json.JSONException -> L3c
            boolean r5 = r5.equals(r2)     // Catch: org.json.JSONException -> L3c
            if (r5 == 0) goto L36
            r2 = r4
            goto L39
        L36:
            int r3 = r3 + 1
            goto L20
        L39:
            if (r2 == 0) goto L44
            return r4
        L3c:
            r2 = 0
            java.lang.String r3 = "MicroMsg.AppBrand.BaseAuthJsApi"
            java.lang.String r4 = "illegal arguments"
            com.tencent.mm.sdk.platformtools.m2.e(r3, r4, r2)
        L44:
            int r1 = r1 + 1
            goto La
        L47:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.jsapi.auth.n0.G(org.json.JSONArray, com.tencent.mm.plugin.appbrand.AppBrandRuntime):boolean");
    }

    public Activity H(com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        Context contextP0 = lVar instanceof t8 ? ((t8) lVar).p0() : lVar.getF139119d();
        if (contextP0 == null) {
            return null;
        }
        return mt4.a.a(contextP0);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.g
    public void i(oe oeVar) throws JSONException {
        h hVarF;
        h hVarH;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = oeVar.f77595b;
        JSONObject jSONObject = oeVar.f77596c;
        boolean zOptBoolean = jSONObject.optBoolean("requestInQueue", true);
        if (q0.NAME.equalsIgnoreCase(k())) {
            C(oeVar, null);
            return;
        }
        try {
            jSONObject.put("wxdataQueueTimestamp", System.currentTimeMillis());
        } catch (JSONException unused) {
        }
        if (zOptBoolean) {
            if (lVar == null) {
                hVarF = k.f75145a;
            } else if (lVar instanceof com.tencent.mm.plugin.appbrand.y) {
                hVarF = ((ge.n) ((com.tencent.mm.plugin.appbrand.y) lVar).getRuntime()).f();
                if (hVarF == null) {
                    hVarF = k.f75145a;
                }
            } else {
                hVarF = lVar instanceof g ? ((g) lVar).f() : k.f75145a;
            }
            hVarF.l(this, oeVar);
            return;
        }
        oh5.g gVar = f.f75070g;
        if (lVar == null) {
            hVarH = (h) ((oh5.n) f.f75070g).getValue();
            kotlin.jvm.internal.o.f(hVarH, "<get-DUMMY_IMPL>(...)");
        } else if (lVar instanceof com.tencent.mm.plugin.appbrand.y) {
            AppBrandRuntime runtime = ((com.tencent.mm.plugin.appbrand.y) lVar).getRuntime();
            ge.n nVar = runtime instanceof ge.n ? (ge.n) runtime : null;
            f fVarH = nVar != null ? nVar.h() : null;
            if (fVarH == null) {
                hVarH = (h) ((oh5.n) f.f75070g).getValue();
                kotlin.jvm.internal.o.f(hVarH, "<get-DUMMY_IMPL>(...)");
            } else {
                hVarH = fVarH;
            }
        } else if (lVar instanceof g) {
            hVarH = ((g) lVar).h();
            if (hVarH == null) {
                hVarH = (h) ((oh5.n) f.f75070g).getValue();
                kotlin.jvm.internal.o.f(hVarH, "<get-DUMMY_IMPL>(...)");
            }
        } else {
            hVarH = (h) ((oh5.n) f.f75070g).getValue();
            kotlin.jvm.internal.o.f(hVarH, "<get-DUMMY_IMPL>(...)");
        }
        hVarH.l(this, oeVar);
    }
}
