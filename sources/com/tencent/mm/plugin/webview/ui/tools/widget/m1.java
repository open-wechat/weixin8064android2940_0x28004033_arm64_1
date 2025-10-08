package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.webkit.URLUtil;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.HalfScreenWebViewCloseEvent;
import com.tencent.mm.plugin.webview.ui.tools.WebViewKeyboardLinearLayout;
import com.tencent.mm.pluginsdk.ui.tools.z8;
import com.tencent.mm.repairer.config.webview.RepairerConfigThirdPartyDisclaimer;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.udr.api.WxUdrResource;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.pg;
import com.tencent.mm.ui.qg;
import com.tencent.mm.ui.widget.MMWebView;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.ui.x9;
import com.tencent.mm.vfs.z7;
import com.tencent.mm.view.RelativeLayoutEx;
import com.tencent.xweb.WebView;
import dl.fh;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class m1 extends r05.d implements p1, x9, q1 {
    public View A;
    public WeImageView B;
    public View C;
    public PullDownWebViewLayout D;
    public WeImageView E;
    public final oh5.g F;
    public final float G;
    public boolean H;
    public Integer I;

    /* renamed from: J */
    public final y1 f177233J;
    public final String K;
    public JSONObject L;
    public final Set M;
    public final IListener N;
    public final ArrayList P;

    /* renamed from: r */
    public final Context f177234r;

    /* renamed from: s */
    public final n1 f177235s;

    /* renamed from: t */
    public final String f177236t;

    /* renamed from: u */
    public View f177237u;

    /* renamed from: v */
    public View f177238v;

    /* renamed from: w */
    public WeImageView f177239w;

    /* renamed from: x */
    public View f177240x;

    /* renamed from: y */
    public TextView f177241y;

    /* renamed from: z */
    public LinearLayout f177242z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(Context activityContext, String url, MMWebView mMWebView, n1 option) {
        super(activityContext);
        kotlin.jvm.internal.o.g(activityContext, "activityContext");
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(option, "option");
        this.f177234r = activityContext;
        this.f177235s = option;
        this.f177236t = url;
        this.F = oh5.h.a(new c1(this));
        this.G = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 8);
        this.f177233J = ((xb0.a) ((yb0.n2) bv4.n0.c(yb0.n2.class))).aa((Activity) activityContext, url, mMWebView, new e0(option.f177254a, option.f177256c, option.f177257d, option.f177265l, null, option.f177266m, this, null, this, false, com.tencent.mm.plugin.appbrand.jsapi.appdownload.i0.CTRL_INDEX, null));
        this.K = "";
        this.M = new HashSet();
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.N = new IListener<HalfScreenWebViewCloseEvent>(b0Var) { // from class: com.tencent.mm.plugin.webview.ui.tools.widget.HalfScreenWebView$halfScreenWebViewCloseEventListener$1
            {
                this.__eventId = -1858943092;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                HalfScreenWebViewCloseEvent event = (HalfScreenWebViewCloseEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                StringBuilder sb6 = new StringBuilder("HalfScreenWebViewCloseEvent isShowing=");
                m1 m1Var = this.f176875d;
                sb6.append(m1Var.isShowing());
                sb6.append(", sameContext=");
                fh fhVar = event.f51776g;
                Context context = fhVar.f212800a;
                Context context2 = m1Var.f177234r;
                sb6.append(kotlin.jvm.internal.o.b(context2, context));
                sb6.append(", touchOuter true");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.HalfScreenWebView", sb6.toString(), null);
                if (!kotlin.jvm.internal.o.b(context2, fhVar.f212800a) || !m1Var.isShowing()) {
                    return false;
                }
                m1Var.cancel();
                return false;
            }
        };
        this.P = new ArrayList();
    }

    @Override // r05.d
    public void B() {
        super.B();
        this.N.dead();
        Context context = this.f177234r;
        if (context instanceof MMActivity) {
            ((MMActivity) context).removeOnConfigurationChangedListener(this);
        }
        PullDownWebViewLayout pullDownWebViewLayout = this.D;
        if (pullDownWebViewLayout != null) {
            pullDownWebViewLayout.removeAllViews();
        }
        ((n4) this.f177233J).r();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.HalfScreenWebView", "onDismiss url= " + this.f177236t + " cacheController=false", null);
    }

    public final void C() {
        View decorView;
        Window window = getWindow();
        if (window == null || (decorView = window.getDecorView()) == null) {
            return;
        }
        decorView.setMinimumWidth(qg.a(decorView.getContext()).f196354a);
        decorView.setPadding(getContext().getResources().getConfiguration().orientation == 2 ? nk.h(decorView.getContext()) : 0, 0, 0, 0);
    }

    public final int D() {
        Context context;
        int i16;
        if (this.H) {
            context = getContext();
            i16 = R.color.ab4;
        } else {
            context = getContext();
            i16 = R.color.aaw;
        }
        return is4.a.d(context, i16);
    }

    public final MMWebView E() {
        return ((n4) this.f177233J).f();
    }

    public final boolean F() {
        JSONObject jSONObject;
        if (qy1.d.g().c(new RepairerConfigThirdPartyDisclaimer()) != 1 || (jSONObject = this.L) == null) {
            return false;
        }
        return jSONObject != null ? jSONObject.optBoolean("EnableWebHostShow", false) : false;
    }

    public void G(int i16) {
        int iD;
        View view = this.C;
        if (view != null) {
            view.setBackgroundColor(i16);
        }
        View view2 = this.f177237u;
        if (view2 != null) {
            view2.setOutlineProvider(new l1(this, this.G));
        }
        if (view2 != null) {
            view2.setClipToOutline(true);
        }
        n1 n1Var = this.f177235s;
        if (n1Var.f177273t == 1) {
            View view3 = this.A;
            if (view3 != null) {
                view3.setBackgroundResource(R.drawable.bat);
            }
            iD = is4.a.d(getContext(), R.color.BW_100_Alpha_0_9);
        } else {
            ViewGroup.LayoutParams layoutParams = null;
            if (Color.red(i16) > 200 && Color.blue(i16) > 200 && Color.green(i16) > 200) {
                if (n1Var.f177273t == 2) {
                    View view4 = this.A;
                    if (view4 != null) {
                        view4.setBackgroundResource(R.color.a9e);
                    }
                    WeImageView weImageView = this.B;
                    if (weImageView != null) {
                        ViewGroup.LayoutParams layoutParams2 = weImageView.getLayoutParams();
                        if (layoutParams2 != null) {
                            layoutParams2.height = is4.a.f(getContext(), R.dimen.cz);
                            layoutParams2.width = is4.a.f(getContext(), R.dimen.c9);
                            layoutParams = layoutParams2;
                        }
                        weImageView.setLayoutParams(layoutParams);
                    }
                } else if (n1Var.f177258e) {
                    View view5 = this.A;
                    if (view5 != null) {
                        view5.setBackgroundResource(R.drawable.bau);
                    }
                } else {
                    View view6 = this.A;
                    if (view6 != null) {
                        view6.setBackgroundResource(R.drawable.bas);
                    }
                }
                iD = is4.a.d(getContext(), R.color.UN_BW_0_Alpha_0_9);
            } else {
                if (n1Var.f177273t == 2) {
                    View view7 = this.A;
                    if (view7 != null) {
                        view7.setBackgroundResource(R.color.a9e);
                    }
                    WeImageView weImageView2 = this.B;
                    if (weImageView2 != null) {
                        ViewGroup.LayoutParams layoutParams3 = weImageView2.getLayoutParams();
                        if (layoutParams3 != null) {
                            layoutParams3.height = is4.a.f(getContext(), R.dimen.cz);
                            layoutParams3.width = is4.a.f(getContext(), R.dimen.c9);
                            layoutParams = layoutParams3;
                        }
                        weImageView2.setLayoutParams(layoutParams);
                    }
                } else if (n1Var.f177258e) {
                    View view8 = this.A;
                    if (view8 != null) {
                        view8.setBackgroundResource(R.drawable.bat);
                    }
                } else {
                    View view9 = this.A;
                    if (view9 != null) {
                        view9.setBackgroundResource(R.drawable.bar);
                    }
                }
                iD = is4.a.d(getContext(), R.color.BW_100_Alpha_0_9);
            }
        }
        WeImageView weImageView3 = this.B;
        if (weImageView3 != null) {
            weImageView3.setIconColor(iD);
        }
        WeImageView weImageView4 = this.E;
        if (weImageView4 != null) {
            weImageView4.setIconColor(iD);
        }
        WeImageView weImageView5 = this.f177239w;
        if (weImageView5 != null) {
            weImageView5.setIconColor(iD);
        }
        TextView textView = this.f177241y;
        if (textView != null) {
            if (F()) {
                iD = -1;
            }
            textView.setTextColor(iD);
        }
    }

    public void H(n callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        n4 n4Var = (n4) this.f177233J;
        n4Var.getClass();
        n4Var.f177295v = callback;
    }

    public final void N(WebView webView) {
        if (this.f177235s.f177259f == 0) {
            boolean z16 = false;
            if (webView != null && webView.canGoBack()) {
                z16 = true;
            }
            if (z16) {
                WeImageView weImageView = this.B;
                if (weImageView == null) {
                    return;
                }
                weImageView.setRotation(180.0f);
                return;
            }
            WeImageView weImageView2 = this.B;
            if (weImageView2 == null) {
                return;
            }
            weImageView2.setRotation(90.0f);
        }
    }

    public final void O(WxUdrResource wxUdrResource) {
        if (wxUdrResource == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(com.tencent.mm.vfs.w6.N(new com.tencent.mm.vfs.r6(z7.a(wxUdrResource.getPath())).o()));
            this.L = jSONObject;
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("WeiXinHostList");
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                for (int i16 = 0; i16 < length; i16++) {
                    String strOptString = jSONArrayOptJSONArray.optString(i16);
                    if (strOptString != null) {
                        ((HashSet) this.M).add(strOptString);
                    }
                }
            }
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.HalfScreenWebView", "read file error", e16);
        } catch (JSONException e17) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.HalfScreenWebView", "read file error", e17);
        }
    }

    public final void P() {
        pg pgVarA = qg.a(getContext());
        int i16 = pgVarA.f196354a;
        int i17 = pgVarA.f196355b;
        if (i16 <= i17) {
            i17 = i16;
        }
        View view = this.f177237u;
        ViewGroup.LayoutParams layoutParams = view != null ? view.getLayoutParams() : null;
        n1 n1Var = this.f177235s;
        float f16 = n1Var.f177255b;
        if (f16 > 0.0f) {
            if (layoutParams != null) {
                layoutParams.width = (int) (i16 * f16);
            }
        } else if (layoutParams != null) {
            layoutParams.width = i17;
        }
        View view2 = this.f177237u;
        if (view2 != null) {
            view2.setLayoutParams(layoutParams);
        }
        if (n1Var.f177271r == 1) {
            View view3 = this.f177237u;
            ViewGroup.LayoutParams layoutParams2 = view3 != null ? view3.getLayoutParams() : null;
            RelativeLayout.LayoutParams layoutParams3 = layoutParams2 instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams2 : null;
            if (layoutParams3 != null) {
                layoutParams3.removeRule(14);
                layoutParams3.addRule(11);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.HalfScreenWebView", "updateView set contentLayout align parent right!", null);
            }
        }
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.p1
    public void d(Bundle bundle) {
        int i16;
        int iD;
        if (bundle == null) {
            return;
        }
        if (bundle.getBoolean("set_navigation_bar_color_reset", false)) {
            iD = D();
            i16 = 255;
        } else {
            int i17 = bundle.getInt("set_navigation_bar_color_color");
            i16 = bundle.getInt("set_navigation_bar_color_alpha");
            iD = i17;
        }
        G((iD & 16777215) | (i16 << 24));
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        Iterator it = this.P.iterator();
        while (it.hasNext()) {
            ((a1) it.next()).a(false);
        }
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.p1
    public void e(int i16) {
        View view = this.f177237u;
        if (view != null) {
            view.setBackgroundColor(i16);
        }
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.p1
    public void g(WebView webView, String str, boolean z16) {
        N(webView);
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.p1
    public void h() {
        PullDownWebViewLayout pullDownWebViewLayout;
        WebViewKeyboardLinearLayout webViewKeyboardLinearLayout = ((n4) this.f177233J).f177285i;
        ViewParent parent = webViewKeyboardLinearLayout != null ? webViewKeyboardLinearLayout.getParent() : null;
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        if (this.I != null) {
            MMWebView mMWebViewE = E();
            Integer num = this.I;
            kotlin.jvm.internal.o.d(num);
            mMWebViewE.setBackgroundColor(num.intValue());
            if (!this.H) {
                Integer num2 = this.I;
                kotlin.jvm.internal.o.d(num2);
                G(num2.intValue());
            }
        } else {
            E().setBackgroundColor(is4.a.d(getContext(), R.color.aaw));
        }
        PullDownWebViewLayout pullDownWebViewLayout2 = this.D;
        if (pullDownWebViewLayout2 != null) {
            pullDownWebViewLayout2.addView(webViewKeyboardLinearLayout, new RelativeLayout.LayoutParams(-1, -1));
        }
        N(E());
        n1 n1Var = this.f177235s;
        boolean z16 = false;
        if (n1Var.f177274u) {
            if ((n1Var.f177271r == 1) && n1Var.f177262i == 1) {
                z16 = true;
            }
        }
        int i16 = (int) (qg.a(getContext()).f196355b * n1Var.f177254a * 0.3f);
        oh5.g gVar = this.F;
        r05.j.a((r05.j) ((oh5.n) gVar).getValue(), this.f177240x, this.f341333g, i16, 0.0f, !z16, null, 40, null);
        r05.j.a((r05.j) ((oh5.n) gVar).getValue(), this.f177238v, this.f341333g, i16, 0.5f, false, null, 48, null);
        r05.j.a((r05.j) ((oh5.n) gVar).getValue(), this.C, this.f341333g, i16, 0.0f, false, this.H ? E() : null, 24, null);
        com.tencent.mm.plugin.webview.core.u3 u3Var = com.tencent.mm.plugin.webview.core.u3.f171966a;
        if (((Boolean) ((oh5.n) com.tencent.mm.plugin.webview.core.u3.f171973h).getValue()).booleanValue() && (pullDownWebViewLayout = this.D) != null) {
            WeakReference weakReference = new WeakReference(this);
            MMWebView mMWebViewE2 = E();
            View view = this.f341333g;
            if (view != null) {
                pullDownWebViewLayout.f176907n = view;
                pullDownWebViewLayout.f176909p = new r05.j(weakReference);
                pullDownWebViewLayout.f176910q = i16;
                pullDownWebViewLayout.f176908o = mMWebViewE2;
                pullDownWebViewLayout.f176911r = true;
            }
        }
        PullDownWebViewLayout pullDownWebViewLayout3 = this.D;
        if (pullDownWebViewLayout3 != null) {
            pullDownWebViewLayout3.setSupportHorizontalDrag(z16);
        }
        View view2 = this.f341333g;
        RelativeLayoutEx relativeLayoutEx = view2 instanceof RelativeLayoutEx ? (RelativeLayoutEx) view2 : null;
        if (relativeLayoutEx == null) {
            return;
        }
        relativeLayoutEx.setTranslationCallback(new h1(z16, this));
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.p1
    public boolean j() {
        return this.H;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.p1
    public void k(WebView webView, String str) {
        TextView textView;
        String str2;
        int i16;
        if (!this.f177235s.f177268o) {
            TextView textView2 = this.f177241y;
            if (textView2 == null) {
                return;
            }
            textView2.setText("");
            return;
        }
        com.tencent.mm.plugin.webview.core.q0 q0Var = ((n4) this.f177233J).G;
        String string = null;
        String str3 = q0Var != null ? q0Var.f171928y : null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.HalfScreenWebView", "onReceivedTitle# title = " + str + " loadUrl=" + str3, null);
        boolean z16 = true;
        boolean z17 = false;
        if (!F()) {
            if (x8.K0(str)) {
                TextView textView3 = this.f177241y;
                if (textView3 == null) {
                    return;
                }
                textView3.setText("");
                return;
            }
            if (str3 == null) {
                str3 = "";
            }
            kotlin.jvm.internal.o.d(str);
            if (wk5.i0.l(str3, str, false)) {
                TextView textView4 = this.f177241y;
                if (textView4 == null) {
                    return;
                }
                textView4.setText("");
                return;
            }
            com.tencent.mm.sdk.platformtools.m6 m6Var = z8.f181549a;
            if (x8.K0(str) || (!URLUtil.isHttpsUrl(str) && !URLUtil.isHttpUrl(str))) {
                z16 = false;
            }
            if (z16 || wk5.i0.w(str, "about:blank", false) || (textView = this.f177241y) == null) {
                return;
            }
            textView.setText(str);
            return;
        }
        String str4 = this.f177236t;
        String host = Uri.parse(str4).getHost();
        if (host != null && ((HashSet) this.M).contains(host)) {
            z17 = true;
        }
        if (z17) {
            str2 = "";
            i16 = 1;
        } else {
            JSONObject jSONObject = this.L;
            JSONObject jSONObjectOptJSONObject = jSONObject != null ? jSONObject.optJSONObject("TencentHostList") : null;
            String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString(host, "") : "";
            if (x8.K0(strOptString)) {
                string = host == null ? "" : host;
                i16 = 3;
            } else {
                string = getContext().getString(R.string.n3d, strOptString);
                i16 = 2;
            }
            str2 = !x8.K0(string) ? string : this.K;
        }
        TextView textView5 = this.f177241y;
        if (textView5 != null) {
            textView5.setText(str2);
        }
        HashMap map = new HashMap();
        map.put("webview_display_type", 1);
        if (string == null) {
            string = "";
        }
        map.put("webview_statement", string);
        map.put("webview_url_type", Integer.valueOf(i16));
        map.put("webview_url_domain", host != null ? host : "");
        map.put("webview_url", str4);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).lc("chat_webview_display_statement", map, 32337);
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.p1
    public void l(Bundle bundle) {
        TextView textView;
        if (bundle == null || !this.f177235s.f177268o || (textView = this.f177241y) == null) {
            return;
        }
        String string = bundle.getString("set_page_title_text");
        if (string != null) {
            textView.setText(string);
        }
        float f16 = bundle.getFloat("set_page_title_alpha", 1.0f);
        textView.setTextColor(com.tencent.mm.plugin.webview.ui.tools.z0.c(bundle.getString("set_page_title_color"), textView.getCurrentTextColor()));
        double d16 = f16;
        boolean z16 = false;
        if (0.0d <= d16 && d16 <= 1.0d) {
            z16 = true;
        }
        if (z16) {
            textView.setAlpha(f16);
        }
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.p1
    public void o(WebView webView, String str) {
    }

    @Override // com.tencent.mm.ui.x9
    public void onConfigurationChanged(Configuration configuration) {
        ViewTreeObserver viewTreeObserver;
        View view = this.f341333g;
        if (view != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
            viewTreeObserver.addOnGlobalLayoutListener(new j1(this, configuration));
        }
        C();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z16) {
        com.tencent.mm.plugin.webview.core.q0 q0Var;
        gj4.m mVarG0;
        super.onWindowFocusChanged(z16);
        y1 y1Var = this.f177233J;
        if (y1Var != null) {
            n4 n4Var = (n4) y1Var;
            com.tencent.mm.plugin.webview.core.q0 q0Var2 = n4Var.G;
            if ((q0Var2 != null ? q0Var2.g0() : null) == null || (q0Var = n4Var.G) == null || (mVarG0 = q0Var.g0()) == null) {
                return;
            }
            mVarG0.t0(z16, true);
        }
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.p1
    public void p(WebView webView, String str) {
        N(webView);
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.p1
    public void q(WebView webView, String str) {
        if (webView != null) {
            webView.getUrl();
        }
        n4 n4Var = (n4) this.f177233J;
        com.tencent.mm.plugin.webview.core.q0 q0Var = n4Var.G;
        if (q0Var != null) {
            q0Var.a0();
        }
        com.tencent.mm.plugin.webview.core.q0 q0Var2 = n4Var.G;
        String strA0 = q0Var2 != null ? q0Var2.a0() : null;
        if (strA0 == null || strA0.length() == 0) {
            return;
        }
        String url = webView != null ? webView.getUrl() : null;
        com.tencent.mm.plugin.webview.core.q0 q0Var3 = n4Var.G;
        if (x8.D0(url, q0Var3 != null ? q0Var3.a0() : null)) {
            return;
        }
        G(D());
        e(is4.a.d(getContext(), R.color.aaw));
    }

    @Override // android.app.Dialog
    public void setOnShowListener(DialogInterface.OnShowListener onShowListener) {
        super.setOnShowListener(onShowListener);
    }

    @Override // r05.d, android.app.Dialog
    public void show() {
        super.show();
        Iterator it = this.P.iterator();
        while (it.hasNext()) {
            ((a1) it.next()).a(true);
        }
    }

    @Override // androidx.appcompat.app.i0
    public void t() {
        if (!this.f177235s.f177264k) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.HalfScreenWebView", "onOuterViewClick closeWhenClickEmptyArea is false", null);
            return;
        }
        this.N.dead();
        HalfScreenWebViewCloseEvent halfScreenWebViewCloseEvent = new HalfScreenWebViewCloseEvent();
        halfScreenWebViewCloseEvent.f51776g.f212800a = this.f177234r;
        if (halfScreenWebViewCloseEvent.e()) {
            com.tencent.mm.sdk.platformtools.x3.i(new ue.d(new k1(this)), 200L);
        } else {
            cancel();
        }
    }

    @Override // r05.d
    public int x() {
        n1 n1Var = this.f177235s;
        if (!(n1Var.f177254a == 1.0f)) {
            return (int) ((qg.a(getContext()).f196355b - nk.c(getContext())) * (1 - n1Var.f177254a));
        }
        if (getContext().getResources().getConfiguration().orientation == 2) {
            return 0;
        }
        return nk.h(getContext());
    }

    @Override // r05.d
    public View y() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.d9u, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return viewInflate;
    }

    /* JADX WARN: Removed duplicated region for block: B:362:0x0170  */
    @Override // r05.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void z() {
        /*
            Method dump skipped, instructions count: 1273
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.widget.m1.z():void");
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public /* synthetic */ m1(android.content.Context r27, java.lang.String r28, com.tencent.mm.ui.widget.MMWebView r29, com.tencent.mm.plugin.webview.ui.tools.widget.n1 r30, int r31, kotlin.jvm.internal.i r32) {
        /*
            r26 = this;
            r0 = r31 & 4
            if (r0 == 0) goto L6
            r0 = 0
            goto L8
        L6:
            r0 = r29
        L8:
            r1 = r31 & 8
            if (r1 == 0) goto L3b
            com.tencent.mm.plugin.webview.ui.tools.widget.n1 r1 = new com.tencent.mm.plugin.webview.ui.tools.widget.n1
            r2 = r1
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 2097151(0x1fffff, float:2.938734E-39)
            r25 = 0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            r2 = r26
            r3 = r27
            r4 = r28
            goto L43
        L3b:
            r2 = r26
            r3 = r27
            r4 = r28
            r1 = r30
        L43:
            r2.<init>(r3, r4, r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.widget.m1.<init>(android.content.Context, java.lang.String, com.tencent.mm.ui.widget.MMWebView, com.tencent.mm.plugin.webview.ui.tools.widget.n1, int, kotlin.jvm.internal.i):void");
    }
}
