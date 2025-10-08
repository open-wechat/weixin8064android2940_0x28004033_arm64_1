package ti4;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.webkit.JavascriptInterface;
import androidx.appcompat.app.AppCompatActivity;
import b32.a1;
import bv4.n0;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.multitask.l0;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.plugin.multitask.p1;
import com.tencent.mm.plugin.secdata.ui.MMSecDataActivity;
import com.tencent.mm.plugin.websearch.webview.BaseWebSearchWebView;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.storage.d3;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import dz0.a8;
import dz0.w6;
import gl.d4;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.LinkedList;
import kotlin.Result;
import kotlin.ResultKt;
import mh4.l2;
import mh4.m1;
import mh4.o1;
import nt0.w1;
import nt0.x1;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p53.u0;
import pp2.f5;
import pp2.i9;
import pp2.m9;
import pp2.oa;
import r53.i3;
import rg0.j1;
import s00.x0;
import wq4.al2;
import wq4.de5;
import wq4.yq0;

/* loaded from: classes9.dex */
public abstract class l extends vh4.j {

    /* renamed from: d */
    public static final oh5.g f364831d;

    /* renamed from: c */
    public final di5.l f364832c;

    static {
        new c(null);
        f364831d = oh5.h.a(b.f364789d);
    }

    public l(o oVar) {
        super(oVar);
        this.f364832c = new k(this);
    }

    @JavascriptInterface
    public String addMinimizeTask(String str) throws Exception {
        Bitmap bitmapD = null;
        m2.j("WebViewAddMinimizeTaskJSAPI", "addToStar: handleMsg", null);
        o oVarI = i();
        BaseWebSearchWebView webView = oVarI != null ? oVarI.getWebView() : null;
        Activity activity = (Activity) (oVarI != null ? oVarI.I() : null);
        kotlin.jvm.internal.o.d(activity);
        kotlin.jvm.internal.o.d(webView);
        m2.j("WebViewAddMinimizeTaskJSAPI", "addToStar: handleMsg", null);
        try {
            JSONObject jSONObject = new JSONObject(str);
            si4.c cVar = si4.d.f356659a;
            RectF rectFE = cVar.e(jSONObject);
            boolean zOptBoolean = jSONObject.optBoolean("coverImgSnapshot", false);
            float f16 = activity.getResources().getDisplayMetrics().density;
            RectF rectF = new RectF(rectFE);
            rectF.top *= f16;
            rectF.left *= f16;
            rectF.right *= f16;
            rectF.bottom *= f16;
            Rect rect = new Rect();
            rectF.roundOut(rect);
            if (zOptBoolean) {
                Bitmap bitmapG = webView.g();
                kotlin.jvm.internal.o.d(bitmapG);
                bitmapD = cVar.d(bitmapG, rect);
            }
            m2.j("WebViewAddMinimizeTaskJSAPI", "dl: onScreenshotCaptured, bitmap %s", bitmapD);
            cVar.a(activity, jSONObject, cVar.c(rectFE, webView), bitmapD);
            return g().toString();
        } catch (Exception e16) {
            m2.n("WebViewAddMinimizeTaskJSAPI", e16, "addToStar: exception", new Object[0]);
            throw e16;
        }
    }

    @Override // vh4.j
    public boolean d() {
        return com.tencent.mm.app.x.INSTANCE.f51246n;
    }

    @JavascriptInterface
    public String getCurrentUsername(String str) throws JSONException {
        if (!j1.a()) {
            return f().put("error", "not login").toString();
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("ret", 0);
        jSONObject.put(d4.COL_USERNAME, w1.s());
        return jSONObject.toString();
    }

    @JavascriptInterface
    public String getFinderItemDetail(String str) {
        Object objM311constructorimpl;
        JSONObject jSONObject;
        o oVarI = i();
        Context contextI = oVarI != null ? oVarI.I() : null;
        if (str != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                objM311constructorimpl = Result.m311constructorimpl(new JSONObject(str));
            } catch (Throwable th6) {
                Result.Companion companion2 = Result.INSTANCE;
                objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
            }
            if (Result.m317isFailureimpl(objM311constructorimpl)) {
                objM311constructorimpl = null;
            }
            jSONObject = (JSONObject) objM311constructorimpl;
        } else {
            jSONObject = null;
        }
        if (contextI == null || jSONObject == null) {
            return f().toString();
        }
        if (!(contextI instanceof MMSecDataActivity)) {
            return f().toString();
        }
        LifecycleScope lifecycleScopeB3 = ((mb3.b) d05.z.f207384a.a((AppCompatActivity) contextI).a(mb3.b.class)).B3();
        us4.i.d(lifecycleScopeB3, null, new f(contextI, jSONObject, lifecycleScopeB3, this, null), 1, null);
        return g().toString();
    }

    @JavascriptInterface
    public final String getFinderLivePreviewMicCover(String str) throws JSONException {
        BaseWebSearchWebView webView;
        Context contextI;
        try {
            JSONObject jSONObject = new JSONObject(str);
            m2.j("MicroMsg.WebSearch.BaseWebSearchJSApi", "getFinderLivePreviewMicCover " + jSONObject, null);
            String strOptString = jSONObject.optString("encryptedId");
            String str2 = strOptString == null ? "" : strOptString;
            String strOptString2 = jSONObject.optString("nonceId");
            String str3 = strOptString2 == null ? "" : strOptString2;
            String strOptString3 = jSONObject.optString("requestId");
            jSONObject.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE);
            o oVarI = i();
            al2 al2VarAa = (oVarI == null || (contextI = oVarI.I()) == null) ? null : ((a8) ((i9) n0.c(i9.class))).aa(contextI);
            x0 x0Var = (x0) n0.c(x0.class);
            o oVarI2 = i();
            ((v4) x0Var).Fe(str2, str3, oVarI2 != null ? oVarI2.I() : null, new g(strOptString3, this), al2VarAa);
            return g().toString();
        } catch (Exception e16) {
            m2.e("MicroMsg.WebSearch.BaseWebSearchJSApi", "getFinderLivePreviewMicCover ex:" + e16.getMessage(), null);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.putOpt("ret", -1);
            jSONObject2.putOpt("err_msg", "Invalid input parameters:" + e16.getMessage());
            jSONObject2.putOpt("requestId", "");
            o oVarI3 = i();
            if (oVarI3 != null && (webView = oVarI3.getWebView()) != null) {
                String string = jSONObject2.toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                try {
                    m2.j("MicroMsg.WebSearch.WebSearchJSApiNotifier", "notifyJsEvent %s %s", "onGetFinderLivePreviewMicCover", string);
                    String str4 = String.format("javascript:window['%s'] && %s(%s)", Arrays.copyOf(new Object[]{"onGetFinderLivePreviewMicCover", "onGetFinderLivePreviewMicCover", string}, 3));
                    kotlin.jvm.internal.o.f(str4, "format(...)");
                    ah0.v.V(new vh4.h0(webView, str4));
                } catch (Exception e17) {
                    m2.n("MicroMsg.WebSearch.WebSearchJSApiNotifier", e17, "notifyJsEvent", new Object[0]);
                }
            }
            return g().toString();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x0074 A[PHI: r19 r20
  0x0074: PHI (r19v3 java.lang.String) = (r19v2 java.lang.String), (r19v2 java.lang.String), (r19v4 java.lang.String) binds: [B:120:0x00b3, B:122:0x00b9, B:110:0x006c] A[DONT_GENERATE, DONT_INLINE]
  0x0074: PHI (r20v2 java.lang.String) = (r20v1 java.lang.String), (r20v1 java.lang.String), (r20v3 java.lang.String) binds: [B:120:0x00b3, B:122:0x00b9, B:110:0x006c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0143  */
    @android.webkit.JavascriptInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String getFinderLivePreviewUrl(java.lang.String r22) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 384
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ti4.l.getFinderLivePreviewUrl(java.lang.String):java.lang.String");
    }

    @JavascriptInterface
    public String getNetworkType(String str) throws JSONException {
        m2.j("MicroMsg.WebSearch.BaseWebSearchJSApi", "getNetworkType %s", str);
        try {
            JSONObject jSONObjectG = g();
            String strJ = j();
            jSONObjectG.put("subtype", strJ);
            if (kotlin.jvm.internal.o.b(strJ, "wifi")) {
                jSONObjectG.put("err_msg", "network_type:wifi");
            } else if (kotlin.jvm.internal.o.b(strJ, "fail")) {
                jSONObjectG.put("err_msg", "network_type:fail");
            } else {
                jSONObjectG.put("err_msg", "network_type:wwan");
            }
            return jSONObjectG.toString();
        } catch (Exception unused) {
            return f().toString();
        }
    }

    @JavascriptInterface
    public String getSearchDisplayNameList(String str) throws JSONException {
        try {
            JSONArray jSONArray = new JSONArray(new JSONObject(str).optString("data"));
            JSONArray jSONArray2 = new JSONArray();
            int length = jSONArray.length();
            for (int i16 = 0; i16 < length; i16++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i16);
                String string = "";
                String string2 = jSONObject.has(d4.COL_ID) ? jSONObject.getString(d4.COL_ID) : "";
                if (jSONObject.has("userName")) {
                    string = jSONObject.getString("userName");
                }
                ((o53.a) ((u0) n0.c(u0.class))).getClass();
                String strC = x1.c(string);
                d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(string, true);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(d4.COL_ID, string2);
                jSONObject2.put("userName", string);
                jSONObject2.put("displayName", strC);
                jSONObject2.put("displaySex", d3VarN.I);
                jSONArray2.put(jSONObject2);
            }
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("ret", 0);
            jSONObject3.put("data", jSONArray2.toString());
            return jSONObject3.toString();
        } catch (Exception e16) {
            m2.n("MicroMsg.WebSearch.BaseWebSearchJSApi", e16, "getSearchDisplayNameList", new Object[0]);
            return f().toString();
        }
    }

    public boolean h(String str) {
        if (str == null || str.length() == 0) {
            m2.e("MicroMsg.WebSearch.BaseWebSearchJSApi", "doProfile fail, username is null", null);
            return false;
        }
        Intent intent = new Intent();
        intent.putExtra("Contact_User", str);
        intent.putExtra("Contact_Scene", 174);
        intent.putExtra("force_get_contact", true);
        intent.putExtra("key_use_new_contact_profile", true);
        o oVarI = i();
        oq4.l.j(oVarI != null ? oVarI.I() : null, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
        return true;
    }

    @JavascriptInterface
    public final String hideVKB(String str) {
        o oVarI = i();
        if (oVarI != null) {
            oVarI.hideVKB();
        }
        String string = g().toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    public final o i() {
        vh4.c cVar = this.f381850a;
        if (cVar instanceof o) {
            return (o) cVar;
        }
        return null;
    }

    @JavascriptInterface
    public String isMinimizeTaskEnabled(String str) {
        String string = g().put("data", ((p1) ((l0) n0.c(l0.class))).da() ? 1 : 0).toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        m2.j("WebViewIsMinimizeTaskEnabledJSAPI", "addToStar: handleMsg -> %s", string);
        return string;
    }

    @JavascriptInterface
    public String isTaskMinimized(String str) {
        JSONObject jSONObject = new JSONObject(str);
        if (!jSONObject.has("bizName") || !jSONObject.has("bizKey")) {
            return f().toString();
        }
        String strOptString = jSONObject.optString("bizName");
        int i16 = (!kotlin.jvm.internal.o.b(strOptString, "k1kVideo") && kotlin.jvm.internal.o.b(strOptString, oa.a.SEARCH)) ? 30 : 27;
        String strOptString2 = jSONObject.optString("bizKey");
        kotlin.jvm.internal.o.d(strOptString2);
        l0 l0Var = (l0) n0.c(l0.class);
        MultiTaskInfo multiTaskInfo = new MultiTaskInfo();
        multiTaskInfo.field_id = strOptString2;
        multiTaskInfo.field_type = i16;
        String string = g().put("data", ((p1) l0Var).sa(multiTaskInfo) ? 1 : 0).toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        m2.j("WebViewIsTaskMinimizedJSAPI", "isTaskMinimized: handleMsg(%s) -> %s", str, string);
        return string;
    }

    public String j() {
        return w4.y(a3.f181960a) ? "wifi" : l2.k() ? "wangka" : w4.r(a3.f181960a) ? "5g" : w4.q(a3.f181960a) ? "4g" : w4.p(a3.f181960a) ? "3g" : w4.o(a3.f181960a) ? "2g" : !w4.s(a3.f181960a) ? "fail" : "";
    }

    public int k() {
        return 1;
    }

    public final void l(boolean z16) {
        BaseWebSearchWebView webView;
        o oVarI = i();
        if (oVarI == null || (webView = oVarI.getWebView()) == null) {
            return;
        }
        String string = (z16 ? g() : f()).toString();
        kotlin.jvm.internal.o.d(string);
        try {
            m2.j("MicroMsg.WebSearch.WebSearchJSApiNotifier", "notifyJsEvent %s %s", "onOpenLiteApp", string);
            String str = String.format("javascript:window['%s'] && %s(%s)", Arrays.copyOf(new Object[]{"onOpenLiteApp", "onOpenLiteApp", string}, 3));
            kotlin.jvm.internal.o.f(str, "format(...)");
            ah0.v.V(new vh4.h0(webView, str));
        } catch (Exception e16) {
            m2.n("MicroMsg.WebSearch.WebSearchJSApiNotifier", e16, "notifyJsEvent", new Object[0]);
        }
    }

    @JavascriptInterface
    public String log(String str) {
        m2.j("MicroMsg.WebSearch.BaseWebSearchJSApi", "log: %s", str);
        return g().toString();
    }

    public final String m(int i16, String errMsg, String json, String str) {
        BaseWebSearchWebView webView;
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        kotlin.jvm.internal.o.g(json, "json");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("retCode", i16);
            jSONObject.put("errMsg", errMsg);
            jSONObject.put("json", json);
            if (str == null) {
                str = "";
            }
            jSONObject.put("requestId", str);
            o oVarI = i();
            if (oVarI != null && (webView = oVarI.getWebView()) != null) {
                String string = jSONObject.toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                try {
                    m2.j("MicroMsg.WebSearch.WebSearchJSApiNotifier", "notifyJsEvent %s %s", "onSearchWebQueryReady", string);
                    String str2 = String.format("javascript:window['%s'] && %s(%s)", Arrays.copyOf(new Object[]{"onSearchWebQueryReady", "onSearchWebQueryReady", string}, 3));
                    kotlin.jvm.internal.o.f(str2, "format(...)");
                    ah0.v.V(new vh4.h0(webView, str2));
                } catch (Exception e16) {
                    m2.n("MicroMsg.WebSearch.WebSearchJSApiNotifier", e16, "notifyJsEvent", new Object[0]);
                }
            }
            return g().toString();
        } catch (Exception unused) {
            return f().toString();
        }
    }

    @JavascriptInterface
    public String openFinderFeed(String str) throws JSONException {
        Context contextI;
        try {
            m2.j("MicroMsg.WebSearch.BaseWebSearchJSApi", "openFinderFeed %s", str);
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("feedId", jSONObject.optString("feedId", ""));
            jSONObject2.put("extInfo", new JSONObject(jSONObject.optString("extInfo", "")));
            Intent intent = new Intent();
            ((w6) ((f5) n0.c(f5.class))).Rb(7, 2, 25, intent);
            ((f5) n0.c(f5.class)).getClass();
            a1 a1Var = a1.f11528a;
            o oVarI = i();
            if (oVarI == null || (contextI = oVarI.I()) == null) {
                contextI = a3.f181960a;
            }
            kotlin.jvm.internal.o.d(contextI);
            String string = jSONObject2.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            a1Var.x(contextI, string, intent);
            return g().toString();
        } catch (Exception e16) {
            m2.n("MicroMsg.WebSearch.BaseWebSearchJSApi", e16, "openFinderFeed", new Object[0]);
            return f().toString();
        }
    }

    @JavascriptInterface
    public String openFinderProfile(String str) {
        Context contextI;
        try {
            m2.j("MicroMsg.WebSearch.BaseWebSearchJSApi", "openFinderProfile %s", str);
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("userName", "");
            int iOptInt = jSONObject.optInt("commentScene", 0);
            String strOptString2 = jSONObject.optString("reportExtraInfo", "");
            if (iOptInt == 0) {
                iOptInt = 7;
            }
            Intent intent = new Intent();
            intent.putExtra("finder_username", strOptString);
            intent.putExtra("report_scene", 15);
            intent.putExtra("key_enter_profile_type", 1);
            intent.putExtra("key_extra_info", strOptString2);
            ((w6) ((f5) n0.c(f5.class))).Rb(iOptInt, 2, 32, intent);
            ((f5) n0.c(f5.class)).getClass();
            a1 a1Var = a1.f11528a;
            o oVarI = i();
            if (oVarI == null || (contextI = oVarI.I()) == null) {
                contextI = a3.f181960a;
            }
            kotlin.jvm.internal.o.d(contextI);
            a1Var.t(contextI, intent);
            return g().toString();
        } catch (Exception e16) {
            m2.n("MicroMsg.WebSearch.BaseWebSearchJSApi", e16, com.tencent.mm.plugin.appbrand.jsapi.finder.g0.NAME, new Object[0]);
            return f().toString();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JavascriptInterface
    public String openFinderSearchView(String str) {
        JSONObject jSONObjectM311constructorimpl;
        o oVarI = i();
        Context contextI = oVarI != null ? oVarI.I() : null;
        if (str != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                jSONObjectM311constructorimpl = Result.m311constructorimpl(new JSONObject(str));
            } catch (Throwable th6) {
                Result.Companion companion2 = Result.INSTANCE;
                jSONObjectM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
            }
            jSONObject = Result.m317isFailureimpl(jSONObjectM311constructorimpl) ? null : jSONObjectM311constructorimpl;
        }
        return (contextI == null || jSONObject == null) ? f().toString() : ((fp2.i) ((oa) n0.c(oa.class))).aa(contextI, jSONObject) ? g().toString() : f().toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JavascriptInterface
    public String openFinderTimeLineView(String str) {
        JSONObject jSONObjectM311constructorimpl;
        o oVarI = i();
        Context contextI = oVarI != null ? oVarI.I() : null;
        if (str != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                jSONObjectM311constructorimpl = Result.m311constructorimpl(new JSONObject(str));
            } catch (Throwable th6) {
                Result.Companion companion2 = Result.INSTANCE;
                jSONObjectM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
            }
            jSONObject = Result.m317isFailureimpl(jSONObjectM311constructorimpl) ? null : jSONObjectM311constructorimpl;
        }
        return (contextI == null || jSONObject == null) ? f().toString() : ((fp2.i) ((oa) n0.c(oa.class))).da(contextI, jSONObject) ? g().toString() : f().toString();
    }

    @JavascriptInterface
    public String openFinderView(String str) throws JSONException {
        Context contextI;
        m2.j("MicroMsg.WebSearch.BaseWebSearchJSApi", "openFinderView params=" + str, null);
        if (str == null) {
            return f().toString();
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("extInfo", new JSONObject(jSONObject.optString("extInfo", "")));
            ((f5) n0.c(f5.class)).getClass();
            a1 a1Var = a1.f11528a;
            o oVarI = i();
            if (oVarI == null || (contextI = oVarI.I()) == null) {
                contextI = a3.f181960a;
            }
            Context context = contextI;
            kotlin.jvm.internal.o.d(context);
            m9.d(a1Var, context, jSONObject2.toString(), null, this.f364832c, 4, null);
            return g().toString();
        } catch (Exception e16) {
            m2.n("MicroMsg.WebSearch.BaseWebSearchJSApi", e16, "openFinderView", new Object[0]);
            return f().toString();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:156:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x00b4 A[Catch: JSONException -> 0x01a2, Exception -> 0x02b9, TRY_LEAVE, TryCatch #0 {JSONException -> 0x01a2, blocks: (B:154:0x009e, B:157:0x00a5, B:158:0x00a8, B:160:0x00b4, B:163:0x00c5, B:165:0x00d5, B:167:0x00da, B:168:0x00e4, B:170:0x00ea, B:172:0x00f6, B:174:0x00fc, B:176:0x0102, B:178:0x0108, B:180:0x010e, B:182:0x0114, B:184:0x0124, B:186:0x012c, B:188:0x0132, B:189:0x0136, B:191:0x013e, B:193:0x0144, B:194:0x0146, B:196:0x014e, B:198:0x0154, B:199:0x0156, B:201:0x015e, B:202:0x0164, B:205:0x016e, B:207:0x0180, B:214:0x01a9, B:216:0x01b4, B:218:0x01c1, B:223:0x01e4, B:227:0x01f0, B:228:0x01f4, B:230:0x01fa, B:232:0x0202, B:233:0x020a, B:235:0x0218, B:236:0x021d, B:219:0x01cc, B:221:0x01d5, B:222:0x01dd), top: B:256:0x009e, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:212:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x01b4 A[Catch: JSONException -> 0x01a2, Exception -> 0x02b9, TryCatch #0 {JSONException -> 0x01a2, blocks: (B:154:0x009e, B:157:0x00a5, B:158:0x00a8, B:160:0x00b4, B:163:0x00c5, B:165:0x00d5, B:167:0x00da, B:168:0x00e4, B:170:0x00ea, B:172:0x00f6, B:174:0x00fc, B:176:0x0102, B:178:0x0108, B:180:0x010e, B:182:0x0114, B:184:0x0124, B:186:0x012c, B:188:0x0132, B:189:0x0136, B:191:0x013e, B:193:0x0144, B:194:0x0146, B:196:0x014e, B:198:0x0154, B:199:0x0156, B:201:0x015e, B:202:0x0164, B:205:0x016e, B:207:0x0180, B:214:0x01a9, B:216:0x01b4, B:218:0x01c1, B:223:0x01e4, B:227:0x01f0, B:228:0x01f4, B:230:0x01fa, B:232:0x0202, B:233:0x020a, B:235:0x0218, B:236:0x021d, B:219:0x01cc, B:221:0x01d5, B:222:0x01dd), top: B:256:0x009e, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:222:0x01dd A[Catch: JSONException -> 0x01a2, Exception -> 0x02b9, TryCatch #0 {JSONException -> 0x01a2, blocks: (B:154:0x009e, B:157:0x00a5, B:158:0x00a8, B:160:0x00b4, B:163:0x00c5, B:165:0x00d5, B:167:0x00da, B:168:0x00e4, B:170:0x00ea, B:172:0x00f6, B:174:0x00fc, B:176:0x0102, B:178:0x0108, B:180:0x010e, B:182:0x0114, B:184:0x0124, B:186:0x012c, B:188:0x0132, B:189:0x0136, B:191:0x013e, B:193:0x0144, B:194:0x0146, B:196:0x014e, B:198:0x0154, B:199:0x0156, B:201:0x015e, B:202:0x0164, B:205:0x016e, B:207:0x0180, B:214:0x01a9, B:216:0x01b4, B:218:0x01c1, B:223:0x01e4, B:227:0x01f0, B:228:0x01f4, B:230:0x01fa, B:232:0x0202, B:233:0x020a, B:235:0x0218, B:236:0x021d, B:219:0x01cc, B:221:0x01d5, B:222:0x01dd), top: B:256:0x009e, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:225:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0202 A[Catch: JSONException -> 0x01a2, Exception -> 0x02b9, TryCatch #0 {JSONException -> 0x01a2, blocks: (B:154:0x009e, B:157:0x00a5, B:158:0x00a8, B:160:0x00b4, B:163:0x00c5, B:165:0x00d5, B:167:0x00da, B:168:0x00e4, B:170:0x00ea, B:172:0x00f6, B:174:0x00fc, B:176:0x0102, B:178:0x0108, B:180:0x010e, B:182:0x0114, B:184:0x0124, B:186:0x012c, B:188:0x0132, B:189:0x0136, B:191:0x013e, B:193:0x0144, B:194:0x0146, B:196:0x014e, B:198:0x0154, B:199:0x0156, B:201:0x015e, B:202:0x0164, B:205:0x016e, B:207:0x0180, B:214:0x01a9, B:216:0x01b4, B:218:0x01c1, B:223:0x01e4, B:227:0x01f0, B:228:0x01f4, B:230:0x01fa, B:232:0x0202, B:233:0x020a, B:235:0x0218, B:236:0x021d, B:219:0x01cc, B:221:0x01d5, B:222:0x01dd), top: B:256:0x009e, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0218 A[Catch: JSONException -> 0x01a2, Exception -> 0x02b9, TryCatch #0 {JSONException -> 0x01a2, blocks: (B:154:0x009e, B:157:0x00a5, B:158:0x00a8, B:160:0x00b4, B:163:0x00c5, B:165:0x00d5, B:167:0x00da, B:168:0x00e4, B:170:0x00ea, B:172:0x00f6, B:174:0x00fc, B:176:0x0102, B:178:0x0108, B:180:0x010e, B:182:0x0114, B:184:0x0124, B:186:0x012c, B:188:0x0132, B:189:0x0136, B:191:0x013e, B:193:0x0144, B:194:0x0146, B:196:0x014e, B:198:0x0154, B:199:0x0156, B:201:0x015e, B:202:0x0164, B:205:0x016e, B:207:0x0180, B:214:0x01a9, B:216:0x01b4, B:218:0x01c1, B:223:0x01e4, B:227:0x01f0, B:228:0x01f4, B:230:0x01fa, B:232:0x0202, B:233:0x020a, B:235:0x0218, B:236:0x021d, B:219:0x01cc, B:221:0x01d5, B:222:0x01dd), top: B:256:0x009e, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:239:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x028a A[Catch: Exception -> 0x02b9, TryCatch #4 {Exception -> 0x02b9, blocks: (B:136:0x003e, B:139:0x006b, B:141:0x0072, B:142:0x0077, B:154:0x009e, B:158:0x00a8, B:160:0x00b4, B:165:0x00d5, B:168:0x00e4, B:170:0x00ea, B:172:0x00f6, B:174:0x00fc, B:176:0x0102, B:178:0x0108, B:180:0x010e, B:182:0x0114, B:184:0x0124, B:186:0x012c, B:188:0x0132, B:189:0x0136, B:191:0x013e, B:193:0x0144, B:194:0x0146, B:196:0x014e, B:198:0x0154, B:199:0x0156, B:201:0x015e, B:202:0x0164, B:205:0x016e, B:207:0x0180, B:214:0x01a9, B:216:0x01b4, B:218:0x01c1, B:223:0x01e4, B:228:0x01f4, B:230:0x01fa, B:232:0x0202, B:233:0x020a, B:235:0x0218, B:236:0x021d, B:237:0x0221, B:241:0x023f, B:243:0x0284, B:246:0x028c, B:245:0x028a, B:219:0x01cc, B:221:0x01d5, B:222:0x01dd, B:250:0x02ad, B:151:0x0088), top: B:261:0x003e }] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.String] */
    @android.webkit.JavascriptInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String openLiteApp(java.lang.String r32) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 713
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ti4.l.openLiteApp(java.lang.String):java.lang.String");
    }

    @JavascriptInterface
    public String openMusicPage(String str) {
        try {
            k0.f364830a.a(new JSONObject(str), true);
            return g().toString();
        } catch (Exception unused) {
            return f().toString();
        }
    }

    @JavascriptInterface
    public String playMusic(String str) {
        try {
            k0.f364830a.a(new JSONObject(str), false);
            return g().toString();
        } catch (Exception unused) {
            return f().toString();
        }
    }

    @JavascriptInterface
    public String preloadFinderFeed(String str) throws JSONException {
        JSONArray jSONArrayOptJSONArray;
        int iOptInt;
        long jLongValue;
        try {
            JSONObject jSONObject = new JSONObject(str);
            jSONArrayOptJSONArray = jSONObject.optJSONArray("items");
            iOptInt = jSONObject.optInt("batchLoadScene", 0);
        } catch (Exception e16) {
            m2.n("MicroMsg.WebSearch.BaseWebSearchJSApi", e16, "", new Object[0]);
        }
        if (jSONArrayOptJSONArray == null) {
            return g().toString();
        }
        LinkedList linkedList = new LinkedList();
        int length = jSONArrayOptJSONArray.length();
        if (length > 20) {
            length = 20;
        }
        m2.j("MicroMsg.WebSearch.BaseWebSearchJSApi", "preloadFinderFeed %s", str);
        for (int i16 = 0; i16 < length; i16++) {
            yq0 yq0Var = new yq0();
            Object obj = jSONArrayOptJSONArray.get(i16);
            kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type org.json.JSONObject");
            JSONObject jSONObject2 = (JSONObject) obj;
            String string = jSONObject2.getString("feedId");
            if (string != null) {
                jLongValue = string.length() == 0 ? 0L : new BigInteger(string).longValue();
            }
            yq0Var.set(0, Long.valueOf(jLongValue));
            yq0Var.set(1, jSONObject2.getString("encryptId"));
            yq0Var.set(2, jSONObject2.getString("nonceId"));
            linkedList.add(yq0Var);
        }
        ((w6) ((f5) n0.c(f5.class))).Sf(linkedList, 39, iOptInt);
        return g().toString();
    }

    @JavascriptInterface
    public String profile(String str) {
        try {
            m2.j("MicroMsg.WebSearch.BaseWebSearchJSApi", "profile %s", str);
            return h(new JSONObject(str).optString(d4.COL_USERNAME, "")) ? g().toString() : f().toString();
        } catch (Exception e16) {
            m2.n("MicroMsg.WebSearch.BaseWebSearchJSApi", e16, com.tencent.mm.plugin.appbrand.jsapi.finder.g0.NAME, new Object[0]);
            return f().toString();
        }
    }

    @JavascriptInterface
    public String querySearchWeb(String str) {
        a aVarD;
        m2.j("MicroMsg.WebSearch.BaseWebSearchJSApi", "querySearchWeb " + str, null);
        if (str == null) {
            return f().toString();
        }
        o oVarI = i();
        if (oVarI != null && (aVarD = oVarI.d()) != null) {
            JSONObject jSONObject = new JSONObject(str);
            j1.d().g(new m1(jSONObject.optString("requestId", ""), jSONObject.optString("commReq", ""), aVarD.a()));
        }
        return g().toString();
    }

    @JavascriptInterface
    public String removeMinimizeTask(String str) {
        Context contextI;
        JSONObject jSONObject = new JSONObject(str);
        if (!jSONObject.has("bizName") || !jSONObject.has("bizKey")) {
            return f().toString();
        }
        String strOptString = jSONObject.optString("bizName");
        si4.c cVar = si4.d.f356659a;
        int iB = cVar.b(strOptString);
        String strOptString2 = jSONObject.optString("bizKey");
        kotlin.jvm.internal.o.d(strOptString2);
        o oVarI = i();
        if (oVarI == null || (contextI = oVarI.I()) == null) {
            contextI = a3.f181960a;
        }
        kotlin.jvm.internal.o.d(contextI);
        cVar.f(iB, strOptString2, contextI);
        m2.j("WebViewRemoveMinimizeTaskJSAPI", "removeMinimizeTask: handleMsg(%s)", str);
        return g().toString();
    }

    @JavascriptInterface
    public String reportIDKey(String str) {
        m2.j("MicroMsg.WebSearch.BaseWebSearchJSApi", "reportIDKey %s", str);
        try {
            JSONObject jSONObject = new JSONObject(str);
            ql3.f.INSTANCE.idkeyStat(jSONObject.optInt(d4.COL_ID, 0), jSONObject.optInt("key", 0), jSONObject.optInt("value", 0), false);
            return g().toString();
        } catch (Exception e16) {
            m2.n("MicroMsg.WebSearch.BaseWebSearchJSApi", e16, "reportIdKey", new Object[0]);
            return f().toString();
        }
    }

    @JavascriptInterface
    public final String reportKV(String str) {
        m2.j("MicroMsg.WebSearch.BaseWebSearchJSApi", "reportKV %s", str);
        try {
            JSONObject jSONObject = new JSONObject(str);
            ql3.f.INSTANCE.kvStat(jSONObject.optInt("logid"), jSONObject.optString("msg", ""));
            return g().toString();
        } catch (Exception e16) {
            m2.n("MicroMsg.WebSearch.BaseWebSearchJSApi", e16, "reportIdKey", new Object[0]);
            return f().toString();
        }
    }

    @JavascriptInterface
    public final String reportSearchRealTimeStatistics(String str) {
        m2.j("MicroMsg.WebSearch.BaseWebSearchJSApi", "reportSearchRealTimeStatistics %s", str);
        try {
            JSONObject jSONObject = new JSONObject(str);
            de5 de5Var = new de5();
            de5Var.f397325t = jSONObject.optString("logString", "");
            if (k() == 1) {
                j1.d().g(new mh4.u1(de5Var));
            } else {
                j1.d().g(new o1(de5Var));
            }
            return g().toString();
        } catch (Exception e16) {
            m2.n("MicroMsg.WebSearch.BaseWebSearchJSApi", e16, "reportSearchRealTimeStatistics", new Object[0]);
            return f().toString();
        }
    }

    @JavascriptInterface
    public String reportSearchStatistics(String str) {
        m2.j("MicroMsg.WebSearch.BaseWebSearchJSApi", "reportSearchStatistics %s", str);
        try {
            JSONObject jSONObject = new JSONObject(str);
            ql3.f.INSTANCE.kvStat(jSONObject.optInt("logId", 0), jSONObject.optString("logString", ""));
            return g().toString();
        } catch (Exception e16) {
            m2.n("MicroMsg.WebSearch.BaseWebSearchJSApi", e16, "reportSearchStatistics", new Object[0]);
            return f().toString();
        }
    }

    @JavascriptInterface
    public String showNewLifeSwitch(String str) {
        try {
            m2.j("MicroMsg.WebSearch.BaseWebSearchJSApi", "showNewLifeSwitch %s", str);
            new JSONObject(str);
            return g().toString();
        } catch (Exception e16) {
            m2.n("MicroMsg.WebSearch.BaseWebSearchJSApi", e16, "showNewLifeSwitch", new Object[0]);
            return f().toString();
        }
    }

    @JavascriptInterface
    public final String showVKB(String str) {
        o oVarI = i();
        if (oVarI != null) {
            oVarI.showVKB();
        }
        String string = g().toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    @JavascriptInterface
    public void vibrateShort(String str) {
        k0.f364830a.e(str);
    }
}
