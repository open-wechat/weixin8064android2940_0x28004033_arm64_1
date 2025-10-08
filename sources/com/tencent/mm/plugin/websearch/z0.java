package com.tencent.mm.plugin.websearch;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes9.dex */
public class z0 implements mh4.u0 {

    /* renamed from: a, reason: collision with root package name */
    public final q3 f171709a;

    /* renamed from: b, reason: collision with root package name */
    public final List f171710b = new ArrayList();

    public z0(q3 q3Var) {
        for (int i16 = 0; i16 < 3; i16++) {
            this.f171710b.add(new HashMap());
        }
        this.f171709a = q3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String a(java.lang.String r6) {
        /*
            r5 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            boolean r1 = android.text.TextUtils.isEmpty(r6)
            java.lang.String r2 = ""
            if (r1 == 0) goto Le
            goto L1f
        Le:
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Exception -> L1f
            r1.<init>(r6)     // Catch: java.lang.Exception -> L1f
            java.lang.String r3 = "action"
            java.lang.String r1 = r1.optString(r3)     // Catch: java.lang.Exception -> L1f
            boolean r3 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Exception -> L1f
            if (r3 == 0) goto L20
        L1f:
            r1 = r2
        L20:
            r0.append(r1)
            java.lang.String r1 = "_"
            r0.append(r1)
            boolean r3 = android.text.TextUtils.isEmpty(r6)
            if (r3 == 0) goto L2f
            goto L41
        L2f:
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: java.lang.Exception -> L41
            r3.<init>(r6)     // Catch: java.lang.Exception -> L41
            java.lang.String r4 = "req_key"
            java.lang.String r3 = r3.optString(r4)     // Catch: java.lang.Exception -> L41
            boolean r4 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Exception -> L41
            if (r4 == 0) goto L42
        L41:
            r3 = r2
        L42:
            r0.append(r3)
            r0.append(r1)
            boolean r1 = android.text.TextUtils.isEmpty(r6)
            if (r1 == 0) goto L4f
            goto L63
        L4f:
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Exception -> L63
            r1.<init>(r6)     // Catch: java.lang.Exception -> L63
            java.lang.String r6 = "sessionid64"
            java.lang.String r6 = r1.optString(r6)     // Catch: java.lang.Exception -> L63
            boolean r1 = android.text.TextUtils.isEmpty(r6)     // Catch: java.lang.Exception -> L63
            if (r1 == 0) goto L62
            goto L63
        L62:
            r2 = r6
        L63:
            r0.append(r2)
            java.lang.String r6 = r0.toString()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.websearch.z0.a(java.lang.String):java.lang.String");
    }

    public void b(int i16, Object obj, Object obj2, mh4.d1 d1Var) {
        this.f171709a.post(new y0(this, i16, obj, obj2, d1Var));
    }

    public void c(int i16, Object obj) {
        if (obj == null) {
            m2.e("MicroMsg.WebSearch.PGetController", "step_doCgiReq tag is null", null);
        } else {
            this.f171709a.post(new w0(this, i16, obj));
        }
    }

    public void d(int i16, Object obj, Object obj2, Runnable runnable, mh4.d1 d1Var) {
        if (obj == null) {
            m2.e("MicroMsg.WebSearch.PGetController", "step_getJsApi tag is null", null);
        } else {
            this.f171709a.post(new x0(this, i16, obj, obj2, runnable, d1Var));
        }
    }
}
