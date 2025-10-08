package com.tencent.mm.plugin.webview.ui.tools;

import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.os.SystemClock;
import android.util.ArrayMap;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.webview.WebViewTransHelper;
import com.tencent.mm.protocal.JsapiPermissionWrapper;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.MMWebView;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class ed {

    /* renamed from: s */
    public static final Map f174065s = new HashMap();

    /* renamed from: d */
    public MMWebView f174069d;

    /* renamed from: e */
    public WebViewUI f174070e;

    /* renamed from: f */
    public l3 f174071f;

    /* renamed from: g */
    public WebViewTransHelper f174072g;

    /* renamed from: h */
    public String f174073h;

    /* renamed from: j */
    public IListener f174075j;

    /* renamed from: a */
    public boolean f174066a = false;

    /* renamed from: b */
    public boolean f174067b = false;

    /* renamed from: c */
    public float f174068c = 0.0f;

    /* renamed from: i */
    public final com.tencent.mm.sdk.platformtools.q3 f174074i = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());

    /* renamed from: k */
    public sj1.q f174076k = null;

    /* renamed from: l */
    public View f174077l = null;

    /* renamed from: m */
    public View f174078m = null;

    /* renamed from: n */
    public boolean f174079n = true;

    /* renamed from: o */
    public View f174080o = null;

    /* renamed from: p */
    public boolean f174081p = false;

    /* renamed from: q */
    public long f174082q = SystemClock.elapsedRealtime();

    /* renamed from: r */
    public int f174083r = -1;

    public ed(WebViewUI webViewUI) {
        this.f174075j = null;
        this.f174070e = webViewUI;
        this.f174071f = new l3(webViewUI);
        if (this.f174075j == null && k()) {
            WebViewUIStyleHelper$BizFinderLineStatusChangedEventListenerImpl webViewUIStyleHelper$BizFinderLineStatusChangedEventListenerImpl = new WebViewUIStyleHelper$BizFinderLineStatusChangedEventListenerImpl(this);
            this.f174075j = webViewUIStyleHelper$BizFinderLineStatusChangedEventListenerImpl;
            webViewUIStyleHelper$BizFinderLineStatusChangedEventListenerImpl.alive();
        }
    }

    public static void a(ed edVar, WebViewUI webViewUI, MotionEvent motionEvent, String str) {
        MMWebView mMWebView;
        edVar.getClass();
        if (webViewUI == null || webViewUI.f173806x0 == null || (mMWebView = webViewUI.f173760g) == null) {
            return;
        }
        int[] iArr = new int[2];
        mMWebView.getLocationOnScreen(iArr);
        int rawX = ((int) motionEvent.getRawX()) - iArr[0];
        int rawY = ((int) motionEvent.getRawY()) - iArr[1];
        float mMDensity = mMWebView.getMMDensity();
        if (mMDensity != 0.0f) {
            gj4.m mVar = webViewUI.f173806x0;
            float f16 = rawX / mMDensity;
            float f17 = rawY / mMDensity;
            if (!mVar.f247431i) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "sendFakeImmersiveUIStyleTopInsetChanged fail, not ready", null);
                return;
            }
            HashMap map = new HashMap();
            map.put("x", String.valueOf(f16));
            map.put("y", String.valueOf(f17));
            map.put("action", str);
            mVar.f247423a.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + gj4.x2.c("onActionBarClickEventInImmersiveMode", map, mVar.f247439q, mVar.f247440r) + ")", null);
        }
    }

    public static void p(View view, com.tencent.mm.ui.y9 y9Var) {
        View viewJ = y9Var.F.j();
        if (viewJ instanceof LinearLayout) {
            ((LinearLayout) viewJ).addView(view);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -1;
            layoutParams.weight = 1.0f;
            view.setLayoutParams(layoutParams);
            return;
        }
        if (viewJ instanceof RelativeLayout) {
            ((RelativeLayout) viewJ).addView(view);
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) view.getLayoutParams();
            layoutParams2.width = -1;
            layoutParams2.height = -1;
            view.setLayoutParams(layoutParams2);
        }
    }

    public final void b(String str, JSONObject jSONObject, JsapiPermissionWrapper jsapiPermissionWrapper) {
        MMWebView mMWebView;
        View view;
        int color;
        if (this.f174070e == null) {
            return;
        }
        boolean z16 = true;
        if (!str.equals(j61.b1.NAME) || !jsapiPermissionWrapper.f(182)) {
            if (str.equals("setBounceBackground") && jsapiPermissionWrapper.f(218)) {
                l3 l3Var = this.f174071f;
                if (l3Var.f175574a == null || jSONObject == null) {
                    return;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebPrefetcherUIStyleHelper", "setBounceBackground data: %s", jSONObject);
                String strE = com.tencent.mm.pluginsdk.ui.tools.z8.e(jSONObject.optString("wxbackgroundColor", ""));
                if (strE == null || strE.length() == 0) {
                    strE = jSONObject.optString("backgroundColor", "");
                }
                try {
                    WebViewUI webViewUI = l3Var.f175574a;
                    kotlin.jvm.internal.o.d(webViewUI);
                    int iC = z0.c(strE, webViewUI.getResources().getColor(R.color.aak));
                    WebViewUI webViewUI2 = l3Var.f175574a;
                    if (webViewUI2 != null && (view = webViewUI2.P2.f175593m) != null) {
                        view.setBackgroundColor(iC);
                    }
                    WebViewUI webViewUI3 = l3Var.f175574a;
                    if (webViewUI3 != null && (mMWebView = webViewUI3.f173760g) != null) {
                        mMWebView.setBackgroundColor(iC);
                    }
                    l3Var.f175575b = true;
                    return;
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WebPrefetcherUIStyleHelper", e16, "setBounceBackground exception", new Object[0]);
                    return;
                }
            }
            return;
        }
        if (this.f174070e.f173779o2.f176616c) {
            return;
        }
        this.f174067b = true;
        this.f174066a = true;
        l3 l3Var2 = this.f174071f;
        if (l3Var2.f175574a == null || jSONObject == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebPrefetcherUIStyleHelper", j61.b1.NAME, null);
        boolean zB = kotlin.jvm.internal.o.b("1", jSONObject.optString("actionCode", ""));
        Bundle bundle = new Bundle();
        if (zB) {
            bundle.putBoolean("set_navigation_bar_color_reset", true);
        } else {
            try {
                String strE2 = com.tencent.mm.pluginsdk.ui.tools.z8.e(jSONObject.optString("wxcolor", ""));
                if (com.tencent.mm.sdk.platformtools.x8.K0(strE2)) {
                    strE2 = jSONObject.optString("color", "");
                }
                color = Color.parseColor(strE2) | (-16777216);
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WebPrefetcherUIStyleHelper", e17, "", new Object[0]);
                bundle.putBoolean("set_navigation_bar_color_reset", true);
                color = -1;
            }
            int i16 = 255;
            try {
                String strOptString = jSONObject.optString("alpha", "");
                if (!(strOptString == null || wk5.n0.K(strOptString))) {
                    int iK = (int) (com.tencent.mm.sdk.platformtools.x8.K(strOptString, 1.0f) * 255);
                    if (iK >= 0 && iK <= 255) {
                        i16 = iK;
                    }
                    String strOptString2 = jSONObject.optString("titleAlphaAdjustment", "");
                    if (strOptString2 != null && !wk5.n0.K(strOptString2)) {
                        z16 = false;
                    }
                    if (!z16) {
                        bundle.putBoolean("set_navigation_bar_color_titleAlphaAdjustment", com.tencent.mm.sdk.platformtools.x8.y(strOptString2, false));
                    }
                }
            } catch (Exception e18) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebPrefetcherUIStyleHelper", e18.getMessage(), null);
            }
            bundle.putInt("set_navigation_bar_color_color", color);
            bundle.putInt("set_navigation_bar_color_alpha", i16);
        }
        WebViewUI webViewUI4 = l3Var2.f175574a;
        if (webViewUI4 != null) {
            webViewUI4.F7(bundle);
        }
    }

    public cd c(String str) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return null;
        }
        Bundle bundle = (Bundle) ((HashMap) f174065s).get(f(str));
        if (bundle == null) {
            return null;
        }
        String string = bundle.getString("key_brand_name");
        String string2 = bundle.getString("key_brand_user_name");
        String string3 = bundle.getString("key_bag_icon");
        String string4 = bundle.getString("key_title");
        String string5 = bundle.getString("key_cover");
        boolean z16 = bundle.getBoolean("key_show_menu_onfo", false);
        int i16 = bundle.getInt("key_item_show_type", -1);
        boolean z17 = bundle.getBoolean("key_disable_menu_header", false);
        String string6 = bundle.getString("key_mp_vid", "");
        boolean z18 = bundle.getBoolean("key_disable_can_read_articel", false);
        boolean z19 = bundle.getBoolean("key_send_article_reading_btn_clicked", false);
        String string7 = bundle.getString("key_biz_id", "");
        long j16 = bundle.getLong("key_idx", -1L);
        long j17 = bundle.getLong("key_mid", -1L);
        cd cdVar = new cd();
        cdVar.f174003c = string3;
        cdVar.f174002b = string;
        cdVar.f174001a = string2;
        cdVar.f174006f = z16;
        cdVar.f174004d = string4;
        if (!com.tencent.mm.sdk.platformtools.x8.K0(string5)) {
            string3 = string5;
        }
        cdVar.f174005e = string3;
        cdVar.f174007g = i16;
        cdVar.f174008h = z17;
        cdVar.f174009i = string6;
        cdVar.f174011k = z18;
        cdVar.f174012l = z19;
        cdVar.f174010j = str;
        cdVar.f174013m = string7;
        cdVar.f174015o = j16;
        cdVar.f174014n = j17;
        return cdVar;
    }

    public int d() {
        if (this.f174070e == null) {
            return 0;
        }
        return j() ? this.f174070e.getResources().getColor(R.color.aam) : this.f174070e.getResources().getColor(R.color.aae);
    }

    public final String e(String str) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return "";
        }
        try {
            Uri uri = Uri.parse(str);
            int iO = com.tencent.mm.sdk.platformtools.x8.O(uri.getQueryParameter("idx"), 0);
            long jU = com.tencent.mm.sdk.platformtools.x8.U(uri.getQueryParameter("mid"), 0L);
            this.f174083r = com.tencent.mm.sdk.platformtools.x8.O(uri.getQueryParameter(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE), 0);
            return jU + "#" + iO;
        } catch (Exception unused) {
            return "";
        }
    }

    public final String f(String str) {
        if (str == null || rg0.j1.s(sj1.u.class) == null || !((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).n(str)) {
            return str;
        }
        ((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).getClass();
        return com.tencent.mm.plugin.brandservice.ui.timeline.preload.d.n(str);
    }

    public void g() {
        WebViewUI webViewUI = this.f174070e;
        if (webViewUI == null) {
            return;
        }
        webViewUI.getController().E0(0);
        o();
        View view = this.f174077l;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/WebViewUIStyleHelper", "hideTopBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/webview/ui/tools/WebViewUIStyleHelper", "hideTopBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        sj1.q qVar = this.f174076k;
        if (qVar != null) {
            ((com.tencent.mm.pluginsdk.model.f) qVar).b();
        }
    }

    public void h() {
        boolean z16;
        WebViewUI webViewUI = this.f174070e;
        if (webViewUI == null) {
            return;
        }
        if (webViewUI == null || webViewUI.V6() || this.f174067b) {
            z16 = true;
        } else {
            Intent intent = this.f174070e.getIntent();
            if (intent != null) {
                if (intent.getBooleanExtra("disable_light_actionbar_style", false)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUIStyleHelper", "checkDisableLightActionbarStyle, KDisableLightActionbarStyle is true", null);
                } else {
                    String stringExtra = intent.getStringExtra("status_bar_style");
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra) && stringExtra.equals("black")) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUIStyleHelper", "checkDisableLightActionbarStyle, customized by KStatusBarStyle", null);
                    } else if (intent.getIntExtra("customize_status_bar_color", 0) != 0) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUIStyleHelper", "checkDisableLightActionbarStyle, customized by KCustomizeStatusBarColor", null);
                    } else if (intent.getBooleanExtra("open_custom_style_url", false)) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUIStyleHelper", "checkDisableLightActionbarStyle, customized by KOpenCustomStyleUrl", null);
                    } else if (intent.getBooleanExtra("show_full_screen", false)) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUIStyleHelper", "checkDisableLightActionbarStyle, webview is fullscreen", null);
                    }
                }
                z16 = true;
            }
            z16 = false;
        }
        if (z16) {
            this.f174066a = true;
        } else {
            this.f174066a = false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUIStyleHelper", "initNewWebViewUIStyleParams, webViewUI#%s, disableLightActionbarStyle:%b", this.f174070e, Boolean.valueOf(this.f174066a));
    }

    public final boolean i(Bundle bundle) {
        if (bundle == null || !bundle.getBoolean("key_show_live_top_bar", true)) {
            return false;
        }
        String string = bundle.getString("key_url");
        if (com.tencent.mm.sdk.platformtools.x8.K0(string) || rg0.j1.s(sj1.u.class) == null || !((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).n(string) || !k()) {
            return false;
        }
        String string2 = bundle.getString("key_brand_user_name");
        ((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).getClass();
        return com.tencent.mm.pluginsdk.model.z.f179182a.m(string2);
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean j() {
        /*
            r8 = this;
            com.tencent.mm.plugin.webview.ui.tools.WebViewUI r0 = r8.f174070e
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            java.lang.String r0 = r8.f174073h
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            if (r2 == 0) goto L14
            com.tencent.mm.plugin.webview.ui.tools.WebViewUI r0 = r8.f174070e
            java.lang.String r0 = r0.t7()
        L14:
            java.lang.Boolean r2 = vk4.p0.f384081d
            if (r2 == 0) goto L28
            java.lang.String r2 = vk4.p0.f384080c
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.D0(r0, r2)
            if (r2 == 0) goto L28
            java.lang.Boolean r0 = vk4.p0.f384081d
            boolean r0 = r0.booleanValue()
            goto Lcb
        L28:
            vk4.p0.f384080c = r0
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "^(http|https)://"
            r2.<init>(r3)
            r4 = 2131769704(0x7f103968, float:1.917069E38)
            java.lang.String r5 = com.tencent.mm.sdk.platformtools.w9.a(r4)
            r2.append(r5)
            java.lang.String r5 = "/(s|mp/author|mp/appmsg/show)"
            r2.append(r5)
            java.lang.String r2 = r2.toString()
            r5 = 2
            java.util.regex.Pattern r2 = java.util.regex.Pattern.compile(r2, r5)
            java.util.regex.Matcher r2 = r2.matcher(r0)
            boolean r2 = r2.find()
            r6 = 1
            if (r2 == 0) goto L55
            goto Lc0
        L55:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r7 = "^(http|https)://(sh.|hk.|sz.)?"
            r2.<init>(r7)
            r7 = 2131769706(0x7f10396a, float:1.9170694E38)
            java.lang.String r7 = com.tencent.mm.sdk.platformtools.w9.a(r7)
            r2.append(r7)
            java.lang.String r7 = "/connect/(confirm|oauth2/(authorize|explorer_authorize))"
            r2.append(r7)
            java.lang.String r2 = r2.toString()
            java.util.regex.Pattern r2 = java.util.regex.Pattern.compile(r2, r5)
            java.util.regex.Matcher r2 = r2.matcher(r0)
            boolean r2 = r2.find()
            if (r2 == 0) goto L7e
            goto Lc0
        L7e:
            java.util.regex.Pattern r2 = vk4.p0.f384079b
            if (r2 != 0) goto Lb2
            qy1.d r2 = qy1.d.g()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>(r3)
            java.lang.String r3 = com.tencent.mm.sdk.platformtools.w9.a(r4)
            r5.append(r3)
            java.lang.String r3 = "/mp/(readtemplate\\?t=scanlogin/index_tmpl|scanlogin\\?action=index|relatedarticle\\?action=page|aboutbiz|infringement|qa)"
            r5.append(r3)
            java.lang.String r3 = r5.toString()
            java.lang.String r4 = "clicfg_webview_mp_host_list"
            java.lang.String r2 = r2.j(r4, r3, r6, r6)
            java.lang.Object[] r3 = new java.lang.Object[]{r2}
            java.lang.String r4 = "MicroMsg.WebViewUIUtil"
            java.lang.String r5 = "mpHosts=:%s"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r5, r3)
            java.util.regex.Pattern r2 = java.util.regex.Pattern.compile(r2)
            vk4.p0.f384079b = r2
        Lb2:
            java.util.regex.Pattern r2 = vk4.p0.f384079b
            if (r2 == 0) goto Lc1
            java.util.regex.Matcher r0 = r2.matcher(r0)
            boolean r0 = r0.find()
            if (r0 == 0) goto Lc1
        Lc0:
            r1 = r6
        Lc1:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            vk4.p0.f384081d = r0
            boolean r0 = r0.booleanValue()
        Lcb:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.ed.j():boolean");
    }

    public boolean k() {
        if (rg0.j1.s(sj1.u.class) != null) {
            ((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).getClass();
            if (((Boolean) ((oh5.n) com.tencent.mm.pluginsdk.model.z.f179193l).getValue()).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public void l() {
        WebViewUI webViewUI = this.f174070e;
        if (webViewUI != null) {
            q3 q3Var = webViewUI.f173779o2;
            i3 i3Var = q3Var.f176615b;
            if (!(i3Var.f174776a || i3Var.f174778c) && !q3Var.f176616c) {
                this.f174070e.setActionbarColor(d());
            }
        }
        WebViewUI webViewUI2 = this.f174070e;
        if (webViewUI2 != null) {
            View viewFindViewById = webViewUI2.findViewById(R.id.pim);
            if (viewFindViewById != null) {
                i3 i3Var2 = this.f174070e.f173779o2.f176615b;
                if (!(i3Var2.f174776a || i3Var2.f174778c) && !this.f174071f.f175575b) {
                    viewFindViewById.setBackgroundColor(d());
                }
            }
            int color = this.f174070e.getResources().getColor(R.color.aan);
            View viewFindViewById2 = this.f174070e.findViewById(R.id.pip);
            if (viewFindViewById2 != null && (viewFindViewById2 instanceof TextView)) {
                ((TextView) viewFindViewById2).setTextColor(color);
            }
        }
        m();
    }

    public void m() {
        if (this.f174070e == null) {
            return;
        }
        WebViewTransHelper webViewTransHelper = this.f174072g;
        if ((webViewTransHelper.f171712e == null || webViewTransHelper.c().f382869o.getValue() == null || webViewTransHelper.c().f382869o.getValue() == vi4.q0.f382892d) ? false : true) {
            this.f174070e.hideActionbarLine();
            return;
        }
        if (!j()) {
            this.f174070e.showActionbarLine();
            return;
        }
        MMWebView mMWebView = this.f174069d;
        if (mMWebView == null || mMWebView.getWebScrollY() <= 0) {
            this.f174070e.hideActionbarLine();
        } else {
            this.f174070e.showActionbarLine();
        }
    }

    public void n() {
        Bundle bundle = (Bundle) ((HashMap) f174065s).get(f(this.f174073h));
        if (bundle == null || this.f174070e == null) {
            g();
        } else if (bundle.getBoolean("key_current_info_show") || i(bundle)) {
            q();
        } else {
            g();
        }
    }

    public final void o() {
        TextView mMSubTitle = this.f174070e.getMMSubTitle();
        String string = (mMSubTitle == null || mMSubTitle.getText() == null) ? null : mMSubTitle.getText().toString();
        if (com.tencent.mm.sdk.platformtools.x8.K0(string)) {
            return;
        }
        this.f174070e.getController().B0(string);
    }

    public void q() {
        WebViewUI webViewUI;
        int i16;
        String str;
        Bundle bundle = (Bundle) ((HashMap) f174065s).get(f(this.f174073h));
        if (bundle == null || (webViewUI = this.f174070e) == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebViewUIStyleHelper", "showTopBar not ready %s", this.f174073h);
            return;
        }
        if (webViewUI.f173754e) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUIStyleHelper", "fixedTitle not show topbar", null);
            return;
        }
        if (!this.f174079n) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUIStyleHelper", "showTopBar canShowShowTopBarLayout false and not show", null);
            return;
        }
        if (this.f174081p) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUIStyleHelper", "trans help button shown, do not show topbar", null);
            return;
        }
        View view = this.f174080o;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/WebViewUIStyleHelper", "showTopBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/webview/ui/tools/WebViewUIStyleHelper", "showTopBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.f174070e.getController().E0(8);
        this.f174070e.getController().M.setVisibility(8);
        if (this.f174077l == null) {
            View viewInflate = this.f174070e.getLayoutInflater().inflate(R.layout.d_4, (ViewGroup) null);
            this.f174077l = viewInflate;
            this.f174078m = viewInflate.findViewById(R.id.m3c);
            p(this.f174077l, this.f174070e.getController());
        }
        TextView textView = (TextView) this.f174077l.findViewById(R.id.kbq);
        View viewFindViewById = this.f174077l.findViewById(R.id.pix);
        View viewFindViewById2 = this.f174077l.findViewById(R.id.piw);
        View viewFindViewById3 = this.f174077l.findViewById(R.id.piy);
        View viewFindViewById4 = this.f174077l.findViewById(R.id.ifp);
        String string = bundle.getString("key_brand_name");
        String string2 = bundle.getString("key_brand_user_name");
        String strH = rg0.j1.s(sj1.u.class) != null ? ((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).h(string2) : "";
        boolean z16 = !com.tencent.mm.sdk.platformtools.x8.K0(strH) && i(bundle);
        boolean z17 = bundle.getBoolean("key_current_info_show");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUIStyleHelper", "showTopBar userName:%s, nickName:%s, isLiveNow:%b, show %b", string2, string, Boolean.valueOf(z16), Boolean.valueOf(z17));
        if (com.tencent.mm.sdk.platformtools.x8.K0(string) || com.tencent.mm.sdk.platformtools.x8.K0(string2)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebViewUIStyleHelper", "showTopBar invalid param, userName %s, nickName %s", string2, string);
            return;
        }
        this.f174070e.setMMTitle("");
        View view2 = this.f174077l;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/webview/ui/tools/WebViewUIStyleHelper", "showTopBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/webview/ui/tools/WebViewUIStyleHelper", "showTopBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        int i17 = z16 ? 0 : 8;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(Integer.valueOf(i17));
        Collections.reverse(arrayList3);
        String str2 = strH;
        ie0.a.d(viewFindViewById4, arrayList3.toArray(), "com/tencent/mm/plugin/webview/ui/tools/WebViewUIStyleHelper", "showTopBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById4.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/webview/ui/tools/WebViewUIStyleHelper", "showTopBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        int i18 = z16 ? 8 : 4;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(Integer.valueOf(i18));
        Collections.reverse(arrayList4);
        ie0.a.d(viewFindViewById3, arrayList4.toArray(), "com/tencent/mm/plugin/webview/ui/tools/WebViewUIStyleHelper", "showTopBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById3.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/webview/ui/tools/WebViewUIStyleHelper", "showTopBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        int iB = is4.a.b(this.f174070e, 4);
        int intExtra = this.f174070e.getIntent().getIntExtra(com.tencent.mm.ui.x2.f199137f, 0);
        if (!z16 || z17) {
            i16 = 1;
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            WebViewUI webViewUI2 = this.f174070e;
            float textSize = textView.getTextSize();
            ((w90.e) xVar).getClass();
            textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(webViewUI2, string, textSize));
            viewFindViewById2.setBackgroundResource(R.color.a9e);
            textView.setTextSize(1, 17.0f);
            oj.o0(textView.getPaint(), 0.8f);
            int i19 = iB * 2;
            viewFindViewById2.setPadding(i19, 0, i19, 0);
            int iB2 = is4.a.b(this.f174070e, 10);
            yi1.e eVar = yi1.e.f437041a;
            View view3 = this.f174078m;
            int i26 = iB2 * 2;
            if (view3 != null) {
                ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
                layoutParams.width = iB2;
                layoutParams.height = i26;
                view3.setLayoutParams(layoutParams);
            }
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Wc(viewFindViewById);
        } else {
            textView.setText(this.f174070e.getString(R.string.aku));
            viewFindViewById2.setBackgroundResource(R.drawable.baz);
            i16 = 1;
            textView.setTextSize(1, 13.0f);
            oj.q0(textView.getPaint());
            int i27 = iB * 3;
            viewFindViewById2.setPadding(i27, 0, i27, 0);
            int i28 = iB * 2;
            yi1.e eVar2 = yi1.e.f437041a;
            View view4 = this.f174078m;
            int i29 = i28 * 2;
            if (view4 != null) {
                ViewGroup.LayoutParams layoutParams2 = view4.getLayoutParams();
                layoutParams2.width = i28;
                layoutParams2.height = i29;
                view4.setLayoutParams(layoutParams2);
            }
        }
        String string3 = bundle.getString("key_url");
        if (z16) {
            str = string2;
            int i36 = ((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).i(str);
            String strE = e(string3);
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            Object[] objArr = new Object[8];
            objArr[0] = Integer.valueOf(i16);
            objArr[i16] = str;
            objArr[2] = Integer.valueOf(this.f174083r);
            objArr[3] = Integer.valueOf(intExtra);
            objArr[4] = str2;
            objArr[5] = Integer.valueOf(i36);
            objArr[6] = Integer.valueOf(z17 ? 3 : 2);
            objArr[7] = strE;
            g0Var.c(23044, objArr);
        } else {
            str = string2;
        }
        if (z16 && !z17) {
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(viewFindViewById, "living_label_webview_title");
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(viewFindViewById, 40, 26236);
            ArrayMap arrayMap = new ArrayMap();
            arrayMap.put("live_id", "");
            arrayMap.put("finder_username", "");
            arrayMap.put("feed_id", "");
            arrayMap.put("comment_scene", "");
            arrayMap.put("wx_username", str);
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Xd(viewFindViewById, arrayMap);
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).da(viewFindViewById, new zc(this, str2));
        }
        viewFindViewById.setOnClickListener(new bd(this, z16, str, intExtra, str2, z17, string3));
        com.tencent.mm.ui.tools.l6.a(viewFindViewById);
    }

    public final void r(String str) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUIStyleHelper", "startCheck fail bizUserName is null", null);
            return;
        }
        if (this.f174076k == null) {
            ((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).getClass();
            this.f174076k = new com.tencent.mm.pluginsdk.model.f(9);
        }
        ((com.tencent.mm.pluginsdk.model.f) this.f174076k).a(str);
    }

    public final void s(float f16) {
        if (this.f174068c != f16) {
            this.f174068c = f16;
            gj4.m mVar = this.f174070e.f173806x0;
            if (!mVar.f247431i) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "sendFakeImmersiveUIStyleTopInsetChanged fail, not ready", null);
                return;
            }
            HashMap map = new HashMap();
            map.put("top", String.valueOf(f16));
            mVar.f247423a.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + gj4.x2.c("fakeImmersiveUIStyleTopInsetChanged", map, mVar.f247439q, mVar.f247440r) + ")", null);
        }
    }
}
