package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.app.Activity;
import android.content.Intent;
import android.content.MutableContextWrapper;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.mm.plugin.webview.stub.WebViewStubService;
import com.tencent.mm.pluginsdk.ui.tools.z8;
import com.tencent.mm.protocal.GeneralControlWrapper;
import com.tencent.mm.protocal.JsapiPermissionWrapper;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.MMWebView;
import com.tencent.xweb.WebView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import tq4.rf;

/* loaded from: classes6.dex */
public class t3 extends com.tencent.xweb.h1 {

    /* renamed from: a */
    public final MutableContextWrapper f177368a;

    /* renamed from: b */
    public final MMWebView f177369b;

    /* renamed from: c */
    public final com.tencent.mm.sdk.platformtools.q3 f177370c;

    /* renamed from: d */
    public com.tencent.mm.plugin.webview.stub.v0 f177371d;

    /* renamed from: e */
    public final com.tencent.mm.plugin.webview.permission.v f177372e;

    /* renamed from: h */
    public final Bundle f177375h;

    /* renamed from: i */
    public final boolean f177376i;

    /* renamed from: n */
    public final com.tencent.mm.plugin.webview.model.o4 f177381n;

    /* renamed from: w */
    public String f177390w;

    /* renamed from: x */
    public Map f177391x;

    /* renamed from: f */
    public gj4.v2 f177373f = null;

    /* renamed from: g */
    public gj4.m f177374g = null;

    /* renamed from: j */
    public String f177377j = "";

    /* renamed from: k */
    public final Map f177378k = new HashMap();

    /* renamed from: l */
    public final q3 f177379l = new q3(this);

    /* renamed from: m */
    public p3 f177380m = new p3(null);

    /* renamed from: o */
    public String f177382o = null;

    /* renamed from: p */
    public String f177383p = null;

    /* renamed from: q */
    public String f177384q = null;

    /* renamed from: r */
    public final List f177385r = new ArrayList();

    /* renamed from: s */
    public final Map f177386s = new HashMap();

    /* renamed from: t */
    public final Map f177387t = new ConcurrentHashMap();

    /* renamed from: u */
    public boolean f177388u = false;

    /* renamed from: v */
    public boolean f177389v = false;

    /* renamed from: y */
    public boolean f177392y = true;

    /* renamed from: z */
    public final Runnable f177393z = new s2(this);
    public r3 A = new r3(this);
    public w3 B = new o3(this);

    public t3(MMWebView mMWebView, boolean z16, Bundle bundle) {
        this.f177376i = false;
        Activity activityA = mt4.a.a(mMWebView.getContext());
        if (mMWebView.getContext() instanceof MutableContextWrapper) {
            this.f177368a = (MutableContextWrapper) mMWebView.getContext();
        } else {
            MutableContextWrapper mutableContextWrapper = new MutableContextWrapper(mMWebView.getContext());
            this.f177368a = mutableContextWrapper;
            if (activityA != null) {
                mutableContextWrapper.setBaseContext(activityA);
            }
        }
        this.f177369b = mMWebView;
        this.f177370c = new com.tencent.mm.sdk.platformtools.q3();
        com.tencent.mm.plugin.webview.permission.v vVar = new com.tencent.mm.plugin.webview.permission.v(new q2(this));
        this.f177372e = vVar;
        vVar.h((JsapiPermissionWrapper) (activityA == null ? null : activityA.getIntent().getParcelableExtra("hardcode_jspermission")), (GeneralControlWrapper) (activityA != null ? activityA.getIntent().getParcelableExtra("hardcode_general_ctrl") : null));
        this.f177376i = z16;
        this.f177375h = bundle;
        com.tencent.mm.plugin.webview.model.o4 o4Var = new com.tencent.mm.plugin.webview.model.o4(this.f177368a);
        this.f177381n = o4Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMWebViewClient", "MMWebViewClient init, webview: %d, resourceInterrupter: %d", Integer.valueOf(mMWebView.hashCode()), Integer.valueOf(o4Var.hashCode()));
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean D(com.tencent.mm.plugin.webview.ui.tools.widget.t3 r9, int r10, int r11, int r12, java.lang.String r13, android.os.Bundle r14) {
        /*
            com.tencent.mm.ui.widget.MMWebView r13 = r9.f177369b
            boolean r0 = r13.f197979x
            r1 = 1
            r2 = 0
            java.lang.String r3 = "MicroMsg.MMWebViewClient"
            if (r0 != 0) goto Lee
            com.tencent.mm.plugin.webview.permission.v r0 = r9.f177372e
            if (r0 != 0) goto L10
            goto Lee
        L10:
            java.lang.String r4 = "scene_end_listener_hash_code"
            int r4 = r14.getInt(r4)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r4)
            int r6 = r13.hashCode()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            java.lang.Object[] r5 = new java.lang.Object[]{r5, r6}
            java.lang.String r6 = "get hash code = %d, self hash code = %d"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r6, r5)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "edw onSceneEnd, type = "
            r5.<init>(r6)
            r5.append(r10)
            java.lang.String r6 = ", errCode = "
            r5.append(r6)
            r5.append(r12)
            java.lang.String r6 = ", errType = "
            r5.append(r6)
            r5.append(r11)
            java.lang.String r5 = r5.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r3, r5, r2)
            int r5 = r13.hashCode()
            if (r4 == r5) goto L5a
            java.lang.String r9 = "hash code not equal"
            com.tencent.mm.sdk.platformtools.m2.e(r3, r9, r2)
            goto Lf4
        L5a:
            r4 = 233(0xe9, float:3.27E-43)
            if (r10 == r4) goto L60
            goto Lf4
        L60:
            com.tencent.mm.plugin.webview.ui.tools.widget.q3 r10 = r9.f177379l
            int r5 = r10.f177340a
            int r5 = r5 + (-1)
            r10.f177340a = r5
            if (r5 > 0) goto L6f
            com.tencent.mm.plugin.webview.ui.tools.widget.t3 r10 = r10.f177341b
            r10.X(r4)
        L6f:
            com.tencent.mm.protocal.JsapiPermissionWrapper r10 = new com.tencent.mm.protocal.JsapiPermissionWrapper
            java.lang.String r4 = "geta8key_result_jsapi_perm_control_bytes"
            byte[] r4 = r14.getByteArray(r4)
            r10.<init>(r4)
            com.tencent.mm.protocal.GeneralControlWrapper r4 = new com.tencent.mm.protocal.GeneralControlWrapper
            java.lang.String r5 = "geta8key_result_general_ctrl_b1"
            int r5 = r14.getInt(r5)
            r4.<init>(r5)
            java.lang.String r5 = "geta8key_result_reason"
            int r5 = r14.getInt(r5)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "edw geta8key onSceneEnd, req reason = "
            r6.<init>(r7)
            r6.append(r5)
            java.lang.String r6 = r6.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r3, r6, r2)
            java.lang.String r2 = "geta8key_result_full_url"
            r3 = -2005(0xfffffffffffff82b, float:NaN)
            r6 = 4
            java.lang.String r7 = "geta8key_result_req_url"
            if (r5 == 0) goto Ld7
            if (r5 == r1) goto Lae
            r8 = 2
            if (r5 == r8) goto Ld7
            r8 = 5
            if (r5 == r8) goto Lae
            goto Lf4
        Lae:
            if (r11 != 0) goto Lc1
            if (r12 != 0) goto Lc1
            java.lang.String r11 = r14.getString(r7)
            r0.g(r11, r10, r4)
            java.util.Map r9 = r9.f177378k
            java.util.HashMap r9 = (java.util.HashMap) r9
            r9.remove(r11)
            goto Lf4
        Lc1:
            if (r11 != r6) goto Lf4
            if (r12 != r3) goto Lf4
            r13.stopLoading()
            java.lang.String r11 = r14.getString(r2)
            java.lang.String r12 = r14.getString(r7)
            r9.b0(r12, r11, r10, r4)
            r9.W(r14)
            goto Lf4
        Ld7:
            if (r11 != 0) goto Ldb
            if (r12 == 0) goto Ldf
        Ldb:
            if (r11 != r6) goto Lf4
            if (r12 != r3) goto Lf4
        Ldf:
            java.lang.String r11 = r14.getString(r2)
            java.lang.String r12 = r14.getString(r7)
            r9.b0(r12, r11, r10, r4)
            r9.W(r14)
            goto Lf4
        Lee:
            java.lang.String r9 = "onSceneEnd, isFinishing, do nothing"
            com.tencent.mm.sdk.platformtools.m2.s(r3, r9, r2)
        Lf4:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.widget.t3.D(com.tencent.mm.plugin.webview.ui.tools.widget.t3, int, int, int, java.lang.String, android.os.Bundle):boolean");
    }

    @Override // com.tencent.xweb.h1
    public final boolean C(WebView webView, String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMWebViewClient", "edw opt, shouldOverride url = " + str, null);
        if (this.f177371d == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMWebViewClient", "Service not ready yet, make sure url loading happens after service connected", null);
            return true;
        }
        if (!com.tencent.mm.plugin.webview.model.n3.a(str)) {
            com.tencent.mm.sdk.platformtools.m2.f("MicroMsg.MMWebViewClient", "shouldOverrideUrlLoading, URL load failed, url = " + str, null);
            U(str);
            return true;
        }
        if (str.equals(this.f177384q)) {
            this.f177384q = "";
            return true;
        }
        hx.g1 g1Var = (hx.g1) bv4.n0.c(hx.g1.class);
        String strG = G();
        ((gx.c) g1Var).getClass();
        if (com.tencent.mm.plugin.downloader.model.o.a(str, strG, webView)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMWebViewClient", "use the downloader to download", null);
            return true;
        }
        boolean zJ = J(str);
        if (!zJ && str.startsWith("weixin://")) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMWebViewClient", "shouldOverrideUrlLoading, can not deal with this weixin scheme, stop directly, url = %s", str);
            return true;
        }
        if (zJ) {
            return true;
        }
        int iA = this.f177380m.a(str, this.f177392y);
        if ((iA != 0 && iA != 2) || this.f177376i) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMWebViewClient", "edw shouldOverride, should not continue, reason = " + iA, null);
        boolean z16 = iA == 2 || !(str.equals(this.f177377j) || this.f177372e.f(str));
        boolean zL = L(str);
        MMWebView mMWebView = this.f177369b;
        if (zL) {
            mMWebView.stopLoading();
            mMWebView.post(new r2(this, str));
        } else if (z16) {
            mMWebView.stopLoading();
        }
        if (z16) {
            Y(str, true);
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMWebViewClient", "shouldOverride, not trigger getA8key, nowURL[%s] newURL[%s] lastGetA8KeyUrl[%s] reason[%d]", webView.getUrl(), str, this.f177377j, Integer.valueOf(iA));
        return false;
    }

    public void E() {
        this.f177370c.removeCallbacks(this.f177393z);
        try {
            this.f177371d.Q4(this.f177369b.hashCode());
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MMWebViewClient", e16, "", new Object[0]);
        }
        r3 r3Var = this.A;
        if (r3Var != null) {
            try {
                this.f177368a.unbindService(r3Var);
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMWebViewClient", e17.getMessage(), null);
            }
        }
        gj4.m mVar = this.f177374g;
        if (mVar != null) {
            mVar.m();
        }
        gj4.v2 v2Var = this.f177373f;
        if (v2Var != null) {
            v2Var.f247535a = null;
            v2Var.f247536b = null;
            v2Var.f247537c = null;
        }
        X(233);
        this.B = null;
        O();
    }

    public final String F() {
        if (!x8.K0(this.f177383p)) {
            return this.f177383p;
        }
        com.tencent.mm.sdk.platformtools.q3 q3Var = this.f177370c;
        if (q3Var == null) {
            return null;
        }
        if (Thread.currentThread().getId() != q3Var.getLooper().getThread().getId()) {
            return (String) new u2(this, 500L, "").a(q3Var);
        }
        MMWebView mMWebView = this.f177369b;
        return mMWebView == null ? "" : mMWebView.getUrl();
    }

    public String G() {
        return "";
    }

    public w3 H() {
        return null;
    }

    public boolean I(String str) {
        return false;
    }

    public boolean J(String str) {
        Iterator it = ((ArrayList) this.f177385r).iterator();
        while (it.hasNext()) {
            kj4.a aVar = (kj4.a) it.next();
            if (aVar.a(str)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMWebViewClient", "url handled, ret = " + aVar.e(str) + ", url = " + str, null);
                return true;
            }
        }
        return I(str);
    }

    public void K() {
        com.tencent.mm.plugin.webview.permission.v vVar = this.f177372e;
        MMWebView mMWebView = this.f177369b;
        gj4.m mVar = new gj4.m(mMWebView, vVar, mMWebView.hashCode());
        this.f177374g = mVar;
        mVar.f247435m = this.f177371d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMWebViewClient", "initJsApi\uff0c webview: %d, jsapi: %d", Integer.valueOf(mMWebView.hashCode()), Integer.valueOf(this.f177374g.hashCode()));
        gj4.m mVar2 = this.f177374g;
        mVar2.f247429g = null;
        mMWebView.addJavascriptInterface(mVar2, "__wx");
        if (this.f177374g.x() != null) {
            mMWebView.addJavascriptInterface(this.f177374g.x(), "__wxtag");
        }
        ((ArrayList) this.f177385r).add(this.f177374g);
        int iO = 0;
        gj4.v2 v2Var = new gj4.v2(mMWebView, this.f177374g, new t2(this), false);
        this.f177373f = v2Var;
        S(v2Var);
        try {
            iO = x8.O(this.f177371d.Ma("WebviewDisableDigestVerify"), 0);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMWebViewClient", "getting js digest verification config fails, ex = " + e16.getMessage(), null);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMWebViewClient", "js digest verification config = %d", Integer.valueOf(iO));
        if (iO == 0 && this.f177368a.getSharedPreferences("com.tencent.mm_webview_x5_preferences", 4).getBoolean("wvsha1", true)) {
            this.f177374g.w0(true);
        }
    }

    public boolean L(String str) {
        return false;
    }

    public void M() {
        if (TextUtils.isEmpty(this.f177382o)) {
            return;
        }
        if (ue.a0.d(this.f177382o, "weixin://")) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMWebViewClient", "loadInitialUrl can not deal with this weixin scheme, stop directly, url = %s", this.f177382o);
            return;
        }
        if (J(this.f177382o)) {
            return;
        }
        Uri uri = Uri.parse(this.f177382o);
        if (uri.getScheme() == null) {
            String str = this.f177382o + "http://";
            this.f177382o = str;
            uri = Uri.parse(str);
        }
        boolean zStartsWith = uri.getScheme().startsWith("http");
        MMWebView mMWebView = this.f177369b;
        if (!zStartsWith) {
            if (com.tencent.mm.plugin.webview.model.n3.a(this.f177382o)) {
                mMWebView.loadUrl(this.f177382o);
                return;
            } else {
                U(this.f177382o);
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMWebViewClient", "uri scheme not startwith http, scheme = " + uri.getScheme(), null);
        String str2 = this.f177382o;
        this.f177380m = new p3(str2);
        if (this.f177376i || this.f177372e.e(str2)) {
            mMWebView.loadUrl(this.f177382o);
        } else {
            Y(this.f177382o, false);
        }
    }

    public void N(String str) {
        HashMap map = new HashMap(2);
        map.put("Pragma", "no-cache");
        map.put("Cache-Control", "no-cache");
        this.f177369b.loadUrl(str, map);
    }

    public void O() {
    }

    public void P(WebView webView, String str) {
    }

    public void Q(WebView webView, String str, Bitmap bitmap) {
    }

    public void R(gj4.m mVar) {
    }

    public void S(gj4.v2 v2Var) {
    }

    public void T(com.tencent.mm.plugin.webview.stub.v0 v0Var, com.tencent.mm.plugin.webview.permission.v vVar) {
    }

    public void U(String str) {
    }

    public final boolean V(String str, String str2) {
        if (!x8.K0(str) && !x8.K0(str2)) {
            Pattern pattern = vi4.a.f382815a;
            if (pattern.matcher(str).matches() && pattern.matcher(str2).matches()) {
                String strReplaceFirst = str.replaceFirst("http://", "").replaceFirst("https://", "");
                int iIndexOf = strReplaceFirst.indexOf(35);
                if (iIndexOf > 0) {
                    strReplaceFirst = strReplaceFirst.substring(0, iIndexOf);
                }
                if (str2.replaceFirst("http://", "").replaceFirst("https://", "").startsWith(strReplaceFirst) && this.f177371d != null && L(str)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:182:0x0184  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean W(android.os.Bundle r14) {
        /*
            Method dump skipped, instructions count: 463
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.widget.t3.W(android.os.Bundle):boolean");
    }

    public final void X(int i16) {
        MMWebView mMWebView = this.f177369b;
        try {
            if (this.f177371d != null) {
                Bundle bundle = new Bundle();
                bundle.putInt("scene_end_type", i16);
                bundle.putInt("scene_end_listener_hash_code", mMWebView.hashCode());
                this.f177371d.Qe(6, bundle, mMWebView.hashCode());
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMWebViewClient", "removeSceneEnd, ex = " + e16.getMessage(), null);
        }
    }

    public void Y(String str, boolean z16) {
        Z(str, z16, 0);
    }

    public final void Z(String str, boolean z16, int i16) {
        MMWebView mMWebView = this.f177369b;
        if (mMWebView.f197979x) {
            return;
        }
        com.tencent.mm.plugin.webview.permission.v vVar = this.f177372e;
        if (vVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMWebViewClient", "startGetA8Key fail, after onDestroy", null);
            return;
        }
        if (this.f177376i) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMWebViewClient", "edw startGetA8Key, nevergeta8key", null);
            vVar.g(str, null, null);
            return;
        }
        Integer numValueOf = Integer.valueOf(this.f177380m.a(str, this.f177392y));
        com.tencent.mm.plugin.webview.stub.v0 v0Var = this.f177371d;
        Map map = this.f177378k;
        boolean zV3 = false;
        boolean z17 = v0Var != null && numValueOf.equals(((HashMap) map).get(str));
        if ((vVar.e(str) || z17) && !z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMWebViewClient", "edw startGetA8Key no need, wvPerm already has value, url = " + str, null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMWebViewClient", "edw startGetA8Key, url = " + str + ", scene = " + i16 + ", username = , reason = " + numValueOf + ", force = " + z16, null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMWebViewClient", "edw startGetA8Key, begin, set a default permission", null);
        ((HashMap) map).put(str, numValueOf);
        vVar.g(str, null, null);
        this.f177389v = true;
        q3 q3Var = this.f177379l;
        if (q3Var.f177340a == 0) {
            t3 t3Var = q3Var.f177341b;
            MMWebView mMWebView2 = t3Var.f177369b;
            try {
                Bundle bundle = new Bundle();
                bundle.putInt("scene_end_type", 233);
                bundle.putInt("scene_end_listener_hash_code", mMWebView2.hashCode());
                t3Var.f177371d.Qe(5, bundle, mMWebView2.hashCode());
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMWebViewClient", "addSceneEnd, ex = " + e16.getMessage(), null);
            }
        }
        q3Var.f177340a++;
        Bundle bundle2 = new Bundle();
        bundle2.putString("geta8key_data_req_url", str);
        bundle2.putString("geta8key_data_username", "");
        bundle2.putInt("geta8key_data_scene", i16);
        bundle2.putInt("geta8key_data_reason", numValueOf.intValue());
        bundle2.putInt("geta8key_data_flag", 0);
        bundle2.putString("geta8key_data_net_type", z8.j());
        bundle2.putInt("geta8key_session_id", rf.a());
        bundle2.putInt("webview_binder_id", mMWebView.hashCode());
        bundle2.putString("geta8key_outer_url", "");
        this.f177377j = str;
        this.f177392y = false;
        try {
            zV3 = this.f177371d.V3(233, bundle2);
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMWebViewClient", "startGetA8Key, ex = " + e17.getMessage(), null);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMWebViewClient", "startGetA8Key, doScene ret = " + zV3, null);
    }

    public boolean a0(String str) {
        if (this.f177371d != null) {
            return false;
        }
        this.f177382o = str;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMWebViewClient", "tryBindService", null);
        MutableContextWrapper mutableContextWrapper = this.f177368a;
        mutableContextWrapper.bindService(new Intent(mutableContextWrapper, (Class<?>) WebViewStubService.class), this.A, 1);
        return true;
    }

    public final void b0(String str, String str2, JsapiPermissionWrapper jsapiPermissionWrapper, GeneralControlWrapper generalControlWrapper) {
        boolean zK0 = x8.K0(str2);
        Map map = this.f177378k;
        com.tencent.mm.plugin.webview.permission.v vVar = this.f177372e;
        if (!zK0) {
            vVar.g(str2, jsapiPermissionWrapper, generalControlWrapper);
            ((HashMap) map).remove(str2);
            this.f177389v = false;
            this.f177390w = str2;
        }
        if (V(str, str2)) {
            vVar.g(str, jsapiPermissionWrapper, generalControlWrapper);
            ((HashMap) map).remove(str);
        } else {
            if (this.f177371d == null || x8.K0(str) || !L(str2)) {
                return;
            }
            vVar.g(str, jsapiPermissionWrapper, generalControlWrapper);
            ((HashMap) map).remove(str);
        }
    }

    @Override // com.tencent.xweb.h1
    public final void l(WebView webView, String str, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMWebViewClient", "doUpdateVisitedHistory, url = %s, isReload = %b", str, Boolean.valueOf(z16));
        String url = webView.getUrl();
        if (this.f177376i) {
            Y(url, false);
        }
        com.tencent.mm.plugin.webview.permission.v vVar = this.f177372e;
        if (vVar == null || vVar.e(url)) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMWebViewClient", "doUpdateVisitedHistory start geta8key, url = %s", url);
        Y(url, false);
    }

    @Override // com.tencent.xweb.h1
    public void m(WebView webView, String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMWebViewClient", "edw onLoadResource opt, url = " + str, null);
    }

    @Override // com.tencent.xweb.h1
    public final void o(WebView webView, String str) {
        Activity activityA;
        if (this.f177371d != null) {
            boolean z16 = true;
            if (webView != null && ((activityA = mt4.a.a(webView.getContext())) == null || !activityA.isFinishing())) {
                z16 = false;
            }
            if (z16) {
                return;
            }
            if (!com.tencent.mm.plugin.webview.model.n3.a(str)) {
                com.tencent.mm.sdk.platformtools.m2.f("MicroMsg.MMWebViewClient", "onPageFinished, canLoadUrl fail, url = " + str, null);
                U(str);
                return;
            }
            this.f177384q = "";
            if (str.equals("file:///android_asset/jsapi/wxjs.js")) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMWebViewClient", "onPageFinished, js is finished loaded", null);
                P(webView, str);
            } else {
                this.f177370c.postDelayed(this.f177393z, 1000L);
                P(webView, str);
            }
        }
    }

    @Override // com.tencent.xweb.h1
    public final void p(WebView webView, String str, Bitmap bitmap) {
        if (this.f177371d == null || this.f177388u) {
            this.f177388u = false;
            return;
        }
        if (!com.tencent.mm.plugin.webview.model.n3.a(str)) {
            com.tencent.mm.sdk.platformtools.m2.f("MicroMsg.MMWebViewClient", "onPageStarted, canLoadUrl fail, url = " + str, null);
            U(str);
            return;
        }
        if (J(str)) {
            this.f177384q = str;
            return;
        }
        this.f177383p = str;
        gj4.m mVar = this.f177373f.f247536b;
        if (mVar != null) {
            mVar.z0(false);
        }
        if (L(str)) {
            this.f177369b.evaluateJavascript("javascript:(function(){ window.isWeixinCached=true; })()", null);
            gj4.m mVar2 = this.f177374g;
            if (mVar2 != null) {
                mVar2.I((String) ((HashMap) this.f177386s).get(str), (Map) ((ConcurrentHashMap) this.f177387t).get(str));
            }
        }
        Y(str, false);
        Q(webView, str, bitmap);
    }

    @Override // com.tencent.xweb.h1
    public void q(WebView webView, int i16, String str, String str2) {
    }

    @Override // com.tencent.xweb.h1
    public void s(WebView webView, com.tencent.xweb.u uVar, String str, String str2) {
        uVar.cancel();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.B(155L, 35L, 1L);
    }

    @Override // com.tencent.xweb.h1
    public void u(WebView webView, com.tencent.xweb.l0 l0Var, SslError sslError) {
        l0Var.cancel();
    }

    @Override // com.tencent.xweb.h1
    public com.tencent.xweb.y0 y(WebView webView, com.tencent.xweb.x0 x0Var) {
        if (x0Var == null || x0Var.getUrl() == null || x8.K0(x0Var.getUrl().toString())) {
            return super.y(webView, x0Var);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMWebViewClient", "shouldInterceptRequest, url = %s, method = %s, isForMainFrame = %b", x0Var.getUrl(), x0Var.getMethod(), Boolean.valueOf(x0Var.isForMainFrame()));
        return this.f177381n.a(null, x0Var, false, this.f177371d);
    }

    @Override // com.tencent.xweb.h1
    public com.tencent.xweb.y0 z(WebView webView, com.tencent.xweb.x0 x0Var, Bundle bundle) {
        if (x0Var == null || x0Var.getUrl() == null || x8.K0(x0Var.getUrl().toString())) {
            return null;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMWebViewClient", "shouldInterceptRequest, url = %s, method = %s, isForMainFrame = %b", x0Var.getUrl(), x0Var.getMethod(), Boolean.valueOf(x0Var.isForMainFrame()));
        try {
            int i16 = bundle.getInt("resourceType");
            if (i16 == 1 || i16 == 7) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMWebViewClient", "get resoutce type is iframe : %d, start geta8key", Integer.valueOf(i16));
                Z(x0Var.getUrl().toString(), false, 5);
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMWebViewClient", "get resource type failed Exception ; %s", e16.getMessage());
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMWebViewClient", "get resource type failed Throwable ; %s", th6.getMessage());
        }
        return this.f177381n.a(null, x0Var, true, this.f177371d);
    }
}
