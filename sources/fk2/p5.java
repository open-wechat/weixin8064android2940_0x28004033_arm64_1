package fk2;

import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;

/* loaded from: classes2.dex */
public final class p5 {

    /* renamed from: a */
    public static final p5 f230556a = new p5();

    public static /* synthetic */ void e(p5 p5Var, al2 al2Var, String str, int i16, JSONObject jSONObject, boolean z16, int i17, Object obj) throws JSONException {
        if ((i17 & 8) != 0) {
            jSONObject = null;
        }
        JSONObject jSONObject2 = jSONObject;
        if ((i17 & 16) != 0) {
            z16 = false;
        }
        p5Var.b(al2Var, str, i16, jSONObject2, z16);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x000c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(wq4.al2 r5, org.json.JSONObject r6) throws org.json.JSONException {
        /*
            r4 = this;
            java.lang.String r0 = "enter_page_type"
            if (r5 == 0) goto Lc
            r1 = 11
            java.lang.String r5 = r5.getString(r1)     // Catch: java.lang.Exception -> L3c
            if (r5 != 0) goto Le
        Lc:
            java.lang.String r5 = ""
        Le:
            int r1 = r5.length()     // Catch: java.lang.Exception -> L3c
            r2 = 1
            r3 = 0
            if (r1 <= 0) goto L18
            r1 = r2
            goto L19
        L18:
            r1 = r3
        L19:
            if (r1 == 0) goto L21
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Exception -> L3c
            r1.<init>(r5)     // Catch: java.lang.Exception -> L3c
            goto L26
        L21:
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Exception -> L3c
            r1.<init>()     // Catch: java.lang.Exception -> L3c
        L26:
            java.lang.String r5 = r1.optString(r0)     // Catch: java.lang.Exception -> L3c
            kotlin.jvm.internal.o.d(r5)     // Catch: java.lang.Exception -> L3c
            int r1 = r5.length()     // Catch: java.lang.Exception -> L3c
            if (r1 <= 0) goto L34
            goto L35
        L34:
            r2 = r3
        L35:
            if (r2 == 0) goto L3c
            if (r6 == 0) goto L3c
            r6.put(r0, r5)     // Catch: java.lang.Exception -> L3c
        L3c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: fk2.p5.a(wq4.al2, org.json.JSONObject):void");
    }

    public final void b(al2 al2Var, String eid, int i16, JSONObject jSONObject, boolean z16) throws JSONException {
        String strYa;
        String string;
        String string2;
        String string3;
        String string4;
        kotlin.jvm.internal.o.g(eid, "eid");
        a(al2Var, jSONObject);
        String strR = (jSONObject == null || (string4 = jSONObject.toString()) == null) ? "" : wk5.i0.r(string4, ",", ";", false);
        if ((al2Var == null || (strYa = al2Var.getString(0)) == null) && (strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya()) == null) {
            strYa = "";
        }
        if (al2Var == null || (string = al2Var.getString(1)) == null) {
            string = "";
        }
        int integer = al2Var != null ? al2Var.getInteger(5) : 0;
        if (al2Var == null || (string2 = al2Var.getString(2)) == null) {
            string2 = "";
        }
        int integer2 = al2Var != null ? al2Var.getInteger(7) : 0;
        String str = (al2Var == null || (string3 = al2Var.getString(16)) == null) ? "" : string3;
        com.tencent.mm.sdk.platformtools.m2.j("report21875", "report 21875 sessionId:" + strYa + ", contextId:" + string + ", commentScene:" + integer + ", eventCode:" + i16 + ", eid:" + eid + ", udf_kv:" + strR + ", clickTabContextId:" + string2 + " jumpId=" + str, null);
        if (z16) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.E(21875, strYa, string, Integer.valueOf(integer), Integer.valueOf(i16), String.valueOf(System.currentTimeMillis()), eid, strR, string2, Integer.valueOf(integer2), str);
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(21875, strYa, string, Integer.valueOf(integer), Integer.valueOf(i16), String.valueOf(System.currentTimeMillis()), eid, strR, string2, Integer.valueOf(integer2), str);
        }
    }

    public final void c(al2 al2Var, String action, boolean z16, long j16, JSONObject jSONObject, String sessionBuffer) throws JSONException {
        kotlin.jvm.internal.o.g(action, "action");
        kotlin.jvm.internal.o.g(sessionBuffer, "sessionBuffer");
        if (al2Var != null) {
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
            jSONObject.put("feedid", fx1.b.s(j16));
            f230556a.a(al2Var, jSONObject);
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            String strR = wk5.i0.r(string, ",", ";", false);
            com.tencent.mm.sdk.platformtools.m2.j("report21875", "report 21875 sessionId:" + al2Var.getString(0) + ", contextId:" + al2Var.getString(1) + ", commentScene:" + al2Var.getInteger(5) + ", expose:" + z16 + ", eid:" + action + ", udf_kv:" + strR + ", clickTabContextId:" + al2Var.getString(2) + ", sessionBuffer:" + sessionBuffer, null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(21875, al2Var.getString(0), al2Var.getString(1), Integer.valueOf(al2Var.getInteger(5)), Integer.valueOf(!z16 ? 1 : 0), String.valueOf(System.currentTimeMillis()), action, strR, al2Var.getString(2), Integer.valueOf(al2Var.getInteger(7)), al2Var.getString(16), sessionBuffer);
        }
    }

    public final void d(al2 al2Var, String action, boolean z16, JSONObject udfKv) throws JSONException {
        kotlin.jvm.internal.o.g(action, "action");
        kotlin.jvm.internal.o.g(udfKv, "udfKv");
        if (al2Var != null) {
            f230556a.a(al2Var, udfKv);
            String string = udfKv.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            String strR = wk5.i0.r(string, ",", ";", false);
            com.tencent.mm.sdk.platformtools.m2.j("report21875", "report 21875 sessionId:" + al2Var.getString(0) + ", contextId:" + al2Var.getString(1) + ", commentScene:" + al2Var.getInteger(5) + ", isClick:" + z16 + ", eid:" + action + ", udf_kv:" + strR + ", clickTabContextId:" + al2Var.getString(2) + " jumpId:" + al2Var.getString(16), null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(21875, al2Var.getString(0), al2Var.getString(1), Integer.valueOf(al2Var.getInteger(5)), Integer.valueOf(z16 ? 1 : 0), String.valueOf(System.currentTimeMillis()), action, strR, al2Var.getString(2), Integer.valueOf(al2Var.getInteger(7)), al2Var.getString(16));
        }
    }
}
