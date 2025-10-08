package wa0;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import dz0.w6;
import java.util.concurrent.ConcurrentHashMap;
import mh4.l2;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.f5;
import wq4.kq2;

@cv4.b
/* loaded from: classes9.dex */
public final class d0 extends bv4.w implements h94.x {

    /* renamed from: e, reason: collision with root package name */
    public static final ConcurrentHashMap f390044e = new ConcurrentHashMap();

    /* renamed from: f, reason: collision with root package name */
    public static final ConcurrentHashMap f390045f = new ConcurrentHashMap();

    /* renamed from: d, reason: collision with root package name */
    public String f390046d = "";

    public static final void aa(d0 d0Var, String str, JSONObject jSONObject) {
        d0Var.getClass();
        m2.j("TopStoryLiteAppJsApiFeatureService", "[TopStoryLiteApp]did dispatch preloadK1KData: " + jSONObject, null);
        i40.g0 g0Var = (i40.g0) n0.c(i40.g0.class);
        if (g0Var != null) {
            ((com.tencent.mm.feature.lite.i) g0Var).lb(str, "preloadK1KData", jSONObject);
        }
    }

    public void da(Context context, String liteAppId, int i16, String tabInfo, String sessionId) throws JSONException {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(liteAppId, "liteAppId");
        kotlin.jvm.internal.o.g(tabInfo, "tabInfo");
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        JSONObject jSONObjectFa = fa(context);
        jSONObjectFa.put("category", i16);
        jSONObjectFa.put("tabInfo", tabInfo);
        jSONObjectFa.put("sessionId", sessionId);
        if (!((com.tencent.mm.feature.lite.i) ((i40.g0) n0.c(i40.g0.class))).we(liteAppId)) {
            m2.j("TopStoryLiteAppJsApiFeatureService", "[TopStoryLiteApp] does not dispatch enterTopStory because store is not alive", null);
            return;
        }
        m2.j("TopStoryLiteAppJsApiFeatureService", "[TopStoryLiteApp]did dispatch enterTopStory: " + jSONObjectFa, null);
        i40.g0 g0Var = (i40.g0) n0.c(i40.g0.class);
        if (g0Var != null) {
            ((com.tencent.mm.feature.lite.i) g0Var).lb(liteAppId, "enterTopStory", jSONObjectFa);
        }
    }

    public final JSONObject fa(Context context) throws JSONException {
        com.tencent.mm.protobuf.g byteString;
        JSONObject jSONObject = new JSONObject(h94.b0.d(context));
        jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 21);
        ra raVarI0 = ((w6) ((f5) n0.c(f5.class))).ke().I0("NewLife.Entrance");
        if (raVarI0 != null) {
            JSONObject jSONObject2 = new JSONObject();
            String str = raVarI0.field_tipsId;
            if (str == null) {
                str = "";
            }
            jSONObject2.putOpt("redPointMsgId", str);
            kq2 kq2VarK0 = raVarI0.K0();
            String strI = (kq2VarK0 == null || (byteString = kq2VarK0.getByteString(4)) == null) ? null : byteString.i();
            jSONObject2.putOpt("byPassInfo", strI != null ? strI : "");
            ((o94.z) ((h94.a0) n0.c(h94.a0.class))).getClass();
            jSONObject2.putOpt("category", Integer.valueOf(o94.u.h(raVarI0)));
            jSONObject.put("reddotParams", jSONObject2.toString());
        }
        String strF = l2.f(21);
        kotlin.jvm.internal.o.f(strF, "genSessionId(...)");
        this.f390046d = strF;
        jSONObject.put("sessionId", strF);
        return jSONObject;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0048, code lost:
    
        r7.put("tabInfo", r6.getString("tabInfo"));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void ga(android.content.Context r16, java.lang.String r17, java.lang.String r18, boolean r19) throws org.json.JSONException {
        /*
            r15 = this;
            r8 = r17
            java.lang.String r0 = "tabInfo"
            java.lang.String r1 = "context"
            r2 = r16
            kotlin.jvm.internal.o.g(r2, r1)
            java.lang.String r1 = "liteAppId"
            kotlin.jvm.internal.o.g(r8, r1)
            java.lang.String r1 = "liteAppPath"
            r3 = r18
            kotlin.jvm.internal.o.g(r3, r1)
            java.lang.String r3 = r17.concat(r18)
            org.json.JSONObject r7 = r15.fa(r16)
            r1 = 0
            java.lang.String r2 = "topstoryTopTabParam"
            org.json.JSONObject r2 = mh4.i2.d(r2)     // Catch: java.lang.Exception -> L53
            java.lang.String r4 = "tabs"
            org.json.JSONArray r2 = r2.optJSONArray(r4)     // Catch: java.lang.Exception -> L53
            if (r2 == 0) goto L63
            int r4 = r2.length()     // Catch: java.lang.Exception -> L53
            r5 = r1
        L36:
            if (r5 >= r4) goto L63
            org.json.JSONObject r6 = r2.getJSONObject(r5)     // Catch: java.lang.Exception -> L53
            java.lang.String r9 = "category"
            int r9 = r6.getInt(r9)     // Catch: java.lang.Exception -> L53
            boolean r9 = h94.b0.n(r9)     // Catch: java.lang.Exception -> L53
            if (r9 == 0) goto L50
            java.lang.String r2 = r6.getString(r0)     // Catch: java.lang.Exception -> L53
            r7.put(r0, r2)     // Catch: java.lang.Exception -> L53
            goto L63
        L50:
            int r5 = r5 + 1
            goto L36
        L53:
            r0 = move-exception
            java.lang.String r0 = r0.getMessage()
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r2 = "TopStoryLiteAppJsApiFeatureService"
            java.lang.String r4 = "Failed to load tabInfo %s"
            com.tencent.mm.sdk.platformtools.m2.e(r2, r4, r0)
        L63:
            java.util.concurrent.ConcurrentHashMap r0 = wa0.d0.f390045f
            java.lang.Object r2 = r0.get(r3)
            de5.c r2 = (de5.c) r2
            if (r2 == 0) goto L70
            r2.cancel(r1)
        L70:
            if (r19 == 0) goto L75
            r4 = 0
            goto L77
        L75:
            r4 = 1000(0x3e8, double:4.94E-321)
        L77:
            java.lang.Class<i40.g0> r2 = i40.g0.class
            bv4.m r6 = bv4.n0.c(r2)
            i40.g0 r6 = (i40.g0) r6
            com.tencent.mm.feature.lite.i r6 = (com.tencent.mm.feature.lite.i) r6
            boolean r6 = r6.we(r8)
            if (r6 == 0) goto La2
            rd5.u0 r2 = rd5.t0.f344539d
            wa0.y r6 = new wa0.y
            r9 = r15
            r6.<init>(r15, r8, r7)
            rd5.t0 r2 = (rd5.t0) r2
            r2.getClass()
            de5.c r1 = r2.z(r6, r4, r1)
            java.lang.String r2 = "uiDelay(...)"
            kotlin.jvm.internal.o.f(r1, r2)
            r0.put(r3, r1)
            goto Lc1
        La2:
            r9 = r15
            bv4.m r0 = bv4.n0.c(r2)
            i40.g0 r0 = (i40.g0) r0
            r10 = 300(0x12c, float:4.2E-43)
            r11 = 1
            r12 = 10
            wa0.a0 r14 = new wa0.a0
            r1 = r14
            r2 = r17
            r6 = r15
            r1.<init>(r2, r3, r4, r6, r7)
            r1 = r0
            com.tencent.mm.feature.lite.i r1 = (com.tencent.mm.feature.lite.i) r1
            r3 = r10
            r4 = r11
            r5 = r12
            r7 = r14
            r1.hb(r2, r3, r4, r5, r7)
        Lc1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: wa0.d0.ga(android.content.Context, java.lang.String, java.lang.String, boolean):void");
    }
}
