package sb0;

import android.content.Context;
import android.os.Looper;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import org.json.JSONException;
import org.json.JSONObject;

@cv4.b
/* loaded from: classes6.dex */
public final class w1 extends bv4.w implements mh4.v0 {

    /* renamed from: d, reason: collision with root package name */
    public boolean f354389d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f354390e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f354391f = true;

    /* renamed from: g, reason: collision with root package name */
    public String f354392g = "";

    /* renamed from: h, reason: collision with root package name */
    public boolean f354393h = true;

    /* renamed from: i, reason: collision with root package name */
    public final List f354394i = new ArrayList();

    /* renamed from: m, reason: collision with root package name */
    public final u1 f354395m = new u1(this);

    /* renamed from: n, reason: collision with root package name */
    public final v1 f354396n = new v1(this, Looper.getMainLooper());

    /* renamed from: o, reason: collision with root package name */
    public final j1 f354397o = new j1(this);

    public void Ba(String tabName) {
        kotlin.jvm.internal.o.g(tabName, "tabName");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("tabName", tabName);
            Pa("app.tabSwitch", jSONObject);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebSearch.ServiceWorkerFeatureService", "notifyBottomTabSwitch exp:" + e16, null);
        }
    }

    public final void Ca(boolean z16) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("state", z16 ? "paused" : "resumed");
            Pa("app.lifecycleStateChange", jSONObject);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebSearch.ServiceWorkerFeatureService", "notifyLifecycleStateChange exp:" + e16, null);
        }
    }

    public void Fa(int i16, int i17) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, i16);
            jSONObject.put("type", i17);
            Pa("search.searchEntryClick", jSONObject);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebSearch.ServiceWorkerFeatureService", "notifySearchEntryClick exp:" + e16, null);
        }
    }

    public void Ia(int i16, int i17, JSONObject extParams) {
        kotlin.jvm.internal.o.g(extParams, "extParams");
        try {
            extParams.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, i16);
            extParams.put("type", i17);
            Pa("search.searchEntryClick", extParams);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebSearch.ServiceWorkerFeatureService", "notifySearchEntryClick exp:" + e16, null);
        }
    }

    public void Ka(int i16, int i17) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, i16);
            jSONObject.put("type", i17);
            Pa("search.searchEntryExpose", jSONObject);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebSearch.ServiceWorkerFeatureService", "notifySearchEntryExpose exp:" + e16, null);
        }
    }

    public void Ma(int i16, int i17, JSONObject extParams) {
        kotlin.jvm.internal.o.g(extParams, "extParams");
        try {
            extParams.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, i16);
            extParams.put("type", i17);
            Pa("search.searchEntryExpose", extParams);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebSearch.ServiceWorkerFeatureService", "notifySearchEntryExpose exp:" + e16, null);
        }
    }

    public void Na(int i16, String str, JSONObject jSONObject) {
        if (jSONObject == null) {
            try {
                jSONObject = new JSONObject();
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebSearch.ServiceWorkerFeatureService", "notifySearchQuit exp:" + e16, null);
                return;
            }
        }
        jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, i16);
        jSONObject.put("sessionId", str);
        Pa("search.searchQuit", jSONObject);
    }

    public final void Pa(String str, JSONObject jSONObject) {
        if (sa()) {
            Ta(1);
            da();
            ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).getClass();
            com.tencent.mm.plugin.lite.w.l(str, jSONObject);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.ServiceWorkerFeatureService", "publishGlobalEventToAll, " + str + ", " + jSONObject, null);
        }
    }

    public final void Ra(JSONObject parmas, di5.l callback) throws JSONException {
        kotlin.jvm.internal.o.g(parmas, "parmas");
        kotlin.jvm.internal.o.g(callback, "callback");
        JSONObject jSONObject = new JSONObject();
        boolean z16 = true;
        try {
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.m("safeGetString", "", e16);
        }
        String string = parmas.has("requestId") ? parmas.getString("requestId") : null;
        try {
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.m("safeGetString", "", e17);
        }
        String string2 = parmas.has("appId") ? parmas.getString("appId") : null;
        if (!(string == null || string.length() == 0)) {
            if (string2 != null && string2.length() != 0) {
                z16 = false;
            }
            if (!z16) {
                ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Jd(string2);
                jSONObject.put("requestId", string);
                jSONObject.put("err_code", 0);
                jSONObject.put("err_msg", "releaseLiteAppStore:ok");
                callback.invoke(jSONObject);
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebSearch.ServiceWorkerFeatureService", "releaseLiteAppStore fail, appId unset", null);
        jSONObject.put("err_code", -1);
        jSONObject.put("err_msg", "releaseLiteAppStore:fail");
        callback.invoke(jSONObject);
    }

    public final void Sa() {
        String str = this.f354392g;
        if (str == null || str.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.ServiceWorkerFeatureService", "releaseStore, isNullOrEmpty", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.ServiceWorkerFeatureService", "releaseStore, currLiteAppId: " + this.f354392g, null);
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Kd(this.f354395m);
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Jd(this.f354392g);
        this.f354392g = "";
    }

    public final void Ta(int i16) {
        v1 v1Var = this.f354396n;
        if (i16 == 1 && v1Var.hasMessages(1)) {
            v1Var.removeMessages(1);
            this.f354393h = false;
            Ca(false);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.ServiceWorkerFeatureService", "removeDelayMessageIfNeeded, give delay create store!", null);
        }
        if (i16 == 101 && v1Var.hasMessages(101)) {
            v1Var.removeMessages(101);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.ServiceWorkerFeatureService", "removeDelayMessageIfNeeded, give up release store!", null);
        }
    }

    public void aa(JSONObject parmas, WeakReference webView) throws JSONException {
        kotlin.jvm.internal.o.g(parmas, "parmas");
        kotlin.jvm.internal.o.g(webView, "webView");
        di5.l l1Var = new l1(webView);
        JSONObject jSONObject = new JSONObject();
        boolean z16 = true;
        try {
            try {
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeGetString", "", e16);
            }
            String string = parmas.has(oa.b.METHOD) ? parmas.getString(oa.b.METHOD) : null;
            if (string != null && string.length() != 0) {
                z16 = false;
            }
            if (!z16) {
                if (string.equals("subscribeLiteAppStore")) {
                    cb(parmas, l1Var, webView);
                    return;
                }
                if (string.equals("unsubscribeLiteAppStore")) {
                    hb(parmas, l1Var, webView);
                    return;
                }
                if (string.equals("ensureLiteAppStoreAlive")) {
                    ya(parmas, l1Var);
                    return;
                } else if (string.equals("checkLiteAppStoreAlive")) {
                    fa(parmas, l1Var);
                    return;
                } else {
                    if (string.equals("releaseLiteAppStore")) {
                        Ra(parmas, l1Var);
                        return;
                    }
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebSearch.WebSearchJSApiFeatureFeatureService", "callLiteAppConnectEvent, method unset", null);
                }
            }
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WebSearch.WebSearchJSApiFeatureFeatureService", e17, "callLiteAppConnectEvent exception", new Object[0]);
        }
        jSONObject.put("err_code", -1);
        jSONObject.put("err_msg", "callLiteAppConnectEvent:fail");
        l1Var.invoke(jSONObject);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0174  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void cb(org.json.JSONObject r17, di5.l r18, java.lang.ref.WeakReference r19) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 394
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sb0.w1.cb(org.json.JSONObject, di5.l, java.lang.ref.WeakReference):void");
    }

    public final void da() {
        if (sa()) {
            if (!x8.K0(this.f354392g)) {
                if (((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).we(this.f354392g)) {
                    return;
                }
            }
            ni4.c cVarF = com.tencent.mm.plugin.websearch.o1.f(0);
            if (cVarF == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebSearch.ServiceWorkerFeatureService", "checkCreateStore fail, getSearchTemplate fail", null);
                return;
            }
            String strL = cVarF.l();
            r6 r6VarP = ((ni4.b) cVarF).p();
            Properties properties = new Properties();
            if (r6VarP.x()) {
                try {
                    InputStream inputStreamD = w6.D(r6VarP);
                    try {
                        properties.load(inputStreamD);
                        ai5.b.a(inputStreamD, null);
                    } finally {
                    }
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WebSearch.BaseWebSearchTemplate", e16, "", new Object[0]);
                }
            }
            if ((strL.length() == 0) || properties.isEmpty()) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebSearch.ServiceWorkerFeatureService", "checkCreateStore fail, fTSTemplatePath or templateConfigValues isEmpty", null);
                return;
            }
            Object obj = properties.get("liteappStoreAppid");
            Object obj2 = properties.get("liteappStorePath");
            if (!(obj == null)) {
                if (!(obj2 == null)) {
                    kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type kotlin.String");
                    String str = (String) obj;
                    kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                    String strConcat = strL.concat((String) obj2);
                    ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).cb(str, -1, strConcat);
                    ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).fa(this.f354395m);
                    this.f354392g = str;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.ServiceWorkerFeatureService", "checkCreateStore, liteappStoreFullPath: " + strConcat + ", currLiteAppId: " + str, null);
                    return;
                }
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebSearch.ServiceWorkerFeatureService", "checkCreateStore fail, liteappStoreAppidVal or liteappStorePathVal isNull", null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0095  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void fa(org.json.JSONObject r11, di5.l r12) throws org.json.JSONException {
        /*
            r10 = this;
            java.lang.String r0 = ""
            java.lang.String r1 = "safeGetString"
            java.lang.String r2 = "parmas"
            kotlin.jvm.internal.o.g(r11, r2)
            java.lang.String r2 = "callback"
            kotlin.jvm.internal.o.g(r12, r2)
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            java.lang.String r3 = "requestId"
            r4 = 0
            r5 = 1
            r6 = 0
            boolean r7 = r11.has(r3)     // Catch: java.lang.Exception -> L2b
            if (r7 != r5) goto L23
            r7 = r5
            goto L24
        L23:
            r7 = r4
        L24:
            if (r7 == 0) goto L33
            java.lang.String r7 = r11.getString(r3)     // Catch: java.lang.Exception -> L2b
            goto L34
        L2b:
            r7 = move-exception
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            com.tencent.mm.sdk.platformtools.m2.m(r1, r0, r7)
        L33:
            r7 = r6
        L34:
            java.lang.String r8 = "appId"
            boolean r9 = r11.has(r8)     // Catch: java.lang.Exception -> L46
            if (r9 != r5) goto L3e
            r9 = r5
            goto L3f
        L3e:
            r9 = r4
        L3f:
            if (r9 == 0) goto L4e
            java.lang.String r11 = r11.getString(r8)     // Catch: java.lang.Exception -> L46
            goto L4f
        L46:
            r11 = move-exception
            java.lang.Object[] r11 = new java.lang.Object[]{r11}
            com.tencent.mm.sdk.platformtools.m2.m(r1, r0, r11)
        L4e:
            r11 = r6
        L4f:
            if (r7 == 0) goto L5a
            int r0 = r7.length()
            if (r0 != 0) goto L58
            goto L5a
        L58:
            r0 = r4
            goto L5b
        L5a:
            r0 = r5
        L5b:
            java.lang.String r1 = "err_msg"
            java.lang.String r8 = "err_code"
            java.lang.String r9 = "MicroMsg.WebSearch.ServiceWorkerFeatureService"
            if (r0 != 0) goto L95
            if (r11 == 0) goto L6d
            int r0 = r11.length()
            if (r0 != 0) goto L6c
            goto L6d
        L6c:
            r5 = r4
        L6d:
            if (r5 == 0) goto L70
            goto L95
        L70:
            r2.put(r3, r7)
            java.lang.Class<i40.g0> r0 = i40.g0.class
            bv4.m r0 = bv4.n0.c(r0)
            i40.g0 r0 = (i40.g0) r0
            com.tencent.mm.feature.lite.i r0 = (com.tencent.mm.feature.lite.i) r0
            boolean r11 = r0.we(r11)
            if (r11 != 0) goto L89
            java.lang.String r11 = "checkLiteAppStoreAlive fail, storeIsAlive"
            com.tencent.mm.sdk.platformtools.m2.e(r9, r11, r6)
            goto L9a
        L89:
            r2.put(r8, r4)
            java.lang.String r11 = "checkLiteAppStoreAlive:ok"
            r2.put(r1, r11)
            r12.invoke(r2)
            return
        L95:
            java.lang.String r11 = "checkLiteAppStoreAlive fail, appId unset"
            com.tencent.mm.sdk.platformtools.m2.e(r9, r11, r6)
        L9a:
            r11 = -1
            r2.put(r8, r11)
            java.lang.String r11 = "checkLiteAppStoreAlive:fail"
            r2.put(r1, r11)
            r12.invoke(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: sb0.w1.fa(org.json.JSONObject, di5.l):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x014f A[Catch: Exception -> 0x01a6, TryCatch #10 {Exception -> 0x01a6, blocks: (B:96:0x0117, B:119:0x014f, B:126:0x015c, B:99:0x011f, B:115:0x0142), top: B:170:0x0117 }] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x015c A[Catch: Exception -> 0x01a6, TRY_LEAVE, TryCatch #10 {Exception -> 0x01a6, blocks: (B:96:0x0117, B:119:0x014f, B:126:0x015c, B:99:0x011f, B:115:0x0142), top: B:170:0x0117 }] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x013c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00df  */
    /* JADX WARN: Type inference failed for: r1v18 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void ga(org.json.JSONObject r18, di5.l r19) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 472
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sb0.w1.ga(org.json.JSONObject, di5.l):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x015f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void hb(org.json.JSONObject r13, di5.l r14, java.lang.ref.WeakReference r15) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 371
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sb0.w1.hb(org.json.JSONObject, di5.l, java.lang.ref.WeakReference):void");
    }

    public boolean ma() {
        boolean zL = qy1.d.g().l("clicfg_android_finder_search_preload_by_expose", false, true, true);
        if (this.f354390e != zL) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.ServiceWorkerFeatureService", "enableFinderSearchPreloadByExpose: " + this.f354390e + " -> " + zL, null);
            this.f354390e = zL;
        }
        return this.f354390e;
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.ServiceWorkerFeatureService", "onAccountInitialized, enableServiceWorker: " + sa(), null);
        super.onAccountInitialized(context);
        com.tencent.mm.app.x.INSTANCE.a(this.f354397o);
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.ServiceWorkerFeatureService", "onAccountInitialized, onAccountReleased: " + sa(), null);
        Sa();
        com.tencent.mm.app.x.INSTANCE.p(this.f354397o);
        super.onAccountReleased(context);
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.ServiceWorkerFeatureService", "onCreate", null);
        super.onCreate(context);
    }

    public boolean sa() {
        boolean zL = qy1.d.g().l("clicfg_android_search_use_service_worker", false, true, true);
        if (this.f354389d != zL) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.ServiceWorkerFeatureService", "enableServiceWorker: " + this.f354389d + " -> " + zL, null);
            this.f354389d = zL;
        }
        return this.f354389d;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ya(org.json.JSONObject r19, di5.l r20) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 280
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sb0.w1.ya(org.json.JSONObject, di5.l):void");
    }
}
