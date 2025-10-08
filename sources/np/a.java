package np;

import android.content.Context;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import gf5.c6;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public Context f313045a;

    /* renamed from: b, reason: collision with root package name */
    public c6 f313046b;

    /* renamed from: c, reason: collision with root package name */
    public p f313047c;

    /* renamed from: d, reason: collision with root package name */
    public c f313048d;

    public a(Context context) {
        o.g(context, "context");
        this.f313045a = context;
        this.f313046b = new c6();
        this.f313048d = new c();
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final org.json.JSONObject a() throws org.json.JSONException {
        /*
            r5 = this;
            java.lang.String r0 = "extraData"
            int r1 = r0.length()
            r2 = 0
            if (r1 != 0) goto Lb
            r1 = 1
            goto Lc
        Lb:
            r1 = r2
        Lc:
            r3 = 0
            if (r1 == 0) goto L11
        Lf:
            r0 = r3
            goto L2b
        L11:
            org.json.JSONObject r1 = r5.b()     // Catch: org.json.JSONException -> L20
            boolean r4 = r1.has(r0)     // Catch: org.json.JSONException -> L20
            if (r4 == 0) goto Lf
            java.lang.Object r0 = r1.get(r0)     // Catch: org.json.JSONException -> L20
            goto L2b
        L20:
            r0 = move-exception
            java.lang.Object[] r1 = new java.lang.Object[r2]
            java.lang.String r2 = "ECS_O.Context"
            java.lang.String r4 = "getJsonParamByKey failed, key: extraData"
            com.tencent.mm.sdk.platformtools.m2.n(r2, r0, r4, r1)
            goto Lf
        L2b:
            if (r0 == 0) goto L34
            boolean r1 = r0 instanceof org.json.JSONObject
            if (r1 == 0) goto L34
            org.json.JSONObject r0 = (org.json.JSONObject) r0
            return r0
        L34:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: np.a.a():org.json.JSONObject");
    }

    public final JSONObject b() {
        try {
            c6 c6Var = this.f313046b;
            String str = c6Var.f238819h[1] ? c6Var.f238815d : "";
            o.f(str, "getJsonParams(...)");
            if (!(str.length() > 0)) {
                return new JSONObject("{}");
            }
            c6 c6Var2 = this.f313046b;
            return new JSONObject(c6Var2.f238819h[1] ? c6Var2.f238815d : "");
        } catch (JSONException e16) {
            m2.n("ECS_O.Context", e16, "getJsonParam failed", new Object[0]);
            return new JSONObject("{}");
        }
    }

    public final void c(JSONObject jSONObject) {
        if (WxaLiteAppInfo.KEY_EXTRA_DATA.length() == 0) {
            return;
        }
        try {
            JSONObject jSONObjectB = b();
            if (jSONObject != null) {
                jSONObjectB.put(WxaLiteAppInfo.KEY_EXTRA_DATA, jSONObject);
            } else {
                jSONObjectB.remove(WxaLiteAppInfo.KEY_EXTRA_DATA);
            }
            c6 c6Var = this.f313046b;
            c6Var.f238815d = jSONObjectB.toString();
            c6Var.f238819h[1] = true;
        } catch (JSONException e16) {
            m2.n("ECS_O.Context", e16, "updateJsonParamWithKey failed, key: extraData, value: " + jSONObject, new Object[0]);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(org.json.JSONObject r8) {
        /*
            r7 = this;
            r0 = 0
            gf5.c6 r1 = r7.f313046b     // Catch: org.json.JSONException -> L8e
            boolean[] r2 = r1.f238819h     // Catch: org.json.JSONException -> L8e
            r3 = 3
            boolean r2 = r2[r3]     // Catch: org.json.JSONException -> L8e
            r4 = 1
            if (r2 != 0) goto L16
            gf5.b6 r2 = new gf5.b6     // Catch: org.json.JSONException -> L8e
            r2.<init>()     // Catch: org.json.JSONException -> L8e
            r1.f238817f = r2     // Catch: org.json.JSONException -> L8e
            boolean[] r1 = r1.f238819h     // Catch: org.json.JSONException -> L8e
            r1[r3] = r4     // Catch: org.json.JSONException -> L8e
        L16:
            if (r8 != 0) goto L21
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: org.json.JSONException -> L8e
            java.lang.String r2 = "{}"
            r1.<init>(r2)     // Catch: org.json.JSONException -> L8e
            goto L22
        L21:
            r1 = r8
        L22:
            gf5.c6 r2 = r7.f313046b     // Catch: org.json.JSONException -> L8e
            gf5.b6 r2 = r2.c()     // Catch: org.json.JSONException -> L8e
            if (r2 == 0) goto L3d
            java.lang.String r2 = r2.b()     // Catch: org.json.JSONException -> L8e
            if (r2 == 0) goto L3d
            int r2 = r2.length()     // Catch: org.json.JSONException -> L8e
            if (r2 <= 0) goto L38
            r2 = r4
            goto L39
        L38:
            r2 = r0
        L39:
            if (r2 != r4) goto L3d
            r2 = r4
            goto L3e
        L3d:
            r2 = r0
        L3e:
            if (r2 == 0) goto L7a
            gf5.c6 r2 = r7.f313046b     // Catch: org.json.JSONException -> L8e
            gf5.b6 r2 = r2.c()     // Catch: org.json.JSONException -> L8e
            if (r2 == 0) goto L54
            java.lang.String r2 = r2.b()     // Catch: org.json.JSONException -> L8e
            if (r2 == 0) goto L54
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: org.json.JSONException -> L8e
            r3.<init>(r2)     // Catch: org.json.JSONException -> L8e
            goto L55
        L54:
            r3 = 0
        L55:
            if (r3 == 0) goto L7a
            int r2 = r3.length()     // Catch: org.json.JSONException -> L8e
            if (r2 <= 0) goto L7a
            java.util.Iterator r2 = r3.keys()     // Catch: org.json.JSONException -> L8e
            java.lang.String r5 = "keys(...)"
            kotlin.jvm.internal.o.f(r2, r5)     // Catch: org.json.JSONException -> L8e
        L66:
            boolean r5 = r2.hasNext()     // Catch: org.json.JSONException -> L8e
            if (r5 == 0) goto L7a
            java.lang.Object r5 = r2.next()     // Catch: org.json.JSONException -> L8e
            java.lang.String r5 = (java.lang.String) r5     // Catch: org.json.JSONException -> L8e
            java.lang.Object r6 = r3.get(r5)     // Catch: org.json.JSONException -> L8e
            r1.put(r5, r6)     // Catch: org.json.JSONException -> L8e
            goto L66
        L7a:
            gf5.c6 r2 = r7.f313046b     // Catch: org.json.JSONException -> L8e
            gf5.b6 r2 = r2.c()     // Catch: org.json.JSONException -> L8e
            if (r2 != 0) goto L83
            goto La5
        L83:
            java.lang.String r1 = r1.toString()     // Catch: org.json.JSONException -> L8e
            r2.f238488d = r1     // Catch: org.json.JSONException -> L8e
            boolean[] r1 = r2.f238497p     // Catch: org.json.JSONException -> L8e
            r1[r4] = r4     // Catch: org.json.JSONException -> L8e
            goto La5
        L8e:
            r1 = move-exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "wxaAddOrReplaceExtraParamInfo failed, extraParamJSONObject: "
            r2.<init>(r3)
            r2.append(r8)
            java.lang.String r8 = r2.toString()
            java.lang.Object[] r0 = new java.lang.Object[r0]
            java.lang.String r2 = "ECS_O.Context"
            com.tencent.mm.sdk.platformtools.m2.n(r2, r1, r8, r0)
        La5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: np.a.d(org.json.JSONObject):void");
    }
}
