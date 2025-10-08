package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.scanner.MultiCodeMaskView;
import com.tencent.mm.plugin.webview.ui.tools.WebViewKeyboardLinearLayout;
import com.tencent.mm.protocal.JsapiPermissionWrapper;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.MMWebView;
import com.tencent.mm.ui.widget.pulldown.NestedBounceView;
import com.tencent.xweb.WebView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public final class n4 implements y1, com.tencent.mm.plugin.webview.core.t0, o1 {
    public int A;
    public boolean B;
    public boolean C;
    public boolean D;
    public final l4 E;
    public wj4.g F;
    public com.tencent.mm.plugin.webview.core.q0 G;
    public final oh5.g H;
    public final j4 I;

    /* renamed from: J */
    public final oh5.g f177279J;
    public FrameLayout K;
    public ScrollView L;
    public View M;
    public final com.tencent.xweb.g1 N;

    /* renamed from: d */
    public final Activity f177280d;

    /* renamed from: e */
    public final MMWebView f177281e;

    /* renamed from: f */
    public final e0 f177282f;

    /* renamed from: g */
    public MMWebView f177283g;

    /* renamed from: h */
    public final String f177284h;

    /* renamed from: i */
    public WebViewKeyboardLinearLayout f177285i;

    /* renamed from: m */
    public NestedBounceView f177286m;

    /* renamed from: n */
    public ProgressBar f177287n;

    /* renamed from: o */
    public View f177288o;

    /* renamed from: p */
    public RelativeLayout f177289p;

    /* renamed from: q */
    public MultiCodeMaskView f177290q;

    /* renamed from: r */
    public boolean f177291r;

    /* renamed from: s */
    public final d0 f177292s;

    /* renamed from: t */
    public int f177293t;

    /* renamed from: u */
    public int f177294u;

    /* renamed from: v */
    public n f177295v;

    /* renamed from: w */
    public final Dialog f177296w;

    /* renamed from: x */
    public final p1 f177297x;

    /* renamed from: y */
    public long f177298y;

    /* renamed from: z */
    public final long f177299z;

    public n4(Activity context, String url, MMWebView mMWebView, e0 option) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(option, "option");
        this.f177280d = context;
        this.f177281e = mMWebView;
        this.f177282f = option;
        this.f177284h = url;
        this.f177292s = new d0();
        this.f177296w = option.f177025g;
        this.f177297x = option.f177027i;
        this.f177299z = System.currentTimeMillis();
        this.E = new l4(this);
        this.H = oh5.h.a(new k4(this));
        this.I = new j4(this);
        this.f177279J = oh5.h.a(new i4(url, this));
        this.N = new m4(this);
    }

    public final void a(int i16) {
        if (this.f177283g != null) {
            f().setPadding(f().getPaddingLeft(), f().getPaddingTop(), f().getPaddingRight(), i16);
            f().post(new x3(this));
        }
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.p1
    public void b(Bundle bundle) {
        p1 p1Var = this.f177297x;
        if (p1Var != null) {
            p1Var.b(bundle);
        }
    }

    public int c() {
        Activity activity = this.f177280d;
        return (activity.getWindow().getDecorView().getMeasuredHeight() - f().getMeasuredHeight()) - nk.c(activity);
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.p1
    public void d(Bundle bundle) {
        p1 p1Var = this.f177297x;
        if (p1Var != null) {
            p1Var.d(bundle);
        }
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.p1
    public void e(int i16) {
        p1 p1Var = this.f177297x;
        if (p1Var != null) {
            p1Var.e(i16);
        }
    }

    public final MMWebView f() {
        MMWebView mMWebView = this.f177283g;
        if (mMWebView != null) {
            return mMWebView;
        }
        kotlin.jvm.internal.o.o("webView");
        throw null;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.p1
    public void g(WebView webView, String str, boolean z16) {
        p1 p1Var = this.f177297x;
        if (p1Var != null) {
            p1Var.g(webView, str, z16);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:303:0x0325  */
    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.p1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h() {
        /*
            Method dump skipped, instructions count: 1102
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.widget.n4.h():void");
    }

    public final l6 i() {
        return (l6) ((oh5.n) this.f177279J).getValue();
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.p1
    public boolean j() {
        p1 p1Var = this.f177297x;
        if (p1Var != null) {
            return p1Var.j();
        }
        return false;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.p1
    public void k(WebView webView, String str) {
        p1 p1Var = this.f177297x;
        if (p1Var != null) {
            p1Var.k(webView, str);
        }
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.p1
    public void l(Bundle bundle) {
        p1 p1Var = this.f177297x;
        if (p1Var != null) {
            p1Var.l(bundle);
        }
    }

    public void m() {
        ProgressBar progressBar;
        ProgressBar progressBar2 = this.f177287n;
        boolean z16 = false;
        if (progressBar2 != null && progressBar2.getVisibility() == 0) {
            z16 = true;
        }
        if (!z16 || (progressBar = this.f177287n) == null) {
            return;
        }
        progressBar.setVisibility(8);
    }

    public void n(Runnable runnable) {
        this.f177298y = System.currentTimeMillis();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMWebViewWithController", "initContentView url= " + this.f177284h + ", reuseWebView=" + this.f177282f.f177021c + ", createUITimestampe: " + this.f177298y, null);
        if (WebView.J0()) {
            this.f177282f.f177021c = false;
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMWebViewWithController", "initContentView SysWebView can not reuseWebView", null);
        }
        WebViewKeyboardLinearLayout webViewKeyboardLinearLayout = (WebViewKeyboardLinearLayout) LayoutInflater.from(this.f177280d).inflate(R.layout.d_6, (ViewGroup) null, false);
        this.f177285i = webViewKeyboardLinearLayout;
        this.f177286m = webViewKeyboardLinearLayout != null ? (NestedBounceView) webViewKeyboardLinearLayout.findViewById(R.id.pj0) : null;
        WebViewKeyboardLinearLayout webViewKeyboardLinearLayout2 = this.f177285i;
        this.f177287n = webViewKeyboardLinearLayout2 != null ? (ProgressBar) webViewKeyboardLinearLayout2.findViewById(R.id.pj2) : null;
        WebViewKeyboardLinearLayout webViewKeyboardLinearLayout3 = this.f177285i;
        this.f177288o = webViewKeyboardLinearLayout3 != null ? webViewKeyboardLinearLayout3.findViewById(R.id.lr_) : null;
        WebViewKeyboardLinearLayout webViewKeyboardLinearLayout4 = this.f177285i;
        this.f177289p = webViewKeyboardLinearLayout4 != null ? (RelativeLayout) webViewKeyboardLinearLayout4.findViewById(R.id.lra) : null;
        WebViewKeyboardLinearLayout webViewKeyboardLinearLayout5 = this.f177285i;
        this.f177290q = webViewKeyboardLinearLayout5 != null ? (MultiCodeMaskView) webViewKeyboardLinearLayout5.findViewById(R.id.jun) : null;
        WebViewKeyboardLinearLayout webViewKeyboardLinearLayout6 = this.f177285i;
        TextView textView = webViewKeyboardLinearLayout6 != null ? (TextView) webViewKeyboardLinearLayout6.findViewById(R.id.pir) : null;
        oj.p0(textView != null ? textView.getPaint() : null);
        if (textView != null) {
            textView.setOnClickListener(new y3(this));
        }
        ((rd5.t0) rd5.t0.f344539d).B(new z3(this, runnable));
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0029  */
    @Override // com.tencent.mm.ui.tools.w3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void n2(int r3, boolean r4) {
        /*
            r2 = this;
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r0 = "onKeyboardHeightChanged, height:"
            r4.<init>(r0)
            r4.append(r3)
            java.lang.String r4 = r4.toString()
            r0 = 0
            java.lang.String r1 = "MicroMsg.MMWebViewWithController"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r4, r0)
            com.tencent.mm.plugin.webview.core.q0 r4 = r2.G
            if (r4 == 0) goto L29
            java.util.concurrent.ConcurrentSkipListSet r0 = r4.f171931z0
            int r4 = r4.f171913q0
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            boolean r4 = r0.contains(r4)
            r0 = 1
            if (r4 != r0) goto L29
            goto L2a
        L29:
            r0 = 0
        L2a:
            if (r0 == 0) goto L36
            if (r3 <= 0) goto L36
            com.tencent.mm.plugin.webview.ui.tools.widget.h4 r4 = new com.tencent.mm.plugin.webview.ui.tools.widget.h4
            r4.<init>(r2, r3)
            com.tencent.mm.sdk.platformtools.x3.h(r4)
        L36:
            r2.a(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.widget.n4.n2(int, boolean):void");
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.p1
    public void o(WebView webView, String str) {
        p1 p1Var = this.f177297x;
        if (p1Var != null) {
            p1Var.o(webView, str);
        }
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.p1
    public void p(WebView webView, String str) {
        m();
        p1 p1Var = this.f177297x;
        if (p1Var != null) {
            p1Var.p(webView, str);
        }
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.p1
    public void q(WebView webView, String str) {
        NestedBounceView nestedBounceView = this.f177286m;
        if (nestedBounceView != null) {
            nestedBounceView.setBounce(true);
        }
        d0 d0Var = this.f177292s;
        if (str == null) {
            d0Var.getClass();
        } else if (((SparseBooleanArray) d0Var.f176991g.get(str)) == null) {
            d0Var.f176991g.put(str, new SparseBooleanArray());
        }
        p1 p1Var = this.f177297x;
        if (p1Var != null) {
            p1Var.q(webView, str);
        }
    }

    public void r() {
        gj4.m mVarG0;
        com.tencent.mm.plugin.webview.core.q0 q0Var = this.G;
        e0 e0Var = this.f177282f;
        if (q0Var != null && (mVarG0 = q0Var.g0()) != null) {
            mVarG0.y("onDestroy", e0Var.f177020b);
        }
        m mVar = (m) ((oh5.n) this.H).getValue();
        mVar.c().N0(mVar);
        mVar.c().L0(mVar.f177229b);
        this.f177295v = null;
        ViewParent parent = f().getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        boolean z16 = e0Var.f177021c;
        d0 d0Var = this.f177292s;
        if (z16 && this.f177291r) {
            d0Var.g();
        } else {
            f().destroy();
            com.tencent.mm.plugin.webview.core.q0 q0Var2 = this.G;
            if (q0Var2 != null) {
                q0Var2.D0();
            }
            for (SparseBooleanArray sparseBooleanArray : d0Var.f176991g.values()) {
                if (sparseBooleanArray != null) {
                    sparseBooleanArray.clear();
                }
            }
            d0Var.f176991g.clear();
            d0Var.g();
        }
        f().setWebChromeClient(null);
        f().setWebViewCallbackClient(null);
        com.tencent.mm.plugin.webview.core.q0 q0Var3 = this.G;
        if (q0Var3 != null) {
            q0Var3.f171908o = null;
        }
        MultiCodeMaskView multiCodeMaskView = this.f177290q;
        if (multiCodeMaskView != null && multiCodeMaskView.getVisibility() == 0) {
            wj4.g gVar = this.F;
            multiCodeMaskView.d(gVar != null ? ((com.tencent.mm.plugin.webview.ui.tools.z4) gVar).f177523k.longValue() : 0L, false);
        }
        wj4.g gVar2 = this.F;
        if (gVar2 != null) {
            ((com.tencent.mm.plugin.webview.ui.tools.z4) gVar2).u();
        }
        com.tencent.mm.plugin.webview.core.q0 q0Var4 = this.G;
        if (q0Var4 != null) {
            q0Var4.L = true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMWebViewWithController", "onDestroy url= " + this.f177284h + " cacheController=" + this.f177291r, null);
    }

    public final void s(int i16) {
        if (i16 <= 0) {
            return;
        }
        int scale = (int) (f().getScale() * i16);
        FrameLayout frameLayout = this.K;
        int measuredHeight = frameLayout != null ? frameLayout.getMeasuredHeight() : 0;
        if (scale < measuredHeight) {
            scale = measuredHeight;
        }
        View view = this.M;
        ViewGroup.LayoutParams layoutParams = view != null ? view.getLayoutParams() : null;
        if (layoutParams == null) {
            return;
        }
        layoutParams.height = scale + 2;
        View view2 = this.M;
        if (view2 == null) {
            return;
        }
        view2.setLayoutParams(layoutParams);
    }

    public void t() {
        com.tencent.mm.plugin.webview.core.q0 q0Var = this.G;
        d0 d0Var = this.f177292s;
        d0Var.getClass();
        Activity ui6 = this.f177280d;
        kotlin.jvm.internal.o.g(ui6, "ui");
        if (q0Var == null) {
            return;
        }
        com.tencent.mm.plugin.webview.permission.v vVar = q0Var.Q;
        if (vVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.HalfScreenWebViewMenuHelper", "showShareMenu params failed", null);
            return;
        }
        JsapiPermissionWrapper jsapiPermissionWrapperC = vVar.c();
        kotlin.jvm.internal.o.f(jsapiPermissionWrapperC, "getJsPerm(...)");
        if (!d0Var.f(jsapiPermissionWrapperC, 21, 1) && !d0Var.f(jsapiPermissionWrapperC, 23, 2)) {
            tw4.e1.S(ui6, ui6.getString(R.string.lan));
            return;
        }
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) ui6, 1, false);
        i1Var.f198461i = new t(d0Var, jsapiPermissionWrapperC, ui6);
        i1Var.f198469q = new u(q0Var);
        i1Var.q(" ", 1, 0);
        i1Var.O1 = false;
        i1Var.u();
    }

    public void u() {
        View view = this.f177288o;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/widget/MMWebViewWithController", "showRefreshMask", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/webview/ui/tools/widget/MMWebViewWithController", "showRefreshMask", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        v();
        m();
    }

    public final void v() {
        View view = this.f177288o;
        if (view != null && view.getVisibility() == 0) {
            Activity activity = this.f177280d;
            int i16 = activity.getResources().getConfiguration().orientation;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMWebViewWithController", "updateRefreshMask orientation: %s", Integer.valueOf(i16));
            if (i16 == 1) {
                RelativeLayout relativeLayout = this.f177289p;
                if (relativeLayout != null) {
                    relativeLayout.setPadding(0, activity.getResources().getDimensionPixelSize(R.dimen.df), 0, activity.getResources().getDimensionPixelSize(R.dimen.bu));
                    return;
                }
                return;
            }
            RelativeLayout relativeLayout2 = this.f177289p;
            if (relativeLayout2 != null) {
                relativeLayout2.setPadding(0, activity.getResources().getDimensionPixelSize(R.dimen.cn), 0, activity.getResources().getDimensionPixelSize(R.dimen.dl));
            }
        }
    }
}
