package com.tencent.mm.plugin.webview.core;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.SparseBooleanArray;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.R;
import com.tencent.mm.modelsns.SnsAdClick;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.webview.model.m5;
import com.tencent.mm.plugin.webview.model.o4;
import com.tencent.mm.plugin.webview.model.q5;
import com.tencent.mm.plugin.webview.model.r5;
import com.tencent.mm.plugin.webview.model.t5;
import com.tencent.mm.plugin.webview.model.u5;
import com.tencent.mm.plugin.webview.model.w5;
import com.tencent.mm.plugin.webview.model.x4;
import com.tencent.mm.plugin.webview.model.z4;
import com.tencent.mm.plugin.webview.ui.tools.MMWebViewUI;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;
import com.tencent.mm.plugin.webview.ui.tools.a6;
import com.tencent.mm.plugin.webview.ui.tools.ed;
import com.tencent.mm.plugin.webview.ui.tools.fts.SosWebViewUI;
import com.tencent.mm.plugin.webview.ui.tools.jd;
import com.tencent.mm.plugin.webview.ui.tools.ld;
import com.tencent.mm.plugin.webview.ui.tools.m7;
import com.tencent.mm.plugin.webview.ui.tools.s4;
import com.tencent.mm.plugin.webview.ui.tools.w3;
import com.tencent.mm.plugin.webview.ui.tools.y9;
import com.tencent.mm.protocal.GeneralControlWrapper;
import com.tencent.mm.protocal.JsapiPermissionWrapper;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.MMWebView;
import com.tencent.mm.vfs.w6;
import com.tencent.rtmp.TXLiveConstants;
import com.tencent.tav.coremedia.TimeUtil;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import com.tencent.xweb.WebView;
import com.tencent.xwebsdk.BuildConfig;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;
import org.xwalk.core.XWalkEnvironment;
import wq4.sz2;
import wq4.z70;

/* loaded from: classes6.dex */
public class c3 extends q0 {
    public final i2 A1;
    public final a2 B1;
    public final h2 C1;
    public final y1 D1;
    public final u1 E1;
    public final e2 F1;
    public final v1 G1;
    public long H1;
    public final x1 I1;
    public final z1 J1;
    public final w5 P0;
    public final oh5.g Q0;
    public final oh5.g R0;
    public a6 S0;
    public ed T0;
    public tk4.f U0;
    public final com.tencent.mm.plugin.webview.ui.tools.floatball.x V0;
    public final s4 W0;
    public vi4.e0 X0;
    public xj4.a Y0;
    public final oh5.g Z0;

    /* renamed from: a1 */
    public final oh5.g f171752a1;

    /* renamed from: b1 */
    public final oh5.g f171753b1;

    /* renamed from: c1 */
    public final oh5.g f171754c1;

    /* renamed from: d1 */
    public final o4 f171755d1;

    /* renamed from: e1 */
    public final oh5.g f171756e1;

    /* renamed from: f1 */
    public boolean f171757f1;

    /* renamed from: g1 */
    public final oh5.g f171758g1;

    /* renamed from: h1 */
    public String f171759h1;

    /* renamed from: i1 */
    public final oh5.g f171760i1;

    /* renamed from: j1 */
    public boolean f171761j1;

    /* renamed from: k1 */
    public boolean f171762k1;

    /* renamed from: l1 */
    public final String f171763l1;

    /* renamed from: m1 */
    public final Set f171764m1;

    /* renamed from: n1 */
    public final oh5.g f171765n1;

    /* renamed from: o1 */
    public final com.tencent.mm.plugin.webview.model.h2 f171766o1;

    /* renamed from: p1 */
    public final m2 f171767p1;

    /* renamed from: q1 */
    public long f171768q1;

    /* renamed from: r1 */
    public final List f171769r1;

    /* renamed from: s1 */
    public final s2 f171770s1;

    /* renamed from: t1 */
    public final b2 f171771t1;

    /* renamed from: u1 */
    public final w1 f171772u1;

    /* renamed from: v1 */
    public final c2 f171773v1;

    /* renamed from: w1 */
    public final d2 f171774w1;

    /* renamed from: x1 */
    public final t1 f171775x1;

    /* renamed from: y1 */
    public String f171776y1;

    /* renamed from: z1 */
    public final boolean f171777z1;

    public /* synthetic */ c3(MMWebView mMWebView, w5 w5Var, yb0.g2 g2Var, Set set, gj4.i iVar, int i16, kotlin.jvm.internal.i iVar2) {
        this(mMWebView, (i16 & 2) != 0 ? new w5() : w5Var, (i16 & 4) != 0 ? new yb0.g2(null, false, false, false, false, 0, false, 127, null) : g2Var, (i16 & 8) != 0 ? null : set, (i16 & 16) == 0 ? iVar : null);
    }

    public static final void d1(c3 c3Var, int i16) {
        c3Var.getClass();
        Bundle bundle = new Bundle();
        bundle.putInt("update_type_key", i16);
        try {
            c3Var.e0().Qe(1, bundle, c3Var.V());
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e(c3Var.o1(), "doUpdate fail, ex = " + e16.getMessage(), null);
        }
    }

    public static final void e1(c3 c3Var, int i16) {
        c3Var.getClass();
        try {
            Bundle bundle = new Bundle();
            bundle.putInt("scene_end_type", i16);
            bundle.putInt("scene_end_listener_hash_code", c3Var.j1().e());
            c3Var.e0().Qe(6, bundle, c3Var.j1().e());
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e(c3Var.o1(), "removeSceneEnd, ex = " + e16.getMessage(), null);
        }
    }

    @Override // com.tencent.mm.plugin.webview.core.q0
    public boolean A0() {
        Iterator it = this.W.iterator();
        while (it.hasNext()) {
            if (!((g3) it.next()).k(i())) {
                return false;
            }
        }
        String stringExtra = d0().getStringExtra("data");
        return (stringExtra == null || wk5.n0.K(stringExtra)) && !this.f171882b.f433524e;
    }

    public final void A1(int i16) {
        ((rd5.t0) rd5.t0.f344539d).B(new v2(this, i16, (i16 < 1 || i16 > 8) ? 2 : i16));
    }

    /* JADX WARN: Removed duplicated region for block: B:266:0x063f  */
    @Override // com.tencent.mm.plugin.webview.core.q0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void C0() {
        /*
            Method dump skipped, instructions count: 1688
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.core.c3.C0():void");
    }

    @Override // com.tencent.mm.plugin.webview.core.q0
    public void D0() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        if (p0(this.f171893g0)) {
            ((k2) ((oh5.n) this.f171754c1).getValue()).a("", x8.i1(), 0);
        }
        com.tencent.mm.plugin.webview.ui.tools.t tVar = (com.tencent.mm.plugin.webview.ui.tools.t) ((oh5.n) this.f171758g1).getValue();
        tVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebView.MMSslErrorHandler", "detach", null);
        tVar.f176706a = null;
        tVar.f176707b = null;
        ((HashMap) tVar.f176708c).clear();
        ((HashMap) tVar.f176709d).clear();
        if (t1()) {
            try {
                Bundle bundle = new Bundle();
                bundle.putString("srcUsername", d0().getStringExtra("srcUsername"));
                e0().Qe(30, bundle, V());
            } catch (Exception unused) {
            }
        }
        try {
            e0().Q4(j1().e());
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.j(o1(), "onDestroy remove callbacker ex " + e16.getMessage(), null);
        }
        com.tencent.mm.plugin.webview.model.b3 b3Var = ((n2) this.f171766o1).f171866c;
        if (b3Var != null) {
            b3Var.c();
        }
        this.f171879J = true;
        if (!this.K) {
            O0(false);
        }
        w0 w0Var = this.E0;
        if (w0Var != null) {
            try {
                com.tencent.mm.sdk.platformtools.m2.j(U(), "unbindService", null);
                ai5.b.a(w0Var, null);
            } catch (Throwable th6) {
                try {
                    throw th6;
                } catch (Throwable th7) {
                    ai5.b.a(w0Var, th6);
                    throw th7;
                }
            }
        }
        c0().removeCallbacksAndMessages((Runnable) ((oh5.n) this.S).getValue());
        g0().m();
        gj4.v2 v2VarF0 = f0();
        v2VarF0.f247535a = null;
        v2VarF0.f247536b = null;
        v2VarF0.f247537c = null;
        dead();
        com.tencent.mm.plugin.webview.permission.d dVarP = P();
        dVarP.f173342p = true;
        dVarP.f173328b.clear();
        int i16 = P().E.f412980i;
        if (i16 <= 0) {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        }
        if (i16 > 0) {
            h0().getClass();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:125:0x0047, code lost:
    
        r1 = 2;
     */
    @Override // com.tencent.mm.plugin.webview.core.q0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void F0() {
        /*
            Method dump skipped, instructions count: 345
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.core.c3.F0():void");
    }

    @Override // com.tencent.mm.plugin.webview.core.q0
    public boolean I(String str) {
        return false;
    }

    @Override // com.tencent.mm.plugin.webview.core.q0
    public void I0() {
        ConcurrentLinkedDeque concurrentLinkedDeque = this.W;
        Iterator it = concurrentLinkedDeque.iterator();
        while (it.hasNext()) {
            if (((g3) it.next()).p(i(), d0())) {
                return;
            }
        }
        z1(Z(), i(), this.S0, iw1.d0.clicfg_android_webview_menu_search_ai_h5);
        if (p1(i())) {
            return;
        }
        boolean zA0 = A0();
        sj4.d dVar = this.f171892g;
        if (zA0) {
            com.tencent.mm.sdk.platformtools.m2.j(o1(), "needSyncGetA8Key", null);
            sj4.b bVar = sj4.b.f356812f;
            dVar.getClass();
            dVar.f356831n = bVar;
            sj4.n.f356857a.b(sj4.a.f356804f, dVar);
            q0.W0(this, i(), false, 0, 6, null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j(o1(), "terry onStartLoad:" + i(), null);
        String strG1 = (String) ((oh5.n) this.f171887d0).getValue();
        boolean z16 = strG1 == null || wk5.n0.K(strG1);
        ConcurrentLinkedDeque concurrentLinkedDeque2 = this.Y;
        MMWebView mMWebView = this.f171880a;
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.j(o1(), strG1, null);
            if (d0().getBooleanExtra("QRDataFlag", true)) {
                try {
                    strG1 = e0().G1(strG1);
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.s(o1(), "postBinded, formatQRString, ex = " + e16.getMessage(), null);
                }
            }
            mMWebView.getSettings().P(false);
            mMWebView.getSettings().G(false);
            mMWebView.getSettings().E(false);
            Iterator it5 = concurrentLinkedDeque2.iterator();
            while (it5.hasNext()) {
                ((d3) it5.next()).p(true);
            }
            this.f171880a.loadDataWithBaseURL(null, strG1, "text/html", ProtocolPackage.ServerEncoding, null);
            com.tencent.mm.sdk.platformtools.m2.j(o1(), "loadDataWithBaseUrl, data = " + strG1, null);
            return;
        }
        if (O(i())) {
            com.tencent.mm.sdk.platformtools.m2.f(o1(), "postBinded 2, canLoadUrl fail, url = " + i(), null);
            return;
        }
        if (this.f171882b.f433524e) {
            this.Q.g(i(), null, null);
        }
        Iterator it6 = concurrentLinkedDeque.iterator();
        while (it6.hasNext()) {
            if (((g3) it6.next()).o(i())) {
                return;
            }
        }
        if (mMWebView.f197975t) {
            return;
        }
        sj4.b bVar2 = sj4.b.f356812f;
        dVar.getClass();
        dVar.f356831n = bVar2;
        sj4.n.f356857a.b(sj4.a.f356804f, dVar);
        Iterator it7 = concurrentLinkedDeque2.iterator();
        while (it7.hasNext()) {
            ((d3) it7.next()).p(false);
        }
        yb0.m2.k(this, i(), null, false, 6, null);
    }

    @Override // com.tencent.mm.plugin.webview.core.q0
    public boolean J0(WebView webView, String url) {
        f3 f3Var;
        kotlin.jvm.internal.o.g(webView, "webView");
        kotlin.jvm.internal.o.g(url, "url");
        com.tencent.mm.sdk.platformtools.m2.j(o1(), "WebView-Trace shouldOverride url = ".concat(url), null);
        if (!this.f171770s1.c(url) && this.f171882b.f433526g) {
            if (com.tencent.mm.plugin.webview.modeltools.c0.f173192a == null) {
                com.tencent.mm.plugin.webview.modeltools.c0.f173192a = new ArrayList();
            }
            if (!com.tencent.mm.plugin.webview.modeltools.c0.f173192a.contains(url)) {
                com.tencent.mm.plugin.webview.modeltools.c0.f173192a.add(url);
            }
        }
        Iterator it = this.W.iterator();
        while (true) {
            if (!it.hasNext()) {
                f3Var = new f3(false, false);
                break;
            }
            f3Var = ((g3) it.next()).r(webView, url);
            if (f3Var.f171803a) {
                break;
            }
        }
        if (f3Var.f171803a) {
            return f3Var.f171804b;
        }
        if (O(url)) {
            com.tencent.mm.sdk.platformtools.m2.f(o1(), "shouldOverrideUrlLoading, canLoadUrl fail, url = ".concat(url), null);
            return true;
        }
        if (ue.e.c(url, "about:blank", true)) {
            com.tencent.mm.sdk.platformtools.m2.e(o1(), "shouldOverride, url is about:blank", null);
            return true;
        }
        hx.g1 g1Var = (hx.g1) bv4.n0.c(hx.g1.class);
        String strI1 = i1();
        ((gx.c) g1Var).getClass();
        if (com.tencent.mm.plugin.downloader.model.o.a(url, strI1, webView)) {
            com.tencent.mm.sdk.platformtools.m2.j(o1(), "use the downloader to download", null);
            return true;
        }
        if (ue.e.c(url, "weixinping://iframe", true) || ue.e.c(url, "weixinpreinject://iframe", true)) {
            return true;
        }
        if (h1(url)) {
            com.tencent.mm.sdk.platformtools.m2.j(o1(), "weixin scheme url deal success, url = ".concat(url), null);
            return true;
        }
        if (g1(url)) {
            com.tencent.mm.sdk.platformtools.m2.j(o1(), "custom scheme url deal success, url = ".concat(url), null);
            return true;
        }
        com.tencent.mm.plugin.webview.model.k.c(webView instanceof MMWebView ? (MMWebView) webView : null, url, u1());
        return false;
    }

    @Override // com.tencent.mm.plugin.webview.core.q0
    public int R() {
        return k0(d0().getStringExtra("geta8key_username"));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.plugin.webview.core.q0
    public void T0(boolean z16, Context context) {
        ij4.b bVar = this.f171902l;
        bVar.f270533a = z16 ? 1 : 0;
        MMWebView mMWebView = this.f171880a;
        if (context == null) {
            context = mMWebView.getActivityContextIfHas();
        }
        if (!(context instanceof Activity)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewController", "[setupWebViewEnv] context is not Activity, skip setupWebViewEnv", null);
            return;
        }
        nk.h(context);
        float mMDensity = mMWebView.getMMDensity();
        float fA = ((mMDensity > 0.0f ? 1 : (mMDensity == 0.0f ? 0 : -1)) == 0) != false ? 0.0f : nk.a(context) / mMDensity;
        float fP = mMDensity == 0.0f ? 0.0f : oj.p(mMWebView.getActivityContextIfHas()) / mMDensity;
        bVar.f270535c = fA + fP;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewController", "[setupWebViewEnv] setNormalTopInset: actionBarLogicHeight=%f  statusBarLogicHeight=%f", Float.valueOf(fA), Float.valueOf(fP));
    }

    @Override // com.tencent.mm.plugin.webview.core.q0
    public String W(String str) {
        String str2 = "";
        if (!TextUtils.isEmpty(str)) {
            Bundle bundle = new Bundle();
            bundle.putInt("webview_binder_id", V());
            bundle.putString("rawUrl", str);
            try {
                String string = e0().f1(76, bundle).getString("appId");
                boolean z16 = x8.f182599a;
                if (string != null) {
                    str2 = string;
                }
                com.tencent.mm.sdk.platformtools.m2.j(o1(), "stev cachedAppId %s", str2);
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.s(o1(), "get cachedAppId error %s", th6.getMessage());
            }
        }
        return str2;
    }

    public final void f1(int i16) {
        try {
            Bundle bundle = new Bundle();
            bundle.putInt("scene_end_type", i16);
            bundle.putInt("scene_end_listener_hash_code", j1().e());
            e0().Qe(5, bundle, j1().e());
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e(o1(), "addSceneEnd, ex = " + e16.getMessage(), null);
        }
    }

    @Override // com.tencent.mm.plugin.webview.permission.a
    public boolean g(int i16, String reqUrl, Object obj) throws UnsupportedEncodingException {
        boolean z16;
        sz2 response = (sz2) obj;
        kotlin.jvm.internal.o.g(reqUrl, "reqUrl");
        kotlin.jvm.internal.o.g(response, "response");
        z70 z70Var = response.f410312u;
        this.H1 = z70Var != null ? z70Var.f415777d : -1L;
        String FullURL = response.f410298d;
        kotlin.jvm.internal.o.f(FullURL, "FullURL");
        boolean zW = wk5.i0.w(FullURL, "https://", false);
        w5 w5Var = this.P0;
        w5Var.getClass();
        w5.f173104p = 0;
        if (zW) {
            w5.f173105q = 1;
        } else {
            w5.f173105q = 0;
        }
        if (w5Var.f173107b == null) {
            w5Var.f173107b = new t5(w5Var);
        }
        w5Var.f173107b.a(reqUrl, true);
        q5 q5VarD = w5Var.d();
        int i17 = kk4.s0.f291101c;
        String strI1 = i1();
        q5VarD.f173006e = i17;
        q5VarD.f173007f = strI1;
        String str = response.f410298d;
        if (x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebviewReporter", "WebViewRenderReporter.onPageStart failed, url is null", null);
        } else {
            q5VarD.f173004c = str;
            q5VarD.f173005d = true;
            ConcurrentHashMap concurrentHashMap = q5VarD.f173002a;
            if (!concurrentHashMap.containsKey(str)) {
                concurrentHashMap.put(str, Long.valueOf(System.currentTimeMillis()));
            }
            ConcurrentHashMap concurrentHashMap2 = q5VarD.f173003b;
            if (!concurrentHashMap2.containsKey(str)) {
                concurrentHashMap2.put(str, Long.valueOf(System.currentTimeMillis()));
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j(U(), "onProcessResult, req reason = " + i16, null);
        ConcurrentHashMap concurrentHashMap3 = (ConcurrentHashMap) this.R;
        concurrentHashMap3.clear();
        LinkedList HttpHeader = response.f410315x;
        kotlin.jvm.internal.o.f(HttpHeader, "HttpHeader");
        if (!HttpHeader.isEmpty()) {
            concurrentHashMap3.putAll(com.tencent.mm.plugin.webview.permission.d.g(HttpHeader));
        } else if (d0().getBooleanExtra("k_has_http_header", false)) {
            com.tencent.mm.sdk.platformtools.m2.j(U(), "use intent httpheader info", null);
            String[] stringArrayExtra = d0().getStringArrayExtra("geta8key_result_http_header_key_list");
            String[] stringArrayExtra2 = d0().getStringArrayExtra("geta8key_result_http_header_value_list");
            d0().putExtra("k_has_http_header", false);
            d0().putStringArrayListExtra("geta8key_result_http_header_key_list", null);
            d0().putStringArrayListExtra("geta8key_result_http_header_value_list", null);
            if (stringArrayExtra != null && stringArrayExtra2 != null) {
                if (!(stringArrayExtra.length == 0)) {
                    if ((!(stringArrayExtra2.length == 0)) && stringArrayExtra.length == stringArrayExtra2.length) {
                        int length = stringArrayExtra.length;
                        for (int i18 = 0; i18 < length; i18++) {
                            String str2 = stringArrayExtra[i18];
                            kotlin.jvm.internal.o.f(str2, "get(...)");
                            String str3 = stringArrayExtra2[i18];
                            kotlin.jvm.internal.o.f(str3, "get(...)");
                            concurrentHashMap3.put(str2, str3);
                        }
                    }
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j(U(), "onProcessResult, HttpHeader = " + concurrentHashMap3, null);
        int i19 = response.f410300f;
        String str4 = response.f410298d;
        if (i19 != 3) {
            if (i19 == 4) {
                kotlin.jvm.internal.o.d(str4);
                if (x8.K0(str4)) {
                    com.tencent.mm.sdk.platformtools.m2.e(o1(), "search contact err: null or nill url", null);
                } else {
                    f1(106);
                    Bundle bundle = new Bundle();
                    bundle.putString("search_contact_data_url", str4);
                    bundle.putInt("webview_binder_id", j1().e());
                    try {
                        e0().V3(106, bundle);
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.s(o1(), "startSearchContact, ex = " + e16.getMessage(), null);
                    }
                }
            } else if (i19 != 20) {
                Iterator it = this.W.iterator();
                while (it.hasNext()) {
                    if (((g3) it.next()).l(i16, reqUrl, response)) {
                    }
                }
                z16 = false;
            } else {
                kotlin.jvm.internal.o.d(str4);
                f1(106);
                Bundle bundle2 = new Bundle();
                bundle2.putString("emoji_store_jump_url", str4);
                bundle2.putInt("webview_binder_id", j1().e());
                try {
                    e0().V3(i31.i.CTRL_INDEX, bundle2);
                } catch (Exception e17) {
                    com.tencent.mm.sdk.platformtools.m2.s(o1(), "startSearchContact, ex = " + e17.getMessage(), null);
                }
            }
            z16 = true;
            break;
        }
        com.tencent.mm.sdk.platformtools.m2.j(o1(), "getA8key-app: " + str4, null);
        if (!(str4 == null || str4.length() == 0)) {
            g1(str4);
            z16 = true;
            break;
        }
        com.tencent.mm.sdk.platformtools.m2.e(o1(), "getA8key-app, fullUrl is null", null);
        z16 = false;
        if (z16) {
            return true;
        }
        Iterator it5 = this.Y.iterator();
        while (it5.hasNext()) {
            ((d3) it5.next()).l(i16, reqUrl, response);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:263:0x030a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean g1(java.lang.String r20) throws java.io.UnsupportedEncodingException {
        /*
            Method dump skipped, instructions count: 847
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.core.c3.g1(java.lang.String):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x01a9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean h1(java.lang.String r19) {
        /*
            Method dump skipped, instructions count: 451
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.core.c3.h1(java.lang.String):boolean");
    }

    public final String i1() {
        return !p0(this.f171893g0) ? "" : d0().getStringExtra("KPublisherId");
    }

    @Override // com.tencent.mm.plugin.webview.core.q0, yb0.m2
    public void j(Intent intent) {
        kotlin.jvm.internal.o.g(intent, "intent");
        String strU = U();
        Integer numValueOf = Integer.valueOf(V());
        ij4.b bVar = this.f171902l;
        com.tencent.mm.sdk.platformtools.m2.j(strU, "startWebViewController#%s, isPreload: %s", numValueOf, Boolean.valueOf(bVar.f270546n));
        this.I = true;
        this.B = intent;
        alive();
        F(new rj4.b(intent.getIntExtra(com.tencent.mm.ui.x2.f199141j, -1), new rj4.a(i())));
        Parcelable parcelableExtra = intent.getParcelableExtra("hardcode_jspermission");
        JsapiPermissionWrapper jsapiPermissionWrapper = parcelableExtra instanceof JsapiPermissionWrapper ? (JsapiPermissionWrapper) parcelableExtra : null;
        Parcelable parcelableExtra2 = intent.getParcelableExtra("hardcode_general_ctrl");
        GeneralControlWrapper generalControlWrapper = parcelableExtra2 instanceof GeneralControlWrapper ? (GeneralControlWrapper) parcelableExtra2 : null;
        com.tencent.mm.plugin.webview.permission.v vVar = this.Q;
        vVar.h(jsapiPermissionWrapper, generalControlWrapper);
        if (intent.hasExtra("scan_jspermission") && intent.hasExtra("scan_general_ctrl")) {
            String strI = i();
            Parcelable parcelableExtra3 = intent.getParcelableExtra("scan_jspermission");
            JsapiPermissionWrapper jsapiPermissionWrapper2 = parcelableExtra3 instanceof JsapiPermissionWrapper ? (JsapiPermissionWrapper) parcelableExtra3 : null;
            Parcelable parcelableExtra4 = intent.getParcelableExtra("scan_general_ctrl");
            vVar.g(strI, jsapiPermissionWrapper2, parcelableExtra4 instanceof GeneralControlWrapper ? (GeneralControlWrapper) parcelableExtra4 : null);
        }
        J(this.f171893g0);
        vk4.k0 k0Var = this.U;
        long j16 = k0Var.f384033s;
        long j17 = k0Var.f384036v;
        vj4.n procBootType = k0Var.f384031q;
        sj4.d dVar = this.f171892g;
        dVar.getClass();
        kotlin.jvm.internal.o.g(procBootType, "procBootType");
        dVar.f356818a = System.currentTimeMillis();
        dVar.f356821d = j16;
        dVar.f356822e = j17;
        dVar.f356824g = procBootType;
        dVar.f356823f.clear();
        dVar.f356826i = vj4.s.b();
        dVar.f356828k = bVar.f270546n;
        dVar.f356827j = k0Var.f384030p;
        String strI2 = i();
        kotlin.jvm.internal.o.g(strI2, "<set-?>");
        dVar.f356819b = strI2;
        String str = (String) ((oh5.n) this.f171922v).getValue();
        kotlin.jvm.internal.o.f(str, "<get-prefetchId>(...)");
        dVar.f356820c = str;
        vj4.n nVar = this.f171924w;
        kotlin.jvm.internal.o.g(nVar, "<set-?>");
        dVar.f356825h = nVar;
        if (!this.f171757f1) {
            oj4.b bVar2 = oj4.b.f320257a;
            String strI3 = i();
            if ((strI3 == null || strI3.length() == 0 ? false : wk5.n0.A(strI3, "adCgiRedirect=1", false, 2, null)) || bVar2.d(strI3)) {
                boolean zC = bVar2.c();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewHighRiskAdH5Interceptor", "checkInitAdInterceptor, controller.hash=" + hashCode() + "\uff0crawUrl=" + i() + ", expt=" + zC, null);
                String strI4 = i();
                boolean zA = strI4 == null || strI4.length() == 0 ? false : wk5.n0.A(strI4, "adCgiRedirect=1", false, 2, null);
                boolean zD = bVar2.d(i());
                if (zA) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1951, 2);
                }
                if (zD) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1951, 11);
                }
                if (zC) {
                    F(new oj4.c());
                    this.f171757f1 = true;
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1951, 1);
                }
            }
        }
        n1().b(d0().getBooleanExtra("KSetHiddenOnCaptureAsDefault", false), jd.f174825d);
        hashCode();
        i();
    }

    public final g2 j1() {
        return (g2) ((oh5.n) this.f171765n1).getValue();
    }

    @Override // com.tencent.mm.plugin.webview.core.q0
    public int k0(String str) {
        int i16 = this.f171882b.f433525f;
        if (i16 != 0) {
            return i16;
        }
        int i17 = 0;
        int intExtra = d0().getIntExtra("geta8key_scene", 0);
        if (intExtra == 0) {
            intExtra = 1;
            if (!(str == null || str.length() == 0)) {
                try {
                    if (p0(this.f171891f0)) {
                        if (e0().hb(str)) {
                            intExtra = 8;
                        } else if (e0().w7(str)) {
                            Bundle bundle = new Bundle();
                            bundle.putString("enterprise_biz_username", str);
                            try {
                                Bundle bundleF1 = e0().f1(102, bundle);
                                if (bundleF1 != null) {
                                    bundleF1.getBoolean("is_enterprise_username");
                                }
                            } catch (RemoteException unused) {
                                com.tencent.mm.sdk.platformtools.m2.e(o1(), "invoke the check enterprise failed", null);
                            }
                            intExtra = 7;
                        }
                    }
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.e(o1(), "getScene fail, ex = " + e16.getMessage(), null);
                }
                i17 = intExtra;
            }
        } else {
            i17 = intExtra;
        }
        com.tencent.mm.sdk.platformtools.m2.j(o1(), "KGetA8KeyScene = %s", Integer.valueOf(i17));
        return i17;
    }

    public final String k1() {
        String title = this.f171880a.getTitle();
        if (title != null) {
            return title;
        }
        String stringExtra = d0().getStringExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        if (stringExtra != null) {
            return stringExtra;
        }
        String stringExtra2 = d0().getStringExtra("webpageTitle");
        return stringExtra2 == null ? "" : stringExtra2;
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x00da  */
    @Override // com.tencent.xweb.h1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void l(com.tencent.xweb.WebView r8, java.lang.String r9, boolean r10) {
        /*
            Method dump skipped, instructions count: 441
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.core.c3.l(com.tencent.xweb.WebView, java.lang.String, boolean):void");
    }

    public final Point l1() {
        return this.f171770s1.f171945c;
    }

    @Override // com.tencent.xweb.h1
    public void m(WebView webView, String url) {
        kotlin.jvm.internal.o.g(url, "url");
        com.tencent.mm.sdk.platformtools.m2.j(o1(), "edw onLoadResource opt, url = ".concat(url), null);
        if (O(url)) {
            com.tencent.mm.sdk.platformtools.m2.f(o1(), "onLoadResource, canLoadUrl fail, url = ".concat(url), null);
            return;
        }
        q5 q5VarD = this.P0.d();
        q5VarD.getClass();
        if (x8.K0(url)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebviewReporter", "WebViewRenderReporter.onLoadResource failed, url is null", null);
            return;
        }
        try {
            if (x8.K0(q5VarD.f173004c) || url.equals(q5VarD.f173004c) || !q5VarD.f173005d) {
                return;
            }
            ConcurrentHashMap concurrentHashMap = q5VarD.f173002a;
            if (concurrentHashMap.containsKey(q5VarD.f173004c)) {
                concurrentHashMap.put(q5VarD.f173004c, Long.valueOf(System.currentTimeMillis() - ((Long) concurrentHashMap.get(q5VarD.f173004c)).longValue()));
            }
            q5VarD.f173005d = false;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WebviewReporter", e16, "onLoadResource", new Object[0]);
        }
    }

    public final long m1() {
        return this.f171770s1.f171946d;
    }

    /* JADX WARN: Removed duplicated region for block: B:141:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x022a  */
    @Override // com.tencent.xweb.h1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void n(com.tencent.xweb.WebView r22, java.lang.String r23) {
        /*
            Method dump skipped, instructions count: 586
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.core.c3.n(com.tencent.xweb.WebView, java.lang.String):void");
    }

    public final ld n1() {
        return (ld) ((oh5.n) this.Z0).getValue();
    }

    @Override // com.tencent.xweb.h1
    public void o(WebView webView, String str) {
        String url;
        Object[] objArr;
        Parcelable parcelable;
        String strEncode;
        if (v0()) {
            com.tencent.mm.sdk.platformtools.m2.s(U(), "ActivityFinished", null);
        } else {
            if (webView == null || (url = webView.getUrl()) == null) {
                url = str;
            }
            String strX = X(url == null ? "" : url);
            com.tencent.mm.sdk.platformtools.m2.j(U(), "WebView-Trace onPageFinished#" + V() + ": " + url + ", callbackUrl:" + strX, null);
            if (!this.f171931z0.contains(Integer.valueOf(this.f171911p0)) && !w0()) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1200L, 104L, 1L, false);
                com.tencent.mm.sdk.platformtools.m2.j(U(), "WebView-Trace onPageFinished#" + V() + " callback before onPageCommitVisible", null);
            }
            K(this.f171913q0, B0(url));
            Iterator it = this.X.iterator();
            while (it.hasNext()) {
                n1 n1Var = (n1) it.next();
                if (x0()) {
                    n1Var.c(webView, strX);
                }
            }
            L(webView, url);
        }
        this.U.a("onPageFinished", System.currentTimeMillis());
        com.tencent.mm.plugin.webview.model.k.c(this.f171880a, str, u1());
        if (I(str)) {
            return;
        }
        if (!this.f171762k1) {
            this.f171762k1 = true;
            vk4.l0 l0Var = this.f171898j;
            if (l0Var != null) {
                l0Var.f384057l = System.currentTimeMillis();
            }
            vk4.l0 l0Var2 = this.f171898j;
            if (l0Var2 != null) {
                l0Var2.f384052g = l0Var2.f384054i - l0Var2.f384053h;
                long j16 = l0Var2.f384057l - l0Var2.f384046a;
                if (j16 > 0) {
                    l0Var2.f384050e = ((vg0.c) rg0.j1.p().a()).f381492e.f381487f > l0Var2.f384046a;
                    StringBuilder sb6 = new StringBuilder("Web-Trace Report kernelMode=");
                    int i16 = l0Var2.f384047b;
                    sb6.append(i16);
                    sb6.append(", progressMode=");
                    int i17 = l0Var2.f384048c;
                    sb6.append(i17);
                    sb6.append(", progressLaunchTime=");
                    sb6.append(l0Var2.f384049d);
                    sb6.append(", isProgressColdLaunch=");
                    sb6.append(l0Var2.f384050e);
                    sb6.append(", webViewCreateTime=");
                    sb6.append(l0Var2.f384051f);
                    sb6.append(", bindCostTime=");
                    sb6.append(l0Var2.f384052g);
                    sb6.append(",isMPPreloadController=");
                    sb6.append(l0Var2.f384055j);
                    sb6.append(", isRenderProcessInit:");
                    sb6.append(l0Var2.f384058m);
                    sb6.append(", isGPUProcessInit:");
                    sb6.append(l0Var2.f384060o);
                    sb6.append(", isRenderSandBoxProcessInit:");
                    sb6.append(l0Var2.f384059n);
                    sb6.append(", onPageFinishedTime:");
                    sb6.append(j16);
                    sb6.append(", isFirstStartWebViewAfterBoot:");
                    sb6.append(l0Var2.f384061p);
                    sb6.append(" enhanceBitFlag:");
                    sb6.append(vk4.l0.f384045r);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewPerformanceMonitor", sb6.toString(), null);
                    try {
                        strEncode = URLEncoder.encode(str == null ? "" : str, rv.f32703b);
                    } catch (Throwable unused) {
                        strEncode = "";
                    }
                    com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                    Object[] objArr2 = new Object[21];
                    objArr2[0] = Integer.valueOf(i16);
                    objArr2[1] = Integer.valueOf(i17);
                    objArr2[2] = Long.valueOf(l0Var2.f384049d);
                    objArr2[3] = Integer.valueOf(l0Var2.f384050e ? 1 : 0);
                    objArr2[4] = Long.valueOf(l0Var2.f384051f);
                    objArr2[5] = Long.valueOf(l0Var2.f384052g);
                    objArr2[6] = Integer.valueOf(l0Var2.f384055j ? 1 : 0);
                    objArr2[7] = Integer.valueOf(BuildConfig.SDK_VERSION_CODE);
                    objArr2[8] = Integer.valueOf(com.tencent.xweb.z2.f(com.tencent.mm.sdk.platformtools.a3.f181960a));
                    objArr2[9] = Integer.valueOf(XWalkEnvironment.k());
                    objArr2[10] = Integer.valueOf(XWalkEnvironment.e() ? 1 : 2);
                    objArr2[11] = 1;
                    objArr2[12] = Long.valueOf(j16);
                    objArr2[13] = Integer.valueOf(l0Var2.f384058m ? 2 : 1);
                    objArr2[14] = Integer.valueOf(l0Var2.f384059n ? 2 : 1);
                    objArr2[15] = Integer.valueOf(l0Var2.f384060o ? 2 : 1);
                    objArr2[16] = strEncode;
                    int i18 = com.tencent.mm.pluginsdk.model.t3.f179156a;
                    objArr2[17] = 3;
                    objArr2[18] = Integer.valueOf(l0Var2.f384056k ? 1 : 0);
                    objArr2[19] = Integer.valueOf(l0Var2.f384061p);
                    objArr2[20] = Integer.valueOf(vk4.l0.f384045r);
                    g0Var.c(25365, objArr2);
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j(o1(), "edw onPageFinished opt, url = %s", str);
        w5 w5Var = this.P0;
        if (w5Var.f173114i == null) {
            w5Var.f173114i = new m5();
        }
        m5 m5Var = w5Var.f173114i;
        if (m5Var.f172957a && !m5Var.f172958b) {
            try {
                Uri uri = Uri.parse(str);
                if (str.startsWith("http")) {
                    String host = uri.getHost();
                    if (host != null && host.equalsIgnoreCase("v.html5.qq.com")) {
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(283L, 0L, 1L, true);
                        m5Var.f172958b = true;
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebviewReporter.DomainReporter", "onPageFinished, domain visit reported, url = %s", str);
                    }
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebviewReporter.DomainReporter", "onPageFinished, url not startswith http", null);
                }
            } catch (Exception unused2) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebviewReporter.DomainReporter", "onPageFinished, parse url fail, url = %s", str);
            }
        }
        m7 m7Var = m7.f175628i;
        if (!x8.K0(m7Var.f175629a)) {
            m7Var.c(2, "", 0);
        }
        com.tencent.mm.plugin.webview.modeltools.m1 m1Var = (com.tencent.mm.plugin.webview.modeltools.m1) ((oh5.n) this.f171760i1).getValue();
        m1Var.getClass();
        try {
            m1Var.a(str);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewURLRouteList", "add exp = %s", c4.c(e16));
        }
        boolean booleanExtra = d0().getBooleanExtra("shouldForceViewPort", false);
        o1();
        if (booleanExtra) {
            String stringExtra = d0().getStringExtra("view_port_code");
            kotlin.jvm.internal.o.d(webView);
            objArr = null;
            webView.evaluateJavascript(stringExtra, null);
        } else {
            objArr = null;
        }
        kotlin.jvm.internal.o.d(str);
        if (O(str)) {
            com.tencent.mm.sdk.platformtools.m2.f(o1(), "onPageFinished, canLoadUrl fail, url = ".concat(str), objArr);
            return;
        }
        if (kotlin.jvm.internal.o.b(str, this.f171763l1)) {
            com.tencent.mm.sdk.platformtools.m2.j(o1(), "onPageFinished, js is finished loaded", objArr);
            return;
        }
        if (w5Var.f173108c == null) {
            w5Var.f173108c = new u5(w5Var);
        }
        u5 u5Var = w5Var.f173108c;
        u5Var.getClass();
        if (x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebviewReporter", "WebviewOpenUrl.stopLoadUrl failed, url is null", null);
        } else {
            HashMap map = u5Var.f173077a;
            if (map.containsKey(str)) {
                map.put(str, Long.valueOf(System.currentTimeMillis() - ((Long) map.get(str)).longValue()));
            }
        }
        q5 q5VarD = w5Var.d();
        q5VarD.getClass();
        if (x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebviewReporter", "WebViewRenderReporter.onPageFinish failed, url is null", null);
        } else {
            ConcurrentHashMap concurrentHashMap = q5VarD.f173003b;
            try {
                if (concurrentHashMap.containsKey(str)) {
                    concurrentHashMap.put(str, Long.valueOf(System.currentTimeMillis() - ((Long) concurrentHashMap.get(str)).longValue()));
                }
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WebviewReporter", e17, "onPageFinish", new Object[0]);
            }
        }
        if (w5Var.f173111f == null) {
            w5Var.f173111f = new r5(w5Var);
        }
        r5 r5Var = w5Var.f173111f;
        if (!r5Var.f173030c) {
            r5Var.f173030c = true;
            int iE = w5.e();
            boolean z16 = x8.f182599a;
            long jCurrentTimeMillis = System.currentTimeMillis() - r5Var.f173028a;
            if (jCurrentTimeMillis >= 0 && jCurrentTimeMillis <= 180000) {
                String str2 = r5Var.f173032e;
                Object[] objArr3 = new Object[11];
                objArr3[0] = 4;
                objArr3[1] = Long.valueOf(jCurrentTimeMillis);
                objArr3[2] = Integer.valueOf(iE);
                String strReplace = r5Var.f173029b;
                if (strReplace != null) {
                    strReplace = strReplace.replace(",", "!");
                }
                objArr3[3] = strReplace;
                objArr3[4] = 0;
                objArr3[5] = 0;
                objArr3[6] = 0;
                objArr3[7] = Integer.valueOf(w5.f173104p);
                objArr3[8] = Integer.valueOf(w5.f173105q);
                objArr3[9] = Integer.valueOf(r5Var.f173031d);
                objArr3[10] = r5Var.f173032e;
                w5.a(str2, objArr3);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebviewReporter", "WebViewTotalTimeReporter.report url : %s, cost time : %d, netType : %d, %d, %d, getA8KeyScene:%d, prePublishid:%s", r5Var.f173029b, Long.valueOf(jCurrentTimeMillis), Integer.valueOf(iE), Integer.valueOf(w5.f173104p), Integer.valueOf(w5.f173105q), Integer.valueOf(r5Var.f173031d), r5Var.f173032e);
            }
        }
        Bundle bundle = (Bundle) d0().getParcelableExtra("jsapiargs");
        if (bundle != null && (parcelable = bundle.getParcelable("KSnsAdTag")) != null && (parcelable instanceof SnsAdClick)) {
            String string = bundle.getString("KAnsUxInfo", "");
            w5Var.f().f173133a = (SnsAdClick) parcelable;
            x4 x4VarF = w5Var.f();
            String str3 = System.currentTimeMillis() + "";
            kotlin.jvm.internal.o.d(string);
            String[] strArr = {str, "1", str3, string};
            x4VarF.getClass();
            for (int i19 = 0; i19 < 4; i19++) {
                x4VarF.f173135c.add(strArr[i19]);
            }
            w5Var.f().a();
        }
        y9.f177492a.a(d0(), str, true);
        this.f171768q1 = x8.i1();
    }

    public final String o1() {
        return (String) ((oh5.n) this.Q0).getValue();
    }

    @Override // com.tencent.xweb.h1
    public void p(WebView view, String url, Bitmap bitmap) {
        Parcelable parcelable;
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(url, "url");
        this.f171761j1 = true;
        if (v0()) {
            com.tencent.mm.sdk.platformtools.m2.s(U(), "ActivityFinished", null);
        } else {
            K(this.f171903l0, url);
            com.tencent.mm.sdk.platformtools.m2.j(U(), "WebView-Trace onPageStarted#" + V() + ": " + url, null);
            this.f171928y = url;
            synchronized (this) {
                com.tencent.mm.sdk.platformtools.m2.j(U(), "resetPageActions clear status:" + url + ", [" + ph5.n0.e0(this.f171931z0, ",", null, null, 0, null, null, 62, null) + "] actions: [" + ph5.n0.e0(this.B0, ",", null, null, 0, null, null, 62, null) + ']', null);
                this.f171931z0.clear();
                this.B0.clear();
                this.f171929y0.clear();
                for (e eVar : T()) {
                    BaseWebViewController$WebAction baseWebViewController$WebAction = eVar.f171788a;
                    baseWebViewController$WebAction.setController(this);
                    if (baseWebViewController$WebAction instanceof BaseWebViewController$PageAction) {
                        this.f171929y0.add(new oh5.l(baseWebViewController$WebAction, eVar.f171789b));
                    }
                }
                R0(url);
                this.F = "";
            }
            Iterator it = this.X.iterator();
            while (it.hasNext()) {
                n1 n1Var = (n1) it.next();
                if (x0()) {
                    n1Var.h(view, X(url));
                }
            }
        }
        this.U.a("onPageStarted", System.currentTimeMillis());
        com.tencent.mm.plugin.webview.model.k.c(this.f171880a, url, u1());
        if (I(url)) {
            return;
        }
        if (!this.f171880a.v(TXLiveConstants.PLAY_EVT_PLAY_END)) {
            g0().j();
        }
        vk4.p0.a(url);
        com.tencent.mm.sdk.platformtools.m2.j(o1(), "edw onPageStarted opt, url = ".concat(url), null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(155L, 0L, 1L, false);
        ((wa0.u) ((xa0.d0) bv4.n0.c(xa0.d0.class))).da(i1(), 0);
        if (vs4.c.a() && kotlin.jvm.internal.o.b("http://www.dktest-mmcrash.com/", url)) {
            nh5.a.g("test errlog in tools " + new SimpleDateFormat(TimeUtil.YYYY2MM2DD_HH1MM1SS).format(new Date()), false);
        }
        this.f171759h1 = this.f171928y;
        long jI1 = x8.i1();
        k2 k2Var = (k2) ((oh5.n) this.f171754c1).getValue();
        k2Var.getClass();
        Looper.myQueue().addIdleHandler(new j2(k2Var, url, jI1, 1));
        this.P0.h().f172893n = this.f171759h1;
        this.f171928y = url;
        m7 m7Var = m7.f175628i;
        String str = m7Var.f175634f;
        String str2 = m7Var.f175629a;
        m7Var.f175634f = url;
        if (!x8.K0(str2)) {
            m7Var.c(1, str, 0);
        }
        o1();
        if (O(url)) {
            com.tencent.mm.sdk.platformtools.m2.f(o1(), "onPageStarted, canLoadUrl fail, url = ".concat(url), null);
            return;
        }
        com.tencent.mm.plugin.webview.modeltools.m1 m1Var = (com.tencent.mm.plugin.webview.modeltools.m1) ((oh5.n) this.f171760i1).getValue();
        m1Var.getClass();
        try {
            m1Var.a(url);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewURLRouteList", "add exp = %s", c4.c(e16));
        }
        w5 w5Var = this.P0;
        if (w5Var.f173108c == null) {
            w5Var.f173108c = new u5(w5Var);
        }
        u5 u5Var = w5Var.f173108c;
        int iR = R();
        String strI1 = i1();
        u5Var.f173078b = iR;
        u5Var.f173079c = strI1;
        if (x8.K0(url)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebviewReporter", "WebviewOpenUrl.startLoadUrl failed, url is null", null);
        } else {
            HashMap map = u5Var.f173077a;
            if (!map.containsKey(url)) {
                map.put(url, Long.valueOf(System.currentTimeMillis()));
            }
        }
        Bundle bundle = (Bundle) d0().getParcelableExtra("jsapiargs");
        if (bundle != null && (parcelable = bundle.getParcelable("KSnsAdTag")) != null && (parcelable instanceof SnsAdClick)) {
            String string = bundle.getString("KAnsUxInfo", "");
            this.P0.f().f173133a = (SnsAdClick) parcelable;
            x4 x4VarF = this.P0.f();
            String str3 = System.currentTimeMillis() + "";
            kotlin.jvm.internal.o.d(string);
            String[] strArr = {url, "0", str3, string};
            x4VarF.getClass();
            for (int i16 = 0; i16 < 4; i16++) {
                x4VarF.f173135c.add(strArr[i16]);
            }
            this.P0.f().a();
        }
        y9.f177492a.a(d0(), url, false);
        if (this.f171770s1.c(url) || !this.f171882b.f433526g) {
            return;
        }
        if (com.tencent.mm.plugin.webview.modeltools.c0.f173192a == null) {
            com.tencent.mm.plugin.webview.modeltools.c0.f173192a = new ArrayList();
        }
        if (com.tencent.mm.plugin.webview.modeltools.c0.f173192a.contains(url)) {
            return;
        }
        com.tencent.mm.plugin.webview.modeltools.c0.f173192a.add(url);
    }

    public boolean p1(String url) {
        kotlin.jvm.internal.o.g(url, "url");
        Iterator it = ((ArrayList) this.f171769r1).iterator();
        while (it.hasNext()) {
            kj4.a aVar = (kj4.a) it.next();
            if (aVar.a(url)) {
                com.tencent.mm.sdk.platformtools.m2.j(o1(), "url handled, url = ".concat(url), null);
                boolean zE = aVar.e(url);
                com.tencent.mm.sdk.platformtools.m2.j(o1(), "url handled, ret = " + zE + ", url = " + url, null);
                return true;
            }
        }
        return false;
    }

    @Override // com.tencent.mm.plugin.webview.core.q0, com.tencent.xweb.h1
    public void q(WebView webView, int i16, String str, String str2) {
        if (!p0(this.f171893g0)) {
            com.tencent.mm.sdk.platformtools.m2.j(o1(), "onReceivedError, intent not ready", null);
            return;
        }
        String strA = w9.a(R.string.fy9);
        com.tencent.mm.sdk.platformtools.m2.e(o1(), "edw onReceivedError, failingUrl = %s, errorCode = %d, desc = %s, isNetworkConnected = %b, allowFileAccess = %b", str2, Integer.valueOf(i16), str, Boolean.valueOf(w4.s(com.tencent.mm.sdk.platformtools.a3.f181960a)), Boolean.valueOf(this.f171880a.getSettings().b()));
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.idkeyStat(155L, 1L, 1L, false);
        g0Var.idkeyStat(155L, vj4.a.a(i16), 1L, false);
        ((wa0.u) ((xa0.d0) bv4.n0.c(xa0.d0.class))).da(i1(), 1);
        ((wa0.u) ((xa0.d0) bv4.n0.c(xa0.d0.class))).da(i1(), vj4.a.a(i16));
        ((wa0.u) ((xa0.d0) bv4.n0.c(xa0.d0.class))).aa(i1(), i(), vj4.a.a(i16), this.P0.g().f172950b);
        super.q(webView, i16, str, str2);
        m7 m7Var = m7.f175628i;
        if (!x8.K0(m7Var.f175629a)) {
            m7Var.c(3, "", i16);
        }
        this.P0.f().f173134b = i16;
        y9.f177493b = i16;
        if (((Boolean) ((oh5.n) this.f171753b1).getValue()).booleanValue()) {
            E0();
        }
        try {
            if (kotlin.jvm.internal.o.b(new URL(str2).getHost(), strA)) {
                ((rd5.t0) rd5.t0.f344539d).h(new u2(str2, i16, strA, this), "WebViewUI.CheckDNS");
            }
        } catch (MalformedURLException e16) {
            com.tencent.mm.sdk.platformtools.m2.n(o1(), e16, "check mp url", new Object[0]);
        }
        super.q(webView, i16, str, str2);
    }

    public final boolean q1() {
        return this.f171770s1.f171943a;
    }

    @Override // com.tencent.mm.plugin.webview.core.q0
    public void r0() {
        F(new z4());
        ((kz.a) ((lz.h) bv4.n0.c(lz.h.class))).da("appbrand");
        F(new rj4.i());
        F(new com.tencent.mm.plugin.webview.webcompt.g1());
        MMWebView mMWebView = this.f171880a;
        mMWebView.setWebViewClient(this);
        com.tencent.xweb.z0 settings = mMWebView.getSettings();
        yb0.g2 g2Var = this.f171882b;
        settings.E(((Boolean) ((oh5.n) g2Var.f433520a.f433546b).getValue()).booleanValue());
        settings.z(true);
        yb0.l2 l2Var = g2Var.f433520a;
        settings.r(((Boolean) ((oh5.n) l2Var.f433545a).getValue()).booleanValue());
        settings.P(true);
        settings.G(true);
        settings.M(false);
        settings.L(false);
        settings.C(true);
        settings.D(true);
        settings.J(0);
        settings.l(10485760L);
        settings.m(mMWebView.getContext().getDir("webviewcache", 0).getAbsolutePath());
        settings.k(true);
        settings.t(true);
        settings.u(vj0.b.Y() + "databases/");
        settings.h(true);
        String strG = settings.g();
        kotlin.jvm.internal.o.d(strG);
        if (!wk5.n0.y(strG, " MicroMessenger/", false)) {
            zc1.n0 yVar = (zc1.n0) uc.f.a(zc1.n0.class);
            if (yVar == null) {
                yVar = new com.tencent.mm.plugin.appbrand.luggage.customize.y(mMWebView.getContext());
            }
            vk4.v vVar = vk4.w.f384093f;
            ((r4) ((oh5.n) vk4.w.f384094g).getValue()).putString("key_web_prefetch_ua", strG);
            String strA = zc1.o0.a(mMWebView.getContext(), strG, yVar);
            g0().f247424b = strA;
            settings.Q(strA);
        }
        if (!((Boolean) ((oh5.n) l2Var.f433547c).getValue()).booleanValue()) {
            mMWebView.setVerticalScrollBarEnabled(false);
            mMWebView.setHorizontalScrollBarEnabled(false);
        }
        com.tencent.xweb.d.g().d(true);
        com.tencent.xweb.d.g().f(mMWebView, true);
        if (mMWebView.f197975t) {
            String url = mMWebView.getUrl();
            if (url == null) {
                url = "";
            }
            Q0(url);
        }
        ((HashSet) mMWebView.f197981z).add(this.f171885c0);
        vk4.l0 l0Var = this.f171898j;
        if (l0Var != null) {
            l0Var.f384053h = System.currentTimeMillis();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        vk4.k0 k0Var = this.U;
        k0Var.a("onTryBindServiceStart", jCurrentTimeMillis);
        com.tencent.mm.sdk.platformtools.m2.j(U(), "WebView-Trace tryBindService", null);
        k3.f171845a.a(true, (Class) ((oh5.n) this.R0).getValue(), new b(new WeakReference(this)));
        k0Var.a("onTryBindServiceEnd", System.currentTimeMillis());
        F(new fj4.p());
        F(new fj4.i());
        F(new fj4.c());
    }

    public void r1() {
    }

    public final void s1() {
        int intExtra = d0().getIntExtra("pay_channel", -1);
        if (intExtra != -1) {
            com.tencent.mm.sdk.platformtools.m2.j(o1(), "hy: found channel in intent. pay channel: %d", Integer.valueOf(intExtra));
            return;
        }
        int iI9 = e0().i9();
        if (iI9 != -1) {
            com.tencent.mm.sdk.platformtools.m2.j(o1(), "hy: found channel in channel helper. pay channel: %d", Integer.valueOf(iI9));
            d0().putExtra("pay_channel", iI9);
        }
    }

    public final boolean t1() {
        try {
            String stringExtra = d0().getStringExtra("srcUsername");
            String stringExtra2 = d0().getStringExtra("bizofstartfrom");
            if (stringExtra == null || wk5.n0.K(stringExtra)) {
                return false;
            }
            return kotlin.jvm.internal.o.b(stringExtra2, "enterpriseHomeSubBrand");
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.tencent.xweb.h1
    public void u(WebView webView, com.tencent.xweb.l0 l0Var, SslError sslError) {
        int i16;
        if (!p0(this.f171893g0)) {
            com.tencent.mm.sdk.platformtools.m2.j(o1(), "onReceivedSslError, intent not ready", null);
            return;
        }
        String url = (webView != null ? webView.getUrl() : null) == null ? this.f171928y : webView.getUrl();
        if (url != null) {
            ((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).getClass();
            String HARDCODE_URL = uk1.l.f373587b;
            kotlin.jvm.internal.o.f(HARDCODE_URL, "HARDCODE_URL");
            if (wk5.i0.w(url, HARDCODE_URL, false)) {
                url = i();
            }
        }
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.idkeyStat(155L, 1L, 1L, false);
        g0Var.idkeyStat(155L, 30L, 1L, false);
        ((wa0.u) ((xa0.d0) bv4.n0.c(xa0.d0.class))).da(i1(), 1);
        ((wa0.u) ((xa0.d0) bv4.n0.c(xa0.d0.class))).da(i1(), 30);
        ((wa0.u) ((xa0.d0) bv4.n0.c(xa0.d0.class))).aa(i1(), i(), 30, this.P0.g().f172950b);
        ((com.tencent.mm.plugin.webview.ui.tools.t) ((oh5.n) this.f171758g1).getValue()).b(url, l0Var, sslError);
        l0Var.cancel();
        String strU = U();
        StringBuilder sb6 = new StringBuilder("WebView-Trace onReceivedSslError#");
        sb6.append(V());
        sb6.append(", ");
        sb6.append(sslError != null ? sslError.toString() : null);
        com.tencent.mm.sdk.platformtools.m2.j(strU, sb6.toString(), null);
        if (!p0(this.f171893g0)) {
            com.tencent.mm.sdk.platformtools.m2.j(U(), "onReceivedSslError, intent not ready", null);
            return;
        }
        if (p0(this.f171891f0)) {
            g1 g1VarI0 = i0();
            String strW = W(a0());
            MMWebView mMWebView = this.f171880a;
            if (mMWebView == null) {
                i16 = 0;
            } else {
                i16 = mMWebView.isXWalkKernel() ? 2 : 3;
            }
            int iJ0 = j0();
            if (g1VarI0.d() && sslError != null) {
                ((rd5.t0) rd5.t0.f344539d).h(new e1(sslError, g1VarI0, strW, i16, iJ0), "MicroMsg.WebPageErrorMonitor");
            }
        }
        Iterator it = this.X.iterator();
        while (it.hasNext()) {
            n1 n1Var = (n1) it.next();
            if (x0()) {
                n1Var.l(webView, l0Var, sslError);
            }
        }
    }

    @Override // com.tencent.mm.plugin.webview.core.q0
    public com.tencent.xweb.y0 u0(WebView webview, com.tencent.xweb.x0 request, Bundle bundle) {
        String string;
        com.tencent.xweb.y0 y0VarA;
        kotlin.jvm.internal.o.g(webview, "webview");
        kotlin.jvm.internal.o.g(request, "request");
        if (x0() && p0(this.f171891f0) && (y0VarA = this.f171755d1.a(request.getUrl().toString(), request, !((Boolean) ((oh5.n) this.f171756e1).getValue()).booleanValue(), e0())) != null) {
            return y0VarA;
        }
        com.tencent.mm.sdk.platformtools.m2.j(U(), "shouldInterceptRequest, url = " + request.getUrl() + ", method = " + request.getMethod() + ", isForMainFrame = " + request.isForMainFrame(), null);
        String string2 = request.getUrl().toString();
        kotlin.jvm.internal.o.f(string2, "toString(...)");
        if (O(string2)) {
            return null;
        }
        if (bundle != null) {
            try {
                int i16 = bundle.getInt("resourceType");
                if (i16 == 1 || i16 == 7) {
                    com.tencent.mm.sdk.platformtools.m2.j(U(), "get resoutce type is iframe : %d, start geta8key", Integer.valueOf(i16));
                    com.tencent.mm.plugin.webview.permission.d dVarP = P();
                    String strA0 = a0();
                    dVarP.getClass();
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuggageGetA8Key", "setOuterUrlForIframe(%s)", strA0);
                    dVarP.f173346t = strA0;
                    V0(string2, false, 5);
                    if (this.f171882b.f433526g) {
                        if (com.tencent.mm.plugin.webview.modeltools.c0.f173192a == null) {
                            com.tencent.mm.plugin.webview.modeltools.c0.f173192a = new ArrayList();
                        }
                        if (!com.tencent.mm.plugin.webview.modeltools.c0.f173192a.contains(string2)) {
                            com.tencent.mm.plugin.webview.modeltools.c0.f173192a.add(string2);
                        }
                    }
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.s(U(), "get resource type failed Exception ; " + e16.getMessage(), null);
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.s(U(), "get resource type failed Throwable ; " + th6.getMessage(), null);
            }
        }
        Iterator it = this.W.iterator();
        while (it.hasNext()) {
            com.tencent.xweb.y0 y0VarF = ((g3) it.next()).f(webview, request);
            if (y0VarF != null) {
                return y0VarF;
            }
        }
        if (!((Boolean) ((oh5.n) this.L0).getValue()).booleanValue()) {
            return null;
        }
        String[] strArr = q0.O0;
        int i17 = 0;
        for (int i18 = 0; i18 < 4; i18++) {
            String str = strArr[i18];
            i17++;
            Uri url = request.getUrl();
            if ((url == null || (string = url.toString()) == null || !wk5.i0.w(string, str, false)) ? false : true) {
                com.tencent.mm.sdk.platformtools.m2.j(U(), "QuickAppInterceptor interceptor url = " + str, null);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1551L, (long) i17, 1L);
                if (((Boolean) ((oh5.n) this.M0).getValue()).booleanValue()) {
                    com.tencent.mm.sdk.platformtools.m2.j(U(), "QuickAppInterceptor interceptor WebResourceResponse", null);
                    return new com.tencent.xweb.y0("", null, null);
                }
            }
        }
        return null;
    }

    public boolean u1() {
        return false;
    }

    public boolean v1(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        return kotlin.jvm.internal.o.b(context.getClass(), WebViewUI.class) || kotlin.jvm.internal.o.b(context.getClass(), MMWebViewUI.class);
    }

    public void w1(String url) {
        kotlin.jvm.internal.o.g(url, "url");
        boolean booleanExtra = d0().getBooleanExtra(com.tencent.mm.ui.x2.f199150s, false);
        com.tencent.mm.plugin.webview.permission.v vVar = this.Q;
        if (!((vVar.b().f181712d & 2) > 0) && !booleanExtra) {
            com.tencent.mm.sdk.platformtools.m2.s(o1(), "shouldOverride, allow inner open url, not allow", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j(o1(), "allowJumpWithoutPerm: " + booleanExtra, null);
        Bundle bundle = new Bundle();
        bundle.putInt("fromScene", 100);
        if (e0().N9(url, vVar.c().f(7), bundle)) {
            com.tencent.mm.sdk.platformtools.m2.j(o1(), "shouldOverride, built in url handled, url = ".concat(url), null);
        }
    }

    public void x1(String url, Map map, boolean z16) {
        kotlin.jvm.internal.o.g(url, "url");
        boolean zU1 = u1();
        MMWebView mMWebView = this.f171880a;
        com.tencent.mm.plugin.webview.model.k.c(mMWebView, url, zU1);
        com.tencent.mm.sdk.platformtools.m2.j(U(), "WebView-Trace loadUrl#" + V() + " url " + url, null);
        this.U.a("clientLoadUrl", System.currentTimeMillis());
        if (z16) {
            mMWebView.loadUrl(url, ph5.c1.h(new oh5.l("Pragma", "no-cache"), new oh5.l("Cache-Control", "no-cache")));
            return;
        }
        if (map == null || map.isEmpty()) {
            mMWebView.loadUrl(url);
        } else {
            mMWebView.loadUrl(url, map);
        }
    }

    public final void y1() {
        boolean z16;
        if (this.K0) {
            z16 = false;
        } else {
            gj4.m mVarG0 = g0();
            MMWebView mMWebView = this.f171880a;
            if (mVarG0 == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebViewReportOnLeaveHelper", "handler is null", null);
            } else {
                String url = mMWebView.getUrl();
                if (x8.K0(url)) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebViewReportOnLeaveHelper", "reportOnLeave currentUrl null", null);
                } else {
                    try {
                        URL url2 = new URL(url);
                        if (com.tencent.mm.plugin.webview.modeltools.f1.a(url2)) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewReportOnLeaveHelper", "reportOnLeave begin reportOnLeaveForMp", null);
                            com.tencent.mm.plugin.webview.modeltools.c1 c1Var = new com.tencent.mm.plugin.webview.modeltools.c1(mMWebView);
                            if (mVarG0.f247431i) {
                                mVarG0.f247423a.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + gj4.x2.c("reportOnLeaveForMP", new HashMap(), mVarG0.f247439q, mVarG0.f247440r) + ")", c1Var);
                            } else {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "reportOnLeaveForMp not ready", null);
                                c1Var.onReceiveValue(null);
                            }
                            z16 = true;
                        } else {
                            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebViewReportOnLeaveHelper", "reportOnLeave host not valid url:%s", url2);
                        }
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewReportOnLeaveHelper", "create url fail : " + e16.getLocalizedMessage(), null);
                    }
                }
            }
            z16 = false;
        }
        if (a0() != null && rg0.j1.s(sj1.u.class) != null) {
            if (((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).o(a0())) {
                av.g gVar = (av.g) ((yt.w2) bv4.n0.c(yt.w2.class));
                StringBuilder sb6 = new StringBuilder("writeWaterMark begin cleanUpCache, paramsMap ");
                HashMap map = gVar.f9415d;
                sb6.append(map.size());
                sb6.append(", pathCacheMap ");
                HashMap map2 = gVar.f9418g;
                sb6.append(map2.size());
                sb6.append(", bitMapCacheMap ");
                HashMap map3 = gVar.f9417f;
                sb6.append(map3.size());
                sb6.append(", set ");
                Set set = gVar.f9419h;
                sb6.append(set != null ? Integer.valueOf(set.size()) : null);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizPicWaterMarkService", sb6.toString(), null);
                map.clear();
                for (Map.Entry entry : map2.entrySet()) {
                    String str = (String) entry.getValue();
                    if (w6.k(str)) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizPicWaterMarkService", "writeWaterMark clean path success", null);
                        w6.h(str);
                    }
                }
                map2.clear();
                for (Map.Entry entry2 : map3.entrySet()) {
                    Bitmap bitmap = (Bitmap) entry2.getValue();
                    if (bitmap != null) {
                        bitmap.recycle();
                    }
                }
                map3.clear();
                Set set2 = gVar.f9419h;
                if (set2 != null) {
                    set2.clear();
                }
                ((r4) ((oh5.n) gVar.f9420i).getValue()).B("key_biz_water_mark_path_cache", gVar.f9419h);
            }
        }
        tk4.f fVar = this.U0;
        if (fVar != null) {
            synchronized (fVar) {
                try {
                    Iterator it = fVar.f365240f.iterator();
                    while (it.hasNext()) {
                        ((ze.e) it.next()).onDestroy();
                    }
                } catch (Exception e17) {
                    com.tencent.mm.sdk.platformtools.m2.e(fVar.f365239e, "onDestroy ex " + e17.getMessage(), null);
                }
                fVar.f365240f.clear();
                sk4.e eVar = fVar.f365241g;
                if (eVar != null) {
                    eVar.f357068j.clear();
                }
            }
        }
        a6 a6Var = this.S0;
        if (a6Var != null) {
            HashMap map4 = (HashMap) a6Var.f173836b;
            for (SparseBooleanArray sparseBooleanArray : map4.values()) {
                if (sparseBooleanArray != null) {
                    sparseBooleanArray.clear();
                }
            }
            map4.clear();
            a6Var.f173846l.clear();
            com.tencent.mm.ui.widget.dialog.i1 i1Var = a6Var.f173835J;
            if (i1Var != null) {
                if (i1Var.i()) {
                    a6Var.f173835J.t();
                }
                a6Var.f173835J.k();
                a6Var.f173835J = null;
            }
            a6Var.f173844j = null;
            a6Var.L = null;
            a6Var.Q = null;
            w3 w3Var = a6Var.f173855u;
            if (w3Var != null) {
                yt.n2 n2Var = w3Var.f176823g;
                if (n2Var != null) {
                    ((el1.d) ((oh5.n) ((cl1.m) n2Var).f24635d).getValue()).f();
                }
                w3Var.f176823g = null;
                w3Var.f176817a = null;
                w3Var.f176827k.clear();
                ((ArrayList) w3Var.f176824h).clear();
                w3Var.f176826j = null;
                ((LinkedList) w3Var.f176828l).clear();
                ((LinkedList) w3Var.f176829m).clear();
                ((LinkedList) w3Var.f176830n).clear();
                ((LinkedHashMap) w3.L).clear();
                a6Var.f173855u = null;
            }
        }
        D0();
        this.f171880a.removeJavascriptInterface("MicroMsg");
        this.f171880a.removeJavascriptInterface("JsApi");
        this.f171880a.removeJavascriptInterface("__wx");
        this.f171880a.removeJavascriptInterface("CustomFullscreenApi");
        this.f171880a.removeJavascriptInterface("__wxtag");
        try {
            this.f171880a.setWebChromeClient(null);
            this.f171880a.setWebViewClient(null);
            this.f171880a.setOnTouchListener(null);
            this.f171880a.setOnLongClickListener(null);
            this.f171880a.setVisibility(8);
            this.f171880a.removeAllViews();
            this.f171880a.clearView();
            if (!z16) {
                this.f171880a.destroy();
            }
        } catch (Exception e18) {
            com.tencent.mm.sdk.platformtools.m2.e(o1(), "releaseWebView, ex = %s", e18.getMessage());
        }
        this.U0 = null;
        n1().a(this.U0);
        this.S0 = null;
        this.T0 = null;
        this.Y0 = null;
    }

    public final void z1(Context context, String url, a6 a6Var, iw1.d0 aiSearchExperienceParam) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(aiSearchExperienceParam, "aiSearchExperienceParam");
        if (a6Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebViewController", "requestAiSearchConfig: webViewMenuHelper is null", null);
            return;
        }
        if (v1(context) || (context instanceof SosWebViewUI)) {
            a6Var.f173852r = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(aiSearchExperienceParam, 0);
            boolean z16 = a6Var.f173854t == 0 || System.currentTimeMillis() - a6Var.f173854t >= ((long) a6Var.f173853s);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewController", "requestAiSearchConfig: isMenuShowAiSearch = " + a6Var.f173852r + ", needRequestAiSearchConfigNow = " + z16, null);
            if (a6Var.f173852r == 2 && z16) {
                wq4.m0 m0Var = new wq4.m0();
                m0Var.f404554d = 0;
                m0Var.f404555e = com.tencent.mm.plugin.websearch.o1.a(0);
                m0Var.f404556f = null;
                m0Var.f404559i = 0L;
                m0Var.f404557g = 0L;
                m0Var.f404561n = url;
                m0Var.f404560m = gg5.t0.a();
                m0Var.f404564q = gg5.t0.a();
                com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
                lVar.f66574a = m0Var;
                lVar.f66575b = new wq4.n0();
                lVar.f66576c = "/cgi-bin/mmsearch-bin/aisummarysearchconfig";
                lVar.f66577d = 28417;
                lVar.f66578e = 0;
                lVar.f66579f = 0;
                ((z30.i) ((com.tencent.mm.ipcinvoker.wx_extension.x) bv4.n0.c(com.tencent.mm.ipcinvoker.wx_extension.x.class))).aa(lVar.a(), com.tencent.mm.plugin.webview.model.c.f172761a);
                if (com.tencent.mm.plugin.webview.model.h.f172865a.a(url)) {
                    a6Var.f173853s = com.tencent.mm.plugin.webview.model.h.f172868d;
                } else {
                    a6Var.f173853s = com.tencent.mm.plugin.webview.model.h.f172867c;
                }
                a6Var.f173854t = System.currentTimeMillis();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c3(MMWebView viewWV, w5 webviewReportMgr, yb0.g2 options, Set set, gj4.i iVar) {
        super(viewWV, options, set, iVar);
        kotlin.jvm.internal.o.g(viewWV, "viewWV");
        kotlin.jvm.internal.o.g(webviewReportMgr, "webviewReportMgr");
        kotlin.jvm.internal.o.g(options, "options");
        this.P0 = webviewReportMgr;
        this.Q0 = oh5.h.a(new l2(this));
        this.R0 = oh5.h.a(z2.f171995d);
        this.V0 = new com.tencent.mm.plugin.webview.ui.tools.floatball.x();
        this.W0 = new s4();
        this.Z0 = oh5.h.a(new b3(this));
        this.f171752a1 = oh5.h.a(new p2(this));
        this.f171753b1 = oh5.h.a(new q2(this));
        this.f171754c1 = oh5.h.a(new a3(this));
        this.f171755d1 = new o4(Z());
        this.f171756e1 = oh5.h.a(new r2(this));
        this.f171758g1 = oh5.h.a(new y2(viewWV));
        this.f171760i1 = oh5.h.a(w2.f171981d);
        this.f171763l1 = "file:///android_asset/jsapi/wxjs.js";
        this.f171764m1 = new HashSet();
        this.f171765n1 = oh5.h.a(new x2(this));
        this.f171766o1 = new n2(new WeakReference(this));
        this.f171767p1 = new m2(new WeakReference(this));
        this.f171769r1 = new ArrayList();
        this.f171770s1 = new s2(options, this);
        this.f171771t1 = new b2(this);
        this.f171772u1 = new w1(this);
        this.f171773v1 = new c2(this);
        this.f171774w1 = new d2(this);
        this.f171775x1 = new t1(this);
        this.f171777z1 = true;
        this.A1 = new i2(this, viewWV);
        this.B1 = new a2(this);
        this.C1 = new h2(this);
        this.D1 = new y1(this);
        this.E1 = new u1(this);
        this.F1 = new e2(this);
        this.G1 = new v1(this);
        this.I1 = new x1(this, viewWV);
        this.J1 = new z1(this);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c3(MMWebView viewWV, w5 webviewReportMgr, yb0.g2 options) {
        this(viewWV, webviewReportMgr, options, null, null, 16, null);
        kotlin.jvm.internal.o.g(viewWV, "viewWV");
        kotlin.jvm.internal.o.g(webviewReportMgr, "webviewReportMgr");
        kotlin.jvm.internal.o.g(options, "options");
    }
}
