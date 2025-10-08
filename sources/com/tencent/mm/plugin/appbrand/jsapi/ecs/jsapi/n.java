package com.tencent.mm.plugin.appbrand.jsapi.ecs.jsapi;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.jsapi.j0;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public static final n f76071a = new n();

    public static final void a(n nVar, c0 c0Var, j0 j0Var, int i16, int i17, String str) throws JSONException {
        String str2;
        String str3;
        nVar.getClass();
        if (i17 == 0) {
            if (str == null) {
                j0Var.getClass();
                str2 = TextUtils.isEmpty(null) ? "ok" : null;
                str3 = str2 != null ? str2 : "";
                String str4 = z.f182616a;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("errno", 0);
                } catch (Exception e16) {
                    m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
                }
                c0Var.a(i16, j0Var.u(str3, jSONObject));
                return;
            }
            JSONObject jSONObject2 = new JSONObject(str);
            j0Var.getClass();
            str2 = TextUtils.isEmpty(null) ? "ok" : null;
            str3 = str2 != null ? str2 : "";
            String str5 = z.f182616a;
            try {
                jSONObject2.put("errno", 0);
            } catch (Exception e17) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
            }
            c0Var.a(i16, j0Var.u(str3, jSONObject2));
            return;
        }
        if (i17 == 2) {
            j0Var.getClass();
            str2 = TextUtils.isEmpty(null) ? "cancel" : null;
            str3 = str2 != null ? str2 : "";
            String str6 = z.f182616a;
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("errno", 1);
            } catch (Exception e18) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e18);
            }
            c0Var.a(i16, j0Var.u(str3, jSONObject3));
            return;
        }
        if (i17 == 3) {
            if (str == null) {
                str = "";
            }
            c0Var.e("onEcsEvent", str, 0);
            return;
        }
        j0Var.getClass();
        str2 = TextUtils.isEmpty(null) ? "fail:internal error" : null;
        str3 = str2 != null ? str2 : "";
        String str7 = z.f182616a;
        JSONObject jSONObject4 = new JSONObject();
        try {
            jSONObject4.put("errno", 4);
        } catch (Exception e19) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e19);
        }
        c0Var.a(i16, j0Var.u(str3, jSONObject4));
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void b(com.tencent.mm.plugin.appbrand.jsapi.ecs.jsapi.n r8, android.content.Context r9, java.lang.String r10, java.lang.String r11, ox.y1 r12) {
        /*
            r8.getClass()
            java.lang.String r8 = "HandleEcsActionTask error:"
            java.lang.String r0 = "MicroMsg.EcsActionHandlerDispatcher"
            r1 = 0
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.K0(r10)     // Catch: java.lang.Exception -> L17
            if (r2 == 0) goto L10
            r2 = r1
            goto L15
        L10:
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Exception -> L17
            r2.<init>(r10)     // Catch: java.lang.Exception -> L17
        L15:
            r5 = r2
            goto L28
        L17:
            r10 = move-exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r8)
            r2.append(r10)
            java.lang.String r10 = r2.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r0, r10, r1)
            r5 = r1
        L28:
            boolean r10 = com.tencent.mm.sdk.platformtools.x8.K0(r11)     // Catch: java.lang.Exception -> L36
            if (r10 == 0) goto L2f
            goto L46
        L2f:
            org.json.JSONObject r10 = new org.json.JSONObject     // Catch: java.lang.Exception -> L36
            r10.<init>(r11)     // Catch: java.lang.Exception -> L36
            r7 = r10
            goto L47
        L36:
            r10 = move-exception
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>(r8)
            r11.append(r10)
            java.lang.String r8 = r11.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r0, r8, r1)
        L46:
            r7 = r1
        L47:
            if (r5 == 0) goto L5a
            java.lang.Class<ox.b2> r8 = ox.b2.class
            bv4.m r8 = bv4.n0.c(r8)
            ox.b2 r8 = (ox.b2) r8
            r3 = 1
            r2 = r8
            nx.u0 r2 = (nx.u0) r2
            r4 = r9
            r6 = r12
            r2.fa(r3, r4, r5, r6, r7)
        L5a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.jsapi.ecs.jsapi.n.b(com.tencent.mm.plugin.appbrand.jsapi.ecs.jsapi.n, android.content.Context, java.lang.String, java.lang.String, ox.y1):void");
    }
}
