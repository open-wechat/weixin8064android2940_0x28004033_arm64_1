package gj4;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.webkit.JavascriptInterface;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.R;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.websearch.webview.BaseWebSearchWebView;
import com.tencent.mm.plugin.webview.core.u3;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;
import com.tencent.mm.pluginsdk.ui.tools.z8;
import com.tencent.mm.protocal.JsapiPermissionWrapper;
import com.tencent.mm.sdk.platformtools.m6;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.MMWebView;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;
import gl.d4;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import yb0.k3;

/* loaded from: classes6.dex */
public class m implements kj4.a, h, g, yb0.r2 {
    public final gk4.b A;
    public String B;
    public String C;
    public final rj.l D;
    public ij4.a E;
    public b3 F;
    public final HashMap G;
    public JsapiPermissionWrapper H;
    public Bundle I;

    /* renamed from: J */
    public boolean f247422J;
    public String K;
    public String L;
    public volatile String M;
    public volatile int N;
    public long O;
    public com.tencent.mm.plugin.webview.webcompt.y1 P;

    /* renamed from: a */
    public final MMWebView f247423a;

    /* renamed from: b */
    public String f247424b;

    /* renamed from: c */
    public Context f247425c;

    /* renamed from: d */
    public final List f247426d;

    /* renamed from: e */
    public final LinkedList f247427e;

    /* renamed from: f */
    public q3 f247428f;

    /* renamed from: g */
    public Map f247429g;

    /* renamed from: h */
    public boolean f247430h;

    /* renamed from: i */
    public boolean f247431i;

    /* renamed from: j */
    public boolean f247432j;

    /* renamed from: k */
    public long f247433k;

    /* renamed from: l */
    public boolean f247434l;

    /* renamed from: m */
    public com.tencent.mm.plugin.webview.stub.v0 f247435m;

    /* renamed from: n */
    public com.tencent.mm.plugin.webview.stub.z0 f247436n;

    /* renamed from: o */
    public com.tencent.mm.plugin.webview.core.q0 f247437o;

    /* renamed from: p */
    public final com.tencent.mm.plugin.webview.permission.v f247438p;

    /* renamed from: q */
    public boolean f247439q;

    /* renamed from: r */
    public String f247440r;

    /* renamed from: s */
    public boolean f247441s;

    /* renamed from: t */
    public int f247442t;

    /* renamed from: u */
    public o2 f247443u;

    /* renamed from: v */
    public final Set f247444v;

    /* renamed from: w */
    public final boolean f247445w;

    /* renamed from: x */
    public final i f247446x;

    /* renamed from: y */
    public final List f247447y;

    /* renamed from: z */
    public final a3 f247448z;

    public m() {
        this.f247424b = null;
        this.f247426d = new LinkedList();
        this.f247427e = new LinkedList();
        this.f247428f = null;
        this.f247430h = false;
        this.f247431i = false;
        this.f247432j = true;
        this.f247433k = 0L;
        this.f247434l = false;
        this.f247439q = false;
        this.f247440r = "";
        this.f247441s = false;
        this.f247444v = null;
        this.f247445w = false;
        this.f247446x = null;
        this.f247447y = new ArrayList();
        this.f247448z = new a3();
        u3 u3Var = u3.f171966a;
        this.D = new rj.l(((Number) ((oh5.n) u3.f171968c).getValue()).intValue());
        this.E = null;
        this.F = null;
        this.G = new HashMap();
        this.f247422J = false;
        new LinkedList();
        this.M = null;
        this.N = 0;
        this.O = 0L;
        this.A = new gk4.b(this);
    }

    public static void g(m mVar) {
        LinkedList linkedList = (LinkedList) mVar.f247426d;
        if (linkedList.size() <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "dealMsgQueue fail, resultValueList is empty", null);
            return;
        }
        StringBuilder sb6 = new StringBuilder("dealMsgQueue, pre msgList = ");
        LinkedList linkedList2 = mVar.f247427e;
        sb6.append(linkedList2.size());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", sb6.toString(), null);
        List listB = z2.b((String) linkedList.remove(0), mVar.f247439q, mVar.f247440r);
        if (!x8.L0(listB)) {
            linkedList2.addAll(listB);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "now msg list size : %d", Integer.valueOf(linkedList2.size()));
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "dealMsgQueue, post msgList = " + linkedList2.size(), null);
        mVar.k();
        q3 q3Var = mVar.f247428f;
        if (q3Var != null) {
            q3Var.post(new e2(mVar));
        }
    }

    public static String h(m mVar, String str) {
        String url = mVar.f247423a.getUrl();
        try {
            String str2 = vj0.b.o() + rj.r.b(url + str);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "generate upload file name, url=%s, tag=%s, fullName=%s", url, str, str2);
            return str2;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "generating temp file name failed, url is " + url, null);
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiHandler", e16, "", new Object[0]);
            return null;
        }
    }

    public static String s(String str) {
        Object[] objArr = new Object[1];
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        objArr[0] = str;
        return String.format("javascript:WeixinJSBridge._handleMessageFromWeixin(%s)", objArr);
    }

    public void A(String str, long j16, int i16, float f16) {
        if (!this.f247431i) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onDownloadStateChange fail, not ready", null);
            return;
        }
        HashMap map = new HashMap();
        map.put("appid", str);
        map.put("download_id", Long.valueOf(j16));
        map.put("progress", Integer.valueOf(i16));
        map.put("progress_float", Float.valueOf(f16));
        x3.h(new p(this, x2.c("wxdownload:progress_change", map, this.f247439q, this.f247440r)));
    }

    public final boolean A0() {
        if (!this.f247432j) {
            u3 u3Var = u3.f171966a;
            return ((Boolean) ((oh5.n) u3.f171969d).getValue()).booleanValue() && System.currentTimeMillis() - this.f247433k > ((long) ((Number) ((oh5.n) u3.f171967b).getValue()).intValue()) && !(this.f247423a instanceof BaseWebSearchWebView);
        }
        return false;
    }

    public void B(Bundle bundle, String str) {
        if (!this.f247431i || bundle == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onDownloadStateChange fail, not ready", null);
            return;
        }
        long j16 = bundle.getLong("download_manager_downloadid");
        String string = bundle.getString("download_manager_appid", "");
        int i16 = bundle.getInt("download_manager_errcode");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "onDownloadStateChange, downloadId = " + j16 + ", state = " + str + ", errCode = " + i16, null);
        HashMap map = new HashMap();
        map.put("appid", string);
        map.put("download_id", Long.valueOf(j16));
        map.put("err_code", Integer.valueOf(i16));
        map.put("state", str);
        x3.h(new o(this, x2.c("wxdownload:state_change", map, this.f247439q, this.f247440r)));
    }

    public void B0() throws JSONException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "updateRandomStr", null);
        if (this.f247439q && z8.n()) {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("__event_id", "sys:updateRandomStr");
                jSONObject2.put("randomStr", this.f247440r);
                jSONObject.put("__json_message", jSONObject2);
                this.f247423a.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + jSONObject.toString() + ")", new k1(this));
            } catch (JSONException unused) {
            }
        }
    }

    public void C(String str, String str2) {
        if (this.f247431i) {
            HashMap map = new HashMap();
            map.put("videoVid", str);
            map.put("result", str2);
            map.put("action", "onEmbedMpVideoShare");
            this.f247423a.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + x2.c("onMPPageAction", map, this.f247439q, this.f247440r) + ")", null);
        }
    }

    public void D(boolean z16) {
        if (!this.f247431i) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onEmojiStoreShowLoading fail, not ready", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "onEmojiStoreShowLoading success, ready", null);
        HashMap map = new HashMap();
        map.put("needShow", Boolean.valueOf(z16));
        x3.h(new a2(this, x2.c("showLoading", map, this.f247439q, this.f247440r)));
    }

    public void E(String str, String str2, int i16, int i17, String str3, String str4) {
        if (!this.f247431i) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onEmoticonIsChosen fail, not ready", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "onEmoticonIsChosen success, ready", null);
        HashMap map = new HashMap();
        map.put("md5", str);
        map.put("thumbPath", str2);
        map.put("tab", Integer.valueOf(i16));
        map.put("asyncDownload", Integer.valueOf(i17));
        map.put("emojiUrl", str3);
        map.put("aesKey", str4);
        x3.h(new q1(this, x2.c("emoticonIsChosen", map, this.f247439q, this.f247440r)));
    }

    public void F() {
        if (this.f247431i) {
            this.f247423a.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + x2.c("onEnterFullscreen", new HashMap(), this.f247439q, this.f247440r) + ")", null);
        }
    }

    public void G() {
        if (this.f247431i) {
            this.f247423a.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + x2.c("onExitFullscreen", new HashMap(), this.f247439q, this.f247440r) + ")", null);
        }
    }

    public void H(HashMap map, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "onFavorite %b", Boolean.valueOf(this.f247431i));
        if (!this.f247431i) {
            try {
                this.f247435m.G6(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "favorite", this.f247442t);
                u0(w(map), "sendAppMessage");
                return;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiHandler", "jsapiBundlePutString, ex = " + e16.getMessage(), null);
                return;
            }
        }
        Bundle bundleV = v(1);
        if (bundleV != null && bundleV.getBoolean("WebViewShare_reslut", false)) {
            try {
                this.f247435m.G6(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "favorite", this.f247442t);
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiHandler", "jsapiBundlePutString, ex = " + e17.getMessage(), null);
            }
            u0(bundleV, "sendAppMessage");
            return;
        }
        HashMap map2 = new HashMap();
        map2.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "favorite");
        map2.put("favScene", Integer.valueOf(i16));
        this.f247423a.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + x2.c("menu:share:appmessage", map2, this.f247439q, this.f247440r) + ")", null);
        try {
            this.f247435m.G6(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "favorite", this.f247442t);
        } catch (Exception e18) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiHandler", "jsapiBundlePutString, ex = " + e18.getMessage(), null);
        }
    }

    public void I(String str, Map map) {
        if (x8.K0(str)) {
            return;
        }
        this.M = str;
        if (map == null || map.size() == 0) {
            this.N = 0;
        } else {
            this.N = 1;
        }
        x3.h(new q0(this, map, str, u(str, this.N)));
    }

    public void J(int i16, int i17) {
        if (!this.f247431i) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "not ready", null);
            return;
        }
        HashMap map = new HashMap();
        MMWebView mMWebView = this.f247423a;
        map.put("height", Integer.valueOf(Math.round(i16 / mMWebView.getMMDensity())));
        if (i17 != 0) {
            map.put("inputHeight", Integer.valueOf(Math.round(i17 / mMWebView.getMMDensity())));
        }
        x3.h(new m0(this, x2.c("onGetKeyboardHeight", map, this.f247439q, this.f247440r)));
    }

    public void K(String str) {
        if (!this.f247431i) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "not ready", null);
            return;
        }
        HashMap map = new HashMap();
        map.put("smiley", str);
        L(map);
    }

    public void L(Map map) {
        if (this.f247431i) {
            x3.h(new o0(this, x2.c(d51.d.NAME, map, this.f247439q, this.f247440r)));
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "not ready", null);
        }
    }

    public void M(String str, String str2, Map map, boolean z16) {
        q3 q3Var;
        if (!x8.K0(str)) {
            c(str, str2, map);
        }
        if (!z16 || (q3Var = this.f247428f) == null) {
            return;
        }
        q3Var.post(new r0(this));
    }

    public void N(String str, int i16) {
        if (!this.f247431i) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onImageDownloadProgress fail, not ready", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "onImageDownloadProgress, serverId id : %s, percent : %d", str, Integer.valueOf(i16));
        HashMap map = new HashMap();
        map.put("serverId", str);
        map.put("percent", Integer.valueOf(i16));
        x3.h(new c0(this, x2.c("onImageDownloadProgress", map, this.f247439q, this.f247440r)));
    }

    public void O(String str, int i16) {
        if (!this.f247431i) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onImageUploadProgress fail, not ready", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "onImageUploadProgress, local id : %s, percent : %d", str, Integer.valueOf(i16));
        HashMap map = new HashMap();
        map.put(d4.COL_LOCALID, str);
        map.put("percent", Integer.valueOf(i16));
        x3.h(new b0(this, x2.c("onImageUploadProgress", map, this.f247439q, this.f247440r)));
    }

    public void P(int i16, String str, String str2, String str3, String str4) {
        if (!this.f247431i) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "%s fail, not ready", str4);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "%s success, ready", str4);
        HashMap map = new HashMap();
        map.put("retCode", Integer.valueOf(i16));
        map.put("errMsg", str);
        map.put("json", str2);
        if (!x8.K0(str3)) {
            map.put("requestId", str3);
        }
        x3.h(new v1(this, x2.c(str4, map, this.f247439q, this.f247440r), str4));
    }

    public void Q(String str, int i16, String str2, int i17, int i18) {
        if (this.f247431i) {
            HashMap map = new HashMap();
            map.put("action", str);
            map.put("personal_comment_id", Integer.valueOf(i16));
            if ("praiseComment".equals(str)) {
                map.put("reply_id", Integer.valueOf(i17));
                map.put("is_like", Integer.valueOf(i18));
            } else {
                map.put("replyId", Integer.valueOf(i17));
                map.put(Scopes.OPEN_ID, str2);
            }
            this.f247423a.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + x2.c("onMPPageAction", map, this.f247439q, this.f247440r) + ")", null);
        }
    }

    public void R(String str, int i16) {
        if (this.f247431i) {
            HashMap map = new HashMap();
            map.put("action", str);
            map.put("shareFuncFlag", Integer.valueOf(i16));
            this.f247423a.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + x2.c("onMPPageAction", map, this.f247439q, this.f247440r) + ")", null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void S(java.lang.String r7) {
        /*
            r6 = this;
            boolean r0 = r6.f247431i
            java.lang.String r1 = "MicroMsg.JsApiHandler"
            r2 = 0
            if (r0 != 0) goto Ld
            java.lang.String r7 = "not ready"
            com.tencent.mm.sdk.platformtools.m2.e(r1, r7, r2)
            return
        Ld:
            com.tencent.mm.ui.widget.MMWebView r0 = r6.f247423a
            if (r0 != 0) goto L14
            java.lang.String r3 = ""
            goto L18
        L14:
            java.lang.String r3 = r0.getUrl()
        L18:
            com.tencent.mm.sdk.platformtools.m6 r4 = com.tencent.mm.pluginsdk.ui.tools.z8.f181549a
            boolean r4 = com.tencent.mm.sdk.platformtools.x8.K0(r3)
            if (r4 == 0) goto L21
            goto L52
        L21:
            java.net.URL r4 = new java.net.URL     // Catch: java.lang.Exception -> L3a
            r4.<init>(r3)     // Catch: java.lang.Exception -> L3a
            java.lang.String r3 = r4.getHost()     // Catch: java.lang.Exception -> L3a
            r4 = 2131769704(0x7f103968, float:1.917069E38)
            java.lang.String r4 = com.tencent.mm.sdk.platformtools.w9.a(r4)     // Catch: java.lang.Exception -> L3a
            boolean r3 = r3.equals(r4)     // Catch: java.lang.Exception -> L3a
            if (r3 != 0) goto L38
            goto L52
        L38:
            r3 = 1
            goto L53
        L3a:
            r3 = move-exception
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "create url fail : "
            r4.<init>(r5)
            java.lang.String r3 = r3.getLocalizedMessage()
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            java.lang.String r4 = "MicroMsg.WebViewUtil"
            com.tencent.mm.sdk.platformtools.m2.e(r4, r3, r2)
        L52:
            r3 = 0
        L53:
            if (r3 != 0) goto L56
            return
        L56:
            java.lang.String r3 = "onMenuClick"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r3, r2)
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            java.lang.String r4 = "action"
            r1.put(r4, r7)
            boolean r7 = r6.f247439q
            java.lang.String r4 = r6.f247440r
            java.lang.String r7 = gj4.x2.c(r3, r1, r7, r4)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "javascript:WeixinJSBridge._handleMessageFromWeixin("
            r1.<init>(r3)
            r1.append(r7)
            java.lang.String r7 = ")"
            r1.append(r7)
            java.lang.String r7 = r1.toString()
            r0.evaluateJavascript(r7, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: gj4.m.S(java.lang.String):void");
    }

    public void T(String str, int i16) {
        if (!this.f247431i) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onMusicStatusChanged fail, not ready", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "onMusicStatusChanged success, ready snsid=%s, status=%d", str, Integer.valueOf(i16));
        HashMap map = new HashMap();
        map.put("snsid", str);
        map.put("status", Integer.valueOf(i16));
        x3.h(new w1(this, x2.c("onMusicStatusChanged", map, this.f247439q, this.f247440r)));
    }

    public void U() {
        if (!this.f247431i) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onNavigationBarRightButtonClick fail, not ready", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "onNavigationBarRightButtonClick success, ready", null);
        this.f247423a.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + x2.c("onNavigationBarRightButtonClick", new HashMap(), this.f247439q, this.f247440r) + ")", null);
    }

    public void V(String str) {
        if (!this.f247431i) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "not ready", null);
            return;
        }
        if (x8.K0(str)) {
            return;
        }
        HashMap map = new HashMap();
        map.put(DownloadInfo.NETTYPE, str);
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        if (!w4.s(context)) {
            map.put("networkType", LiteAppCenter.FRAMEWORK_TYPE_NONE);
        }
        if (w4.o(context)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "onNetWorkChange 2g", null);
            map.put("networkType", "2g");
        }
        if (w4.p(context)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "onNetWorkChange 3g", null);
            map.put("networkType", "3g");
        }
        if (w4.q(context)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "onNetWorkChange 4g", null);
            map.put("networkType", "4g");
        }
        if (w4.r(context)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "onNetWorkChange 5g", null);
            map.put("networkType", "5g");
        }
        int i16 = 1;
        if (w4.i(context) == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "onNetWorkChange wifi", null);
            map.put("networkType", "wifi");
        }
        com.tencent.mm.plugin.webview.stub.v0 v0Var = this.f247435m;
        if (v0Var != null) {
            try {
                int i17 = v0Var.f1(110, new Bundle()).getInt("sim_card_type", 0);
                if (i17 == 0) {
                    i16 = 0;
                } else if (i17 != 1) {
                    i16 = 2;
                }
                map.put("simType", Integer.valueOf(i16));
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "invokeAsResult ex %s", e16.getMessage());
            }
        }
        x3.h(new c2(this, x2.c("onNetWorkChange", map, this.f247439q, this.f247440r)));
    }

    public void W(int i16, int i17) {
        if (this.f247431i) {
            HashMap map = new HashMap();
            map.put("newOrientation", Integer.valueOf(i16));
            map.put("sysLock", Integer.valueOf(i17));
            this.f247423a.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + x2.c("onOrientationsChange", map, this.f247439q, this.f247440r) + ")", null);
        }
    }

    public void X(boolean z16) {
        v0(z16);
        if (!this.f247431i) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onPageStateChange fail, not ready", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "onPageStateChange success, ready, active = %b", Boolean.valueOf(z16));
        HashMap map = new HashMap();
        map.put("active", String.valueOf(z16));
        x3.h(new y1(this, s(x2.c("onPageStateChange", map, this.f247439q, this.f247440r))));
    }

    public void Y(String str, boolean z16, String str2) {
        if (!this.f247431i) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onSearchDataReady fail, not ready", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "onSearchDataReady success, ready", null);
        HashMap map = new HashMap();
        map.put("json", str);
        map.put("newQuery", Boolean.valueOf(z16));
        map.put("requestId", str2);
        x3.h(new y0(this, x2.c("onSearchDataReady", map, this.f247439q, this.f247440r)));
    }

    public void Z(int i16, String str) {
        if (!this.f247431i) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onSearchImageListReady fail, not ready", null);
            return;
        }
        HashMap map = new HashMap();
        map.put("ret", Integer.valueOf(i16));
        map.put("data", str);
        x3.h(new p1(this, x2.c("onSearchImageListReady", map, this.f247439q, this.f247440r)));
    }

    @Override // gj4.f
    @JavascriptInterface
    public void _getAllHosts(String str) {
        if (str == null) {
            return;
        }
        this.f247428f.post(new k2(this, str));
    }

    @JavascriptInterface
    public String _getDgtVerifyRandomStr() {
        return (!z8.n() || this.f247441s) ? this.f247440r : "";
    }

    @Override // gj4.f
    @JavascriptInterface
    public void _getHtmlContent(String str) {
        if (str == null) {
            return;
        }
        this.f247428f.post(new l2(this, str));
    }

    @JavascriptInterface
    public boolean _isDgtVerifyEnabled() {
        return this.f247439q;
    }

    @Override // gj4.f
    @JavascriptInterface
    public void _ready(boolean z16) {
        this.f247431i = z16;
    }

    @Override // gj4.f
    @JavascriptInterface
    public void _sendMessage(String str) {
        boolean z16;
        synchronized (this) {
            if (!A0() || x8.K0(str)) {
                z16 = false;
            } else {
                this.D.put(Integer.valueOf(str.hashCode()), str);
                z16 = true;
            }
        }
        if (z16) {
            return;
        }
        if (this.f247428f == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "msgQueueHandler err", null);
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = 1;
        messageObtain.obj = str;
        this.f247428f.sendMessage(messageObtain);
    }

    @Override // kj4.a
    public boolean a(String str) {
        if (x8.K0(str)) {
            return false;
        }
        m6 m6Var = z8.f181549a;
        return ue.a0.d(str, "weixin://dispatch_message/");
    }

    public void a0(String str, String str2, JSONArray jSONArray, int i16) {
        if (!this.f247431i) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onSearchInputChange fail, not ready", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "onSearchInputChange success, ready %s %s %s", str, str2, jSONArray.toString());
        HashMap map = new HashMap();
        map.put("query", str);
        map.put("custom", str2);
        map.put("tagList", jSONArray);
        map.put("isCancelButtonClick", Integer.valueOf(i16));
        x3.h(new l1(this, x2.c("onSearchInputChange", map, this.f247439q, this.f247440r)));
    }

    public void b0(String str, String str2, JSONArray jSONArray, int i16, Map map) throws JSONException {
        if (!this.f247431i) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onSearchInputConfirm fail, not ready", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "onSearchInputConfirm success, ready %s %s %s", str, str2, jSONArray.toString());
        JSONObject jSONObject = new JSONObject();
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                if (entry.getValue() != null) {
                    try {
                        jSONObject.put((String) entry.getKey(), new JSONObject(entry.getValue().toString()));
                    } catch (JSONException e16) {
                        try {
                            try {
                                jSONObject.put((String) entry.getKey(), new JSONArray(entry.getValue().toString()));
                            } catch (JSONException unused) {
                                jSONObject.put((String) entry.getKey(), entry.getValue());
                            }
                        } catch (JSONException unused2) {
                            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiHandler", e16, "", new Object[0]);
                        }
                    }
                }
            }
        }
        try {
            jSONObject.put("query", str);
            jSONObject.put("custom", str2);
            jSONObject.put("tagList", jSONArray);
            jSONObject.put("isBackButtonClick", i16);
            jSONObject.put("sugId", "");
            jSONObject.put("sugClickType", 0);
            if (x8.K0(str)) {
                jSONObject.put("fromRecommendSearchQuery", 1);
            }
        } catch (JSONException e17) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiHandler", e17, "", new Object[0]);
        }
        c0(jSONObject);
    }

    /* JADX WARN: Removed duplicated region for block: B:174:0x0130 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:180:0x00f7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:185:0x00a1 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:189:0x00a1 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    @Override // gj4.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(java.lang.String r11, java.lang.String r12, java.util.Map r13) {
        /*
            Method dump skipped, instructions count: 372
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: gj4.m.c(java.lang.String, java.lang.String, java.util.Map):void");
    }

    public void c0(JSONObject jSONObject) {
        x3.h(new n1(this, x2.d("onSearchInputConfirm", jSONObject, this.f247439q, this.f247440r)));
    }

    @Override // gj4.h
    public void d(y2 y2Var, e eVar) {
        l(y2Var, this.H, this.I, eVar);
    }

    public void d0(String str) {
        if (!this.f247431i) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onSearchSuggestionDataReady fail, not ready", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "onSearchSuggestionDataReady success, ready", null);
        HashMap map = new HashMap();
        map.put("json", str);
        x3.h(new o1(this, x2.c("onSearchSuggestionDataReady", map, this.f247439q, this.f247440r)));
    }

    @Override // kj4.a
    public boolean e(String str) {
        this.f247423a.evaluateJavascript("javascript:WeixinJSBridge._fetchQueue()", new i0(this, str));
        return true;
    }

    public void e0(String str, String str2) {
        if (!this.f247431i) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onSearchWAWidgetReloadDataFinish fail, not ready", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "onSearchWAWidgetReloadDataFinish success, ready", null);
        HashMap map = new HashMap();
        map.put("widgetId", str);
        map.put("data", str2);
        x3.h(new j1(this, x2.c("onSearchWAWidgetReloadDataFinish", map, this.f247439q, this.f247440r)));
    }

    @Override // gj4.g
    public i f() {
        return this.f247446x;
    }

    public void f0(Map map) {
        if (!this.f247431i) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onSelectContact fail, not ready", null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "onSelectContact success, ready", null);
            x3.h(new u0(this, x2.c("onSelectContact", map, this.f247439q, this.f247440r)));
        }
    }

    public final void g0(String str, Map map, JSONObject jSONObject) {
        if (!this.f247431i || str == null) {
            Object[] objArr = new Object[1];
            if (str == null) {
                str = "";
            }
            objArr[0] = str;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onSendEventToJSBridge fail, event=%s", objArr);
            return;
        }
        Object[] objArr2 = new Object[3];
        objArr2[0] = str;
        objArr2[1] = map == null ? "" : map.toString();
        objArr2[2] = jSONObject != null ? jSONObject.toString() : "";
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "onSendEventToJSBridge success, event=%s, params=%s, jsonParams=%s", objArr2);
        m1 m1Var = new m1(this, map != null ? x2.c(str, map, this.f247439q, this.f247440r) : x2.d(str, jSONObject, this.f247439q, this.f247440r), str);
        if (x3.e()) {
            m1Var.run();
        } else {
            x3.h(m1Var);
        }
    }

    @Override // gj4.g
    public int getBinderID() {
        return this.f247442t;
    }

    public void h0(HashMap map, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "onSendToFriend %b", Boolean.valueOf(this.f247431i));
        try {
            if (i16 == 2 || i16 == 4) {
                this.f247435m.G6(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "recentFriend", this.f247442t);
                this.f247435m.G6("sourUserName", (String) map.get("sourUserName"), this.f247442t);
            } else {
                this.f247435m.G6(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "friend", this.f247442t);
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiHandler", "jsapiBundlePutString, ex = " + e16.getMessage(), null);
        }
        if (!this.f247431i) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiHandler", "onSendToFriend not ready", null);
            u0(w(map), "sendAppMessage");
            return;
        }
        if (i16 == 3 || i16 == 4) {
            u0(w(map), "sendAppMessage");
            return;
        }
        Bundle bundleV = v(1);
        if (bundleV != null && bundleV.getBoolean("WebViewShare_reslut", false)) {
            u0(bundleV, "sendAppMessage");
            return;
        }
        HashMap map2 = new HashMap();
        map2.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "friend");
        map2.put("shareScene", Integer.valueOf(i16));
        this.f247423a.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + x2.c("menu:share:appmessage", map2, this.f247439q, this.f247440r) + ")", null);
    }

    public void i(String str, boolean z16) {
        try {
            this.f247435m.k8(str, z16, this.f247442t);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiHandler", "addInvokedJsApiFromMenu, ex = " + e16, null);
        }
    }

    public void i0() {
        if (!this.f247431i) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "not ready", null);
        } else {
            final String strC = x2.c("onShareButtonClick", new HashMap(), this.f247439q, this.f247440r);
            x3.h(new Runnable() { // from class: gj4.m$$d
                @Override // java.lang.Runnable
                public final void run() {
                    String str = strC;
                    m mVar = this.f247455d;
                    mVar.getClass();
                    try {
                        mVar.f247423a.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + str + ")", null);
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onFinderViewEvent fail, ex = %s", e16.getMessage());
                    }
                }
            });
        }
    }

    public void j() {
        if (this.f247431i) {
            com.tencent.mm.plugin.webview.webcompt.y1 y1Var = this.P;
            if (y1Var != null) {
                y1Var.a();
            }
            try {
                this.f247435m.Ra(this.f247442t);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "clearSession ex %s", e16.getMessage());
            }
        }
    }

    public void j0(int i16, HashMap map, int i17) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "onShareTimeline %b", Boolean.valueOf(this.f247431i));
        if (!this.f247431i) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiHandler", "onShareTimeline not ready", null);
            u0(w(map), com.tencent.mm.plugin.appbrand.jsapi.share.d1.NAME);
            return;
        }
        if (i17 == 2) {
            u0(w(map), com.tencent.mm.plugin.appbrand.jsapi.share.d1.NAME);
            return;
        }
        Bundle bundleV = v(2);
        if (bundleV != null && bundleV.getBoolean("WebViewShare_reslut", false)) {
            u0(bundleV, com.tencent.mm.plugin.appbrand.jsapi.share.d1.NAME);
            return;
        }
        try {
            this.f247435m.G6("urlAttribute", i16 + "", this.f247442t);
        } catch (RemoteException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiHandler", e16, "", new Object[0]);
        }
        HashMap map2 = new HashMap();
        map2.put("shareScene", Integer.valueOf(i17));
        this.f247423a.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + x2.c("menu:share:timeline", map2, this.f247439q, this.f247440r) + ")", null);
    }

    public final void k() {
        boolean z16;
        boolean zJ9;
        do {
            LinkedList linkedList = this.f247427e;
            z16 = false;
            if (x8.L0(linkedList)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "dealNextMsg stop, msgList is empty", null);
            } else {
                try {
                    zJ9 = this.f247435m.j9(this.f247442t);
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiHandler", "isBusy, ex = " + e16.getMessage(), null);
                    zJ9 = false;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "dealNextMsg isBusy = " + zJ9, null);
                if (zJ9) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiHandler", "dealNextMsg fail, msgHandler is busy now", null);
                } else if (linkedList.size() == 0) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiHandler", "msgList size is 0.", null);
                } else {
                    y2 y2Var = (y2) linkedList.remove(0);
                    z16 = true;
                    if (y2Var == null) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "dealNextMsg fail, msg is null", null);
                    } else {
                        String function = y2Var.f247564i;
                        String callbackId = y2Var.f247558c;
                        ArrayList arrayList = (ArrayList) this.f247447y;
                        if (!arrayList.isEmpty()) {
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                hj4.a aVar = (hj4.a) it.next();
                                if (aVar != null) {
                                    kotlin.jvm.internal.o.g(function, "function");
                                    kotlin.jvm.internal.o.g(callbackId, "callbackId");
                                    ((tm4.q) aVar).f365923c.put(callbackId, function);
                                }
                            }
                        }
                        boolean zL = l(y2Var, y2Var.f247561f, y2Var.f247560e, y2Var.f247562g);
                        String function2 = y2Var.f247564i;
                        String callbackId2 = y2Var.f247558c;
                        Map map = y2Var.f247563h;
                        if (!arrayList.isEmpty()) {
                            Iterator it5 = arrayList.iterator();
                            while (it5.hasNext()) {
                                hj4.a aVar2 = (hj4.a) it5.next();
                                if (aVar2 != null) {
                                    kotlin.jvm.internal.o.g(function2, "function");
                                    kotlin.jvm.internal.o.g(callbackId2, "callbackId");
                                    if (((tm4.q) aVar2).f365921a.contains(function2)) {
                                        Object obj = map != null ? ((HashMap) map).get("jsapiHandleResult") : null;
                                        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type kotlin.Int");
                                        int iIntValue = ((Integer) obj).intValue();
                                        if (iIntValue != 1) {
                                            tm4.i.f365905a.b("H5Jsapi-".concat(function2), "2", iIntValue != 2 ? iIntValue != 3 ? iIntValue != 4 ? iIntValue != 5 ? iIntValue != 6 ? "maybe not invoked" : "happen exception" : "limited jsapi" : "null pointer" : "is floating" : "check not available");
                                        }
                                    }
                                }
                            }
                        }
                        z16 = zL;
                    }
                }
            }
        } while (z16);
    }

    public void k0(String str, String str2, JSONArray jSONArray, Map map) {
        HashMap map2 = new HashMap();
        if (map != null) {
            map2.putAll(map);
        }
        map2.put("query", str);
        map2.put("custom", str2);
        map2.put("tagList", jSONArray);
        g0("onSearchInputChange", map2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:390:0x04d1  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x04de A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean l(gj4.y2 r28, com.tencent.mm.protocal.JsapiPermissionWrapper r29, android.os.Bundle r30, gj4.e r31) {
        /*
            Method dump skipped, instructions count: 1314
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: gj4.m.l(gj4.y2, com.tencent.mm.protocal.JsapiPermissionWrapper, android.os.Bundle, gj4.e):boolean");
    }

    public void l0(int i16, String str, int i17) {
        if (!this.f247431i) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onTeachSearchDataReady fail, not ready", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "onTeachSearchDataReady success, ready", null);
        HashMap map = new HashMap();
        map.put("requestType", Integer.valueOf(i16));
        map.put("json", str);
        map.put("isCacheData", Integer.valueOf(i17));
        x3.h(new r1(this, x2.c("onTeachSearchDataReady", map, this.f247439q, this.f247440r)));
    }

    public void m() {
        j();
        this.f247430h = true;
        this.f247431i = false;
        this.f247427e.clear();
        ((LinkedList) this.f247426d).clear();
        this.f247428f = null;
        gk4.b bVar = this.A;
        bVar.getClass();
        ((xb0.d4) ((k3) bv4.n0.c(k3.class))).getClass();
        hk4.a aVar = hk4.a.f262448a;
        gk4.a listener = bVar.f247933b;
        kotlin.jvm.internal.o.g(listener, "listener");
        ArrayList arrayList = hk4.a.f262449b;
        synchronized (arrayList) {
            arrayList.size();
            arrayList.remove(listener);
        }
    }

    public void m0(int i16, long j16, String str) {
        if (!this.f247431i) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onUxOplogDataReady fail, not ready", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "onUxOplogDataReady success, ready", null);
        HashMap map = new HashMap();
        map.put("ret", Integer.valueOf(i16));
        map.put("reqId", Long.valueOf(j16));
        map.put("json", str);
        x3.h(new t1(this, x2.c("onUxOplogDataReady", map, this.f247439q, this.f247440r)));
    }

    public void n(String str, Map map) {
        if (this.f247431i) {
            x3.h(new g2(this, x2.c(str, map, this.f247439q, this.f247440r)));
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "not ready, event=%s", str);
        }
    }

    public void n0(String str, int i16) {
        if (!this.f247431i) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onVideoUploadoadProgress fail, not ready", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "onVideoUploadoadProgress, local id : %s, percent : %d", str, Integer.valueOf(i16));
        HashMap map = new HashMap();
        map.put(d4.COL_LOCALID, str);
        map.put("percent", Integer.valueOf(i16));
        x3.h(new f0(this, x2.c("onVideoUploadProgress", map, this.f247439q, this.f247440r)));
    }

    public void o(String str, JSONObject jSONObject) {
        if (this.f247431i) {
            x3.h(new h2(this, x2.d(str, jSONObject, this.f247439q, this.f247440r)));
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "not ready", null);
        }
    }

    public void o0(String str, int i16) {
        if (!this.f247431i) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onVoiceDownloadProgress fail, not ready", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "onVoiceDownloadProgress, serverId id : %s, percent : %d", str, Integer.valueOf(i16));
        HashMap map = new HashMap();
        map.put("serverId", str);
        map.put("percent", Integer.valueOf(i16));
        x3.h(new e0(this, x2.c("onVoiceDownloadProgress", map, this.f247439q, this.f247440r)));
    }

    public void p() {
        MMWebView mMWebView = this.f247423a;
        if (mMWebView == null || !this.f247431i) {
            return;
        }
        StringBuilder sb6 = new StringBuilder("javascript:WeixinJSBridge._handleMessageFromWeixin(");
        HashMap map = new HashMap();
        JsapiPermissionWrapper jsapiPermissionWrapperC = this.f247438p.c();
        LinkedList linkedList = new LinkedList();
        if (jsapiPermissionWrapperC != null) {
            if (jsapiPermissionWrapperC.f(88)) {
                linkedList.add("menu:share:timeline");
            }
            if (jsapiPermissionWrapperC.f(89)) {
                linkedList.add("menu:share:appmessage");
            }
            if (jsapiPermissionWrapperC.f(94)) {
                linkedList.add("menu:share:qq");
            }
            if (jsapiPermissionWrapperC.f(109)) {
                linkedList.add("menu:share:weiboApp");
            }
            if (jsapiPermissionWrapperC.f(134)) {
                linkedList.add("menu:share:QZone");
            }
            if (jsapiPermissionWrapperC.f(219)) {
                linkedList.add("sys:record");
            }
            if (jsapiPermissionWrapperC.f(430)) {
                linkedList.add("onTingAudioStateChanged");
            }
            linkedList.add("onVisibleHeightChange");
            linkedList.add("onVoiceRecordEnd");
            linkedList.add("onVoicePlayBegin");
            linkedList.add("onVoicePlayEnd");
            linkedList.add("onLocalImageUploadProgress");
            linkedList.add("onImageDownloadProgress");
            linkedList.add("onVoiceUploadProgress");
            linkedList.add("onVoiceDownloadProgress");
            linkedList.add("onVideoUploadProgress");
            linkedList.add("onPlayerProcessStateChanged");
            linkedList.add("onMediaFileUploadProgress");
            linkedList.add("menu:setfont");
            linkedList.add("menu:haokan");
            linkedList.add("topbar:click");
            linkedList.add("reportOnLeaveForMP");
            linkedList.add("onMPPageAction");
            linkedList.add("onMPVideoStateChange");
            linkedList.add("onReceiveMPPageData");
            linkedList.add("onMPAdWebviewStateChange");
            linkedList.add("onScreenShot");
            linkedList.add("menu:share:email");
            linkedList.add("wxdownload:state_change");
            linkedList.add("wxdownload:progress_change");
            linkedList.add("hdOnDeviceStateChanged");
            linkedList.add("activity:state_change");
            linkedList.add("onWindowFocusChanged");
            linkedList.add("onVideoPlay");
            linkedList.add("onVideoPause");
            linkedList.add("onVideoEnded");
            linkedList.add("onVideoWaiting");
            linkedList.add("onVideoBufferUpdate");
            linkedList.add("onVideoTimeUpdate");
            linkedList.add("onVideoError");
            linkedList.add("onVideoLoadedMetaData");
            linkedList.add("onEnterFullscreen");
            linkedList.add("onExitFullscreen");
            linkedList.add("onOrientationsChange");
            linkedList.add("onWXDeviceBluetoothStateChange");
            linkedList.add("onWXDeviceLanStateChange");
            linkedList.add("onWXDeviceBindStateChange");
            linkedList.add("onReceiveDataFromWXDevice");
            linkedList.add("onScanWXDeviceResult");
            linkedList.add("onWXDeviceStateChange");
            linkedList.add("onNfcTouch");
            linkedList.add("menu:custom");
            linkedList.add("onMenuClick");
            linkedList.add("onNavShadowClick");
            linkedList.add("onSearchWAWidgetOpenApp");
            linkedList.add("onSearchDataReady");
            linkedList.add("onCurrentLocationReady");
            linkedList.add("onClientNavAction");
            linkedList.add("onNavBarShadowManuallyHidden");
            linkedList.add("onChatSearchDataReady");
            linkedList.add("onGetPoiInfoReturn");
            linkedList.add("onSearchHistoryReady");
            linkedList.add("onSearchWAWidgetOnTapCallback");
            linkedList.add("onSearchImageListReady");
            linkedList.add("onTeachSearchDataReady");
            linkedList.add("onSearchGuideDataReady");
            linkedList.add("onUxOplogDataReady");
            linkedList.add("onSearchInputChange");
            linkedList.add("onSearchInputConfirm");
            linkedList.add("onSearchSuggestionDataReady");
            linkedList.add("onMusicStatusChanged");
            linkedList.add("switchToTabSearch");
            linkedList.add("onVideoPlayerCallback");
            linkedList.add("onStreamVoiceInputStatus");
            linkedList.add("onSelectContact");
            linkedList.add("onSearchWAWidgetAttrChanged");
            linkedList.add("onSearchWAWidgetReloadData");
            linkedList.add("onSearchWAWidgetReloadDataFinish");
            linkedList.add("onSearchWAWidgetStateChange");
            linkedList.add("onSearchWAWidgetDataPush");
            linkedList.add("emoticonIsChosen");
            linkedList.add("onSimilarEmoticonReady");
            linkedList.add("onSearchWebQueryReady");
            linkedList.add("onDeviceMotionFired");
            linkedList.add("onGetVertSearchEntriesData");
            linkedList.add("onMPCustomMenuItemClick");
            linkedList.add(com.tencent.mm.plugin.appbrand.jsapi.pay.k0.NAME);
            linkedList.add("onPullDownRefresh");
            linkedList.add("onPageStateChange");
            linkedList.add("onGetKeyboardHeight");
            linkedList.add(d51.d.NAME);
            linkedList.add("onAddShortcutStatus");
            linkedList.add("onFocusSearchInput");
            linkedList.add("onGetA8KeyUrl");
            linkedList.add("deleteAccountSuccess");
            linkedList.add("onGetMsgProofItems");
            linkedList.add("WNJSHandlerInsert");
            linkedList.add("WNJSHandlerMultiInsert");
            linkedList.add("WNJSHandlerExportData");
            linkedList.add("WNJSHandlerHeaderAndFooterChange");
            linkedList.add("WNJSHandlerEditableChange");
            linkedList.add("WNJSHandlerEditingChange");
            linkedList.add("WNJSHandlerSaveSelectionRange");
            linkedList.add("WNJSHandlerLoadSelectionRange");
            linkedList.add("onCustomGameMenuClicked");
            linkedList.add("showLoading");
            linkedList.add("getSearchEmotionDataCallBack");
            linkedList.add("onNavigationBarRightButtonClick");
            linkedList.add("onSearchActionSheetClick");
            linkedList.add("onGetMatchContactList");
            linkedList.add("onUiInit");
            linkedList.add("onNetWorkChange");
            linkedList.add("onMiniProgramData");
            linkedList.add("fakeImmersiveUIStyleTopInsetChanged");
            linkedList.add("onActionBarClickEventInImmersiveMode");
            linkedList.add("onBackgroundAudioStateChange");
            linkedList.add("onArticleReadingBtnClicked");
            if (!x8.L0(null)) {
                linkedList.addAll(null);
            }
            linkedList.add("onReceivePageData");
            linkedList.add("onPageAuthOK");
            linkedList.add("onScrollViewDidScroll");
            linkedList.add("onPublishHaowanEnd");
            linkedList.add("onPublishHaowanProgress");
            linkedList.add("onAccessibilityStateChange");
            linkedList.add("onClickBottomToast");
            linkedList.add("onCallWebTranslateApi");
            linkedList.add("onUserGoBack");
            linkedList.add("onShareCustomMenuItemClick");
            linkedList.add("onMultiPickerViewChange");
            linkedList.add("onFinderViewEvent");
            linkedList.add("onShareResult");
            linkedList.add("onShareButtonClick");
            linkedList.add("onFinderFeedInfoUpdated");
            linkedList.add("onExitFinderFullscreen");
            linkedList.add("onEnterFinderFullscreen");
            linkedList.add("onUserToggleFullScreen");
            linkedList.add("onHalfScreenHeightWillChange");
            linkedList.add("onHalfScreenHeightIsChanging");
            linkedList.add("onHalfScreenHeightDidChange");
            linkedList.add("onCircleToSearchEvent");
            linkedList.add("startCapture");
            linkedList.add("endCapture");
            linkedList.add("endCaptureEdit");
            linkedList.add("onShareEmbedExcerptEvent");
            linkedList.add("onImagePreviewChanged");
            linkedList.add("onPageStarStateChanged");
            linkedList.add("menu:publish");
            linkedList.add("onBizCustomSharePanelEvent");
            linkedList.add("wxpay:keyboard_event");
            linkedList.add("onTingEntryClick");
            linkedList.add("onPublishImageEntryClick");
            linkedList.add("onLiteAppMessage");
        }
        map.put("__runOn3rd_apis", new JSONArray((Collection) linkedList));
        sb6.append(x2.c("sys:attach_runOn3rd_apis", map, this.f247439q, this.f247440r));
        sb6.append(")");
        mMWebView.evaluateJavascript(sb6.toString(), new u1(this));
    }

    public void p0(Map map) {
        if (!this.f247431i) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onVoicePlayEnd fail, not ready", null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "onVoicePlayEnd", null);
            x3.h(new y(this, x2.c("onVoicePlayEnd", map, this.f247439q, this.f247440r)));
        }
    }

    public String q(String str) {
        Object objR = r();
        return objR instanceof com.tencent.mm.plugin.webview.core.v0 ? ((WebViewUI) ((com.tencent.mm.plugin.webview.core.v0) objR)).i7(str) : "";
    }

    public void q0(Map map) {
        if (!this.f247431i) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onVoiceRecordEnd fail, not ready", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "onVoiceRecordEnd", null);
        String strC = x2.c("onVoiceRecordEnd", map, this.f247439q, this.f247440r);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "onVoiceRecordEnd event : %s", strC);
        x3.h(new z(this, strC));
    }

    public Context r() {
        if (this.f247422J) {
            Context context = this.f247425c;
            return context != null ? context : com.tencent.mm.sdk.platformtools.a3.f181960a;
        }
        MMWebView mMWebView = this.f247423a;
        if (mMWebView == null) {
            return null;
        }
        return mMWebView.getActivityContextIfHas();
    }

    public void r0(String str, int i16) {
        if (!this.f247431i) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onVoiceUploadProgress fail, not ready", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "onVoiceUploadProgress, local id : %s, percent : %d", str, Integer.valueOf(i16));
        HashMap map = new HashMap();
        map.put(d4.COL_LOCALID, str);
        map.put("percent", Integer.valueOf(i16));
        x3.h(new d0(this, x2.c("onVoiceUploadProgress", map, this.f247439q, this.f247440r)));
    }

    public void s0(String str, int i16) {
        if (!this.f247431i) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onExdeviceStateChange fail, not ready", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "onExdeviceStateChange: device id = %s, state = %s", str, Integer.valueOf(i16));
        if (x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "parameter error!!!", null);
            return;
        }
        HashMap map = new HashMap();
        map.put("deviceId", str);
        if (i16 == 2) {
            map.put("state", "connected");
        } else if (i16 == 1) {
            map.put("state", "connecting");
        } else {
            map.put("state", "disconnected");
        }
        x3.h(new q(this, x2.c("onWXDeviceStateChange", map, this.f247439q, this.f247440r)));
    }

    public void t(boolean z16) {
        com.tencent.mm.plugin.webview.stub.v0 v0Var;
        List listPa;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "getHtmlContent, ready(%s).", Boolean.valueOf(this.f247431i));
        MMWebView mMWebView = this.f247423a;
        if (mMWebView == null || (v0Var = this.f247435m) == null || !this.f247431i) {
            return;
        }
        if (z16) {
            mMWebView.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + x2.c("sys:get_html_content", new HashMap(), this.f247439q, this.f247440r) + ")", null);
            return;
        }
        try {
            listPa = v0Var.Pa();
        } catch (RemoteException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiHandler", e16, "", new Object[0]);
            listPa = null;
        }
        Uri uri = Uri.parse(mMWebView.getUrl());
        if (uri != null) {
            uri.getHost();
        }
        if (listPa == null || uri == null || !listPa.contains(uri.getHost())) {
            return;
        }
        mMWebView.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + x2.c("sys:get_html_content", new HashMap(), this.f247439q, this.f247440r) + ")", null);
    }

    public void t0(boolean z16, boolean z17) {
        if (!this.f247431i) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onWindowFocusChanged fail, not ready %b", Boolean.valueOf(z16));
            return;
        }
        if (this.f247423a == null) {
            return;
        }
        sj1.u uVar = (sj1.u) rg0.j1.s(sj1.u.class);
        if (!z17 && uVar != null) {
            if (!((rj1.f0) uVar).o(this.f247423a.getUrl())) {
                return;
            }
        }
        HashMap map = new HashMap();
        map.put("hasFocus", Integer.valueOf(z16 ? 1 : 0));
        String strC = x2.c("onWindowFocusChanged", map, this.f247439q, this.f247440r);
        ((rd5.t0) rd5.t0.f344539d).B(new w(this, strC));
    }

    public final String u(String str, int i16) {
        HashMap map = new HashMap(2);
        map.put("url", str);
        map.put("set_cookie", Integer.valueOf(i16));
        return s(x2.c("onGetA8KeyUrl", map, this.f247439q, this.f247440r));
    }

    public final void u0(Bundle bundle, String str) {
        if (bundle == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiHandler", "sendDataWithSetData data is null", null);
            return;
        }
        q3 q3Var = this.f247428f;
        if (q3Var != null) {
            q3Var.post(new n(this, bundle, str));
        }
    }

    public Bundle v(int i16) {
        MMWebView mMWebView = this.f247423a;
        if (mMWebView == null) {
            return null;
        }
        try {
            Bundle bundle = new Bundle();
            bundle.putInt("WebViewShare_type", i16);
            bundle.putInt("WebViewShare_BinderID", this.f247442t);
            bundle.putString("WebViewShare_wv_url", mMWebView.getUrl());
            com.tencent.mm.plugin.webview.core.q0 q0Var = this.f247437o;
            if (q0Var != null) {
                bundle.putString("WebViewShare_commit_url", q0Var.E);
            }
            Bundle bundleF1 = this.f247435m.f1(105, bundle);
            bundleF1.putBoolean("use_update_jsapi_data", true);
            return bundleF1;
        } catch (RemoteException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "getShareData err %s", e16.getMessage());
            return null;
        }
    }

    public void v0(boolean z16) {
        this.f247432j = z16;
        if (!z16) {
            this.f247433k = System.currentTimeMillis();
            return;
        }
        synchronized (this) {
            if (this.D.size() > 0) {
                Iterator it = this.D.p().iterator();
                while (!A0() && it.hasNext()) {
                    String str = (String) ((Map.Entry) it.next()).getValue();
                    if (!x8.K0(str)) {
                        _sendMessage(str);
                    }
                }
                this.D.clear();
            }
        }
    }

    public final Bundle w(Map map) {
        String title;
        Bundle bundle = new Bundle();
        MMWebView mMWebView = this.f247423a;
        String url = mMWebView.getUrl();
        if (map != null) {
            String str = (String) map.get("share_report_pre_msg_url");
            if (x8.K0(str)) {
                str = url;
            }
            title = (String) map.get("share_report_pre_msg_title");
            if (x8.K0(title)) {
                title = mMWebView.getTitle();
            }
            String str2 = (String) map.get("share_report_pre_msg_desc");
            if (x8.K0(str2)) {
                str2 = url;
            }
            bundle.putString("link", str);
            bundle.putString("desc", str2);
            String str3 = (String) map.get("share_report_pre_msg_icon_url");
            if (str3 == null) {
                str3 = "";
            }
            bundle.putString("img_url", str3);
            String str4 = (String) map.get("share_report_pre_msg_appid");
            bundle.putString("appid", str4 != null ? str4 : "");
        } else {
            title = mMWebView.getTitle();
            bundle.putString("link", url);
            bundle.putString("desc", url);
            bundle.putString("img_url", "");
        }
        if (x8.K0(title)) {
            if (x8.K0(url)) {
                title = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.l6g);
            } else {
                Uri uri = Uri.parse(url);
                if (uri.getHost() != null) {
                    url = uri.getHost();
                }
                title = url;
            }
        }
        bundle.putString(FFmpegMetadataRetriever.METADATA_KEY_TITLE, title);
        bundle.putBoolean("use_update_jsapi_data", false);
        return bundle;
    }

    public void w0(boolean z16) {
        if (this.f247439q != z16) {
            this.f247439q = z16;
            MMWebView mMWebView = this.f247423a;
            String strX = si.f.f(mMWebView.getRandomStr()) ? x8.X(16) : mMWebView.getRandomStr();
            this.f247440r = strX;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "js digest verification randomStr = %s, hashCode: %d", strX, Integer.valueOf(hashCode()));
        }
    }

    public com.tencent.mm.plugin.webview.webcompt.y1 x() {
        ((kz.a) ((lz.h) bv4.n0.c(lz.h.class))).da("appbrand");
        if (this.P == null) {
            this.P = new com.tencent.mm.plugin.webview.webcompt.y1(this);
        }
        return this.P;
    }

    public void x0(int i16, String str, int i17) {
        if (this.f247431i) {
            HashMap map = new HashMap();
            map.put("recommend", Integer.valueOf(i16));
            map.put(FFmpegMetadataRetriever.METADATA_KEY_COMMENT, str);
            map.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, Integer.valueOf(i17));
            this.f247423a.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + x2.c("menu:haokan", map, this.f247439q, this.f247440r) + ")", null);
        }
    }

    public void y(String str, String str2) {
        if (!this.f247431i) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onActivityStateChanged fail, not ready %s", str);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "onActivityStateChanged, state %s, extData %s", str, str2);
        HashMap map = new HashMap();
        map.put("state", str);
        map.put("extData", str2);
        String strC = x2.c("activity:state_change", map, this.f247439q, this.f247440r);
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
            x3.h(new v(this, strC));
            return;
        }
        try {
            this.f247423a.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + strC + ")", null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiHandler", "onActivityStateChanged, ex = %s", e16.getMessage());
        }
    }

    public void y0(boolean z16) {
        this.f247434l = z16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "setIsFloating %b", Boolean.valueOf(z16));
    }

    public void z(boolean z16) {
        if (!this.f247431i) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "not ready", null);
            return;
        }
        HashMap map = new HashMap();
        map.put(oa.b.SUCCESS, Boolean.valueOf(z16));
        x3.h(new p0(this, x2.c("onAddShortcutStatus", map, this.f247439q, this.f247440r)));
    }

    public void z0(boolean z16) {
        this.f247431i = z16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "js ready %b", Boolean.valueOf(z16));
    }

    public m(MMWebView mMWebView, com.tencent.mm.plugin.webview.permission.v vVar, int i16) {
        this();
        this.f247423a = mMWebView;
        this.f247438p = vVar;
        this.f247442t = i16;
        this.f247428f = new x(this, Looper.getMainLooper());
        Object[] objArr = new Object[2];
        objArr[0] = Integer.valueOf(mMWebView == null ? 0 : mMWebView.hashCode());
        objArr[1] = Integer.valueOf(hashCode());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "Abe-Debug JsApiHandler<init>, webview: %d, this: %d", objArr);
    }

    public m(MMWebView mMWebView, com.tencent.mm.plugin.webview.permission.v vVar, int i16, i iVar) {
        this();
        this.f247423a = mMWebView;
        this.f247438p = vVar;
        this.f247442t = i16;
        this.f247446x = iVar;
        this.f247428f = new x(this, Looper.getMainLooper());
        Object[] objArr = new Object[3];
        objArr[0] = Integer.valueOf(mMWebView == null ? 0 : mMWebView.hashCode());
        objArr[1] = Integer.valueOf(hashCode());
        objArr[2] = iVar;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "Abe-Debug JsApiHandler<init>, webview: %d, this: %d, jsApiPool: %s", objArr);
    }

    public m(MMWebView mMWebView, com.tencent.mm.plugin.webview.permission.v vVar, int i16, Set set) {
        this();
        this.f247423a = mMWebView;
        this.f247438p = vVar;
        this.f247442t = i16;
        this.f247444v = set == null ? new HashSet() : set;
        this.f247445w = true;
        this.f247428f = new x(this, Looper.getMainLooper());
        Object[] objArr = new Object[2];
        objArr[0] = Integer.valueOf(mMWebView == null ? 0 : mMWebView.hashCode());
        objArr[1] = Integer.valueOf(hashCode());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "Abe-Debug JsApiHandler<init>, webview: %d, this: %d, limitedJsApiListModeEnable = true", objArr);
    }
}
