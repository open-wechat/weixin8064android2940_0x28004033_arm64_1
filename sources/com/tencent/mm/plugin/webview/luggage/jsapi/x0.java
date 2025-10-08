package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.os.Looper;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashSet;

/* loaded from: classes11.dex */
public class x0 extends s5 {

    /* renamed from: q, reason: collision with root package name */
    public static final HashSet f172470q;

    /* renamed from: e, reason: collision with root package name */
    public Context f172471e;

    /* renamed from: f, reason: collision with root package name */
    public q5 f172472f;

    /* renamed from: g, reason: collision with root package name */
    public String f172473g;

    /* renamed from: n, reason: collision with root package name */
    public com.tencent.mm.sdk.platformtools.q3 f172477n;

    /* renamed from: h, reason: collision with root package name */
    public boolean f172474h = false;

    /* renamed from: i, reason: collision with root package name */
    public ru0.e f172475i = null;

    /* renamed from: m, reason: collision with root package name */
    public ru0.d f172476m = null;

    /* renamed from: o, reason: collision with root package name */
    public boolean f172478o = false;

    /* renamed from: p, reason: collision with root package name */
    public final BroadcastReceiver f172479p = new w0(this);

    static {
        HashSet hashSet = new HashSet();
        f172470q = hashSet;
        hashSet.add("gcj02");
        hashSet.add("wgs84");
    }

    @Override // zc.c
    public String b() {
        return "geoLocation";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00b3  */
    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d(android.content.Context r8, java.lang.String r9, com.tencent.mm.plugin.webview.luggage.jsapi.q5 r10) {
        /*
            r7 = this;
            r7.f172471e = r8
            r7.f172472f = r10
            android.content.IntentFilter r2 = new android.content.IntentFilter
            r2.<init>()
            java.lang.String r0 = "com.tencent.mm.ACTION_LOCATION_FROM_JSAPI"
            r2.addAction(r0)
            r0 = 33
            boolean r0 = eo.h.a(r0)
            r6 = 0
            android.content.BroadcastReceiver r1 = r7.f172479p
            if (r0 == 0) goto L21
            java.lang.String r0 = com.tencent.mm.sdk.platformtools.y9.a()
            r8.registerReceiver(r1, r2, r0, r6)
            goto L2b
        L21:
            java.lang.String r3 = com.tencent.mm.sdk.platformtools.y9.a()
            r4 = 0
            r5 = 4
            r0 = r8
            r0.registerReceiver(r1, r2, r3, r4, r5)
        L2b:
            org.json.JSONObject r9 = com.tencent.mm.plugin.webview.luggage.util.g.e(r9)
            if (r9 == 0) goto L3a
            java.lang.String r0 = "type"
            java.lang.String r9 = r9.optString(r0)
            r7.f172473g = r9
        L3a:
            java.lang.Class<h70.j> r9 = h70.j.class
            bv4.m r9 = bv4.n0.c(r9)
            h70.j r9 = (h70.j) r9
            g70.f r9 = (g70.f) r9
            r9.getClass()
            java.lang.String r9 = "android.permission.ACCESS_FINE_LOCATION"
            r0 = 1
            boolean r1 = pp4.u.d(r8, r9, r0)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r1)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.lang.String r3 = "MicroMsg.JsApiGeoLocation"
            java.lang.String r4 = "location perm: %s"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r4, r2)
            if (r1 != 0) goto Lbc
            java.lang.String[] r9 = new java.lang.String[]{r9}
            int r1 = com.tencent.mm.plugin.webview.luggage.LuggageStubUI.f172096e
            r1 = 0
            if (r8 == 0) goto Lb3
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r9 = r9[r1]
            int r3 = u3.j.a(r8, r9)
            if (r3 == 0) goto L78
            r2.add(r9)
        L78:
            int r9 = r2.size()
            if (r9 != 0) goto L7f
            goto Lb3
        L7f:
            android.content.Intent r9 = new android.content.Intent
            r9.<init>()
            boolean r1 = r8 instanceof android.app.Activity
            if (r1 != 0) goto L8d
            r1 = 268435456(0x10000000, float:2.524355E-29)
            r9.addFlags(r1)
        L8d:
            java.lang.String r1 = "key_action_code"
            r9.putExtra(r1, r0)
            int r1 = r2.size()
            java.lang.String[] r1 = new java.lang.String[r1]
            java.lang.Object[] r1 = r2.toArray(r1)
            java.lang.String[] r1 = (java.lang.String[]) r1
            java.lang.String r2 = "key_permission_types"
            r9.putExtra(r2, r1)
            java.lang.String r1 = "key_permission_request_code"
            r2 = 75
            r9.putExtra(r1, r2)
            java.lang.String r1 = "webview"
            java.lang.String r2 = ".luggage.LuggageStubUI"
            oq4.l.j(r8, r1, r2, r9, r6)
            goto Lb4
        Lb3:
            r0 = r1
        Lb4:
            if (r0 != 0) goto Lbb
            java.lang.String r8 = "fail"
            r7.g(r10, r8)
        Lbb:
            return
        Lbc:
            r7.f(r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.luggage.jsapi.x0.d(android.content.Context, java.lang.String, com.tencent.mm.plugin.webview.luggage.jsapi.q5):void");
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
    }

    public final void f(q5 q5Var) {
        if (!x8.K0(this.f172473g) && !f172470q.contains(this.f172473g)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiGeoLocation", "doGeoLocation fail, unsupported type = %s", this.f172473g);
            g(q5Var, "unsupported_type");
            return;
        }
        ((n20.e) ((o20.g) bv4.n0.c(o20.g.class))).getClass();
        this.f172475i = ru0.p.d();
        String str = this.f172473g;
        if (this.f172478o) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGeoLocation", "startGeoLocation", null);
        if (this.f172476m == null) {
            this.f172476m = new u0(this, q5Var, str);
        }
        if (this.f172477n == null) {
            this.f172477n = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());
        }
        this.f172477n.postDelayed(new v0(this, q5Var), 20000L);
        if (x8.K0(str) || str.equalsIgnoreCase("gcj02")) {
            this.f172478o = true;
            ((ru0.p) this.f172475i).h(this.f172476m, false);
            com.tencent.mm.plugin.report.service.c1.e(22, 10);
            return;
        }
        if (!str.equalsIgnoreCase("wgs84")) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiGeoLocation", "startGeoLocation, should not reach here !!!!!", null);
            g(q5Var, "fail_unsupported_type_startgeo");
            return;
        }
        this.f172478o = true;
        ((ru0.p) this.f172475i).i(this.f172476m, false);
        com.tencent.mm.plugin.report.service.c1.e(22, 10);
    }

    public final synchronized void g(q5 q5Var, String str) {
        ru0.d dVar;
        this.f172471e.unregisterReceiver(this.f172479p);
        ru0.e eVar = this.f172475i;
        if (eVar != null && (dVar = this.f172476m) != null) {
            ((ru0.p) eVar).k(dVar);
        }
        com.tencent.mm.sdk.platformtools.q3 q3Var = this.f172477n;
        if (q3Var != null) {
            q3Var.removeCallbacksAndMessages(null);
        }
        this.f172476m = null;
        if (!this.f172474h) {
            this.f172474h = true;
            q5Var.a(str, null);
        }
    }
}
