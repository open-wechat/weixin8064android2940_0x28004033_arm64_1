package wz2;

import com.tencent.mm.plugin.lite.api.p;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;

/* loaded from: classes.dex */
public class c extends p {
    public static List y(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() <= 0) {
            return new LinkedList();
        }
        LinkedList linkedList = new LinkedList();
        for (int i16 = 0; i16 < jSONArray.length(); i16++) {
            linkedList.add(jSONArray.optString(i16));
        }
        return linkedList;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003a  */
    @Override // qc.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(java.lang.String r2, org.json.JSONObject r3, boolean r4) throws org.json.JSONException {
        /*
            r1 = this;
            if (r3 != 0) goto La
            com.tencent.mm.plugin.lite.api.o r2 = r1.f134947f
            java.lang.String r3 = "data is null"
            r2.a(r3)
            return
        La:
            java.lang.String r2 = "userNames"
            boolean r4 = r3.has(r2)
            java.lang.String r0 = "fail: params error"
            if (r4 == 0) goto L3a
            java.lang.Object r2 = r3.opt(r2)
            boolean r3 = r2 instanceof java.lang.String
            if (r3 == 0) goto L2f
            org.json.JSONArray r3 = new org.json.JSONArray     // Catch: java.lang.Exception -> L29
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Exception -> L29
            r3.<init>(r2)     // Catch: java.lang.Exception -> L29
            java.util.List r2 = y(r3)     // Catch: java.lang.Exception -> L29
            goto L3b
        L29:
            com.tencent.mm.plugin.lite.api.o r2 = r1.f134947f
            r2.a(r0)
            return
        L2f:
            boolean r3 = r2 instanceof org.json.JSONArray
            if (r3 == 0) goto L3a
            org.json.JSONArray r2 = (org.json.JSONArray) r2
            java.util.List r2 = y(r2)
            goto L3b
        L3a:
            r2 = 0
        L3b:
            boolean r3 = com.tencent.mm.sdk.platformtools.x8.L0(r2)
            if (r3 != 0) goto L52
            java.lang.Class<com.tencent.mm.plugin.appbrand.service.q4> r3 = com.tencent.mm.plugin.appbrand.service.q4.class
            bv4.m r3 = bv4.n0.c(r3)
            com.tencent.mm.plugin.appbrand.service.q4 r3 = (com.tencent.mm.plugin.appbrand.service.q4) r3
            r3.F6(r2)
            com.tencent.mm.plugin.lite.api.o r2 = r1.f134947f
            r2.b()
            goto L57
        L52:
            com.tencent.mm.plugin.lite.api.o r2 = r1.f134947f
            r2.a(r0)
        L57:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: wz2.c.a(java.lang.String, org.json.JSONObject, boolean):void");
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public int x() {
        return 1;
    }
}
