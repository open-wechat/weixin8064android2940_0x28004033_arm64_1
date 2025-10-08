package com.tencent.mm.plugin.webview.luggage;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.handoff.model.HandOffURL;
import com.tencent.mm.plugin.webview.model.SendDataToH5Event;
import com.tencent.mm.plugin.webview.ui.tools.WebViewKeyboardLinearLayout;
import com.tencent.mm.plugin.webview.ui.tools.widget.MovingImageButton;
import com.tencent.mm.plugin.webview.ui.tools.widget.WebViewSearchContentInputFooter;
import com.tencent.mm.plugin.webview.ui.tools.widget.input.WebViewInputFooter;
import com.tencent.mm.plugin.webview.ui.tools.widget.m7;
import com.tencent.mm.plugin.webview.ui.tools.widget.n7;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.oj;
import java.util.LinkedList;
import java.util.Map;
import java.util.regex.Pattern;

/* loaded from: classes6.dex */
public abstract class e0 extends zc.u0 {

    /* renamed from: v1 */
    public static final Pattern f172142v1 = Pattern.compile("\"\\s*rgba\\(\\s*[0-9]+\\s*,\\s*[0-9]+\\s*,\\s*[0-9]+\\s*,\\s*[0-9]+\\s*\\)\\s*\"");

    /* renamed from: w1 */
    public static final Pattern f172143w1 = Pattern.compile("\"\\s*rgb\\(\\s*[0-9]+\\s*,\\s*[0-9]+\\s*,\\s*[0-9]+\\s*\\)\\s*\"");
    public FrameLayout A;
    public final w3 B;
    public com.tencent.mm.plugin.webview.ui.tools.t C;
    public final x2 D;
    public final x3 E;
    public HandOffURL F;
    public WebChromeClient.CustomViewCallback G;
    public FrameLayout H;
    public ProgressBar I;

    /* renamed from: J */
    public com.tencent.mm.plugin.webview.permission.d f172144J;
    public final c4 K;
    public final w2 L;
    public final com.tencent.mm.sdk.platformtools.q3 M;
    public boolean N;
    public String P;
    public boolean Q;
    public boolean R;
    public int S;
    public final boolean T;
    public boolean U;
    public boolean V;
    public boolean W;
    public boolean X;
    public boolean Y;
    public boolean Z;

    /* renamed from: l1 */
    public final e4 f172145l1;

    /* renamed from: p */
    public nj4.n f172146p;

    /* renamed from: p0 */
    public boolean f172147p0;

    /* renamed from: p1 */
    public AccessibilityManager f172148p1;

    /* renamed from: q */
    public x1 f172149q;

    /* renamed from: q1 */
    public AccessibilityManager.AccessibilityStateChangeListener f172150q1;

    /* renamed from: r */
    public FrameLayout f172151r;

    /* renamed from: r1 */
    public final int f172152r1;

    /* renamed from: s */
    public r f172153s;

    /* renamed from: s1 */
    public p1 f172154s1;

    /* renamed from: t */
    public y1 f172155t;

    /* renamed from: t1 */
    public final IListener f172156t1;

    /* renamed from: u */
    public WebViewKeyboardLinearLayout f172157u;

    /* renamed from: u1 */
    public final com.tencent.mm.plugin.webview.permission.a f172158u1;

    /* renamed from: v */
    public WebViewInputFooter f172159v;

    /* renamed from: w */
    public WebViewSearchContentInputFooter f172160w;

    /* renamed from: x */
    public FrameLayout f172161x;

    /* renamed from: x0 */
    public int f172162x0;

    /* renamed from: y */
    public MovingImageButton f172163y;

    /* renamed from: y0 */
    public int f172164y0;

    /* renamed from: z */
    public FrameLayout f172165z;

    public e0(zc.x xVar, zc.o0 o0Var, Bundle bundle) {
        super(xVar, o0Var, bundle);
        this.N = true;
        this.Q = false;
        this.U = false;
        this.V = false;
        this.W = false;
        this.X = false;
        this.Y = false;
        this.Z = false;
        this.f172147p0 = false;
        this.f172162x0 = 0;
        this.f172164y0 = 0;
        this.f172145l1 = new e4();
        this.f172152r1 = 32;
        LuggageMMWebPage$1 luggageMMWebPage$1 = new IListener<SendDataToH5Event>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.webview.luggage.LuggageMMWebPage$1
            public LuggageMMWebPage$1(androidx.lifecycle.y yVar) {
                super(yVar);
                this.__eventId = -739196989;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SendDataToH5Event sendDataToH5Event = (SendDataToH5Event) iEvent;
                int i16 = sendDataToH5Event.f172696g;
                zc.o0 o0Var2 = this.f172091d.f443451i;
                if (i16 != (o0Var2 != null ? o0Var2.f443435r : 0)) {
                    return false;
                }
                o0Var2.b(sendDataToH5Event.f172697h, sendDataToH5Event.f172698i);
                return true;
            }
        };
        this.f172156t1 = luggageMMWebPage$1;
        this.f172158u1 = new a1(this);
        b1 b1Var = new b1(this);
        if (o0Var != null) {
            this.T = true;
            this.f172144J = (com.tencent.mm.plugin.webview.permission.d) com.tencent.mm.plugin.webview.permission.k.f173373a.remove(Integer.valueOf(o0Var.hashCode()));
        }
        int i16 = bundle.getInt("geta8key_scene", 32);
        int i17 = 2;
        Object[] objArr = new Object[2];
        objArr[0] = Boolean.valueOf(this.f172144J == null);
        objArr[1] = Integer.valueOf(i16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuggageMMWebPage", "LuggageMMWebPage create, getA8key == null ? %b  sourceA8keyScene = %d", objArr);
        if (this.f172144J == null) {
            this.f172144J = new com.tencent.mm.plugin.webview.permission.d();
        }
        this.f172144J.f173329c = 32;
        this.M = new com.tencent.mm.sdk.platformtools.q3();
        this.K = new c4(this);
        w2 w2Var = new w2(this, this.f172144J);
        this.L = w2Var;
        this.f443451i.f443415e = w2Var;
        this.B = new w3(this);
        this.D = new x2(new u(this), this);
        this.E = new x3(this, new z3(this));
        synchronized (u1.f172594a) {
            LinkedList linkedList = u1.f172596c;
            if (!linkedList.contains(this)) {
                linkedList.addFirst(this);
                u1.f172597d.put(u1.a(this), this);
            }
        }
        nj4.n nVar = this.f172146p;
        if (nVar != null) {
            nVar.setPage(this);
            this.f172146p.setWebViewClient(new r0(this));
            this.f172146p.setWebChromeClient(new s0(this));
        }
        this.f443409g = b1Var;
        this.f443407e.f443395a.put(new f1(this), Boolean.FALSE);
        com.tencent.mm.plugin.game.luggage.page.x0 x0Var = (com.tencent.mm.plugin.game.luggage.page.x0) this;
        int iA = vk4.b0.a(x0Var.f443406d);
        if (iA >= 1 && iA <= 8) {
            i17 = iA;
        }
        x0Var.z(i17);
        x0Var.M.postUI(new com.tencent.mm.plugin.game.luggage.page.f0(x0Var, i17));
        AccessibilityManager accessibilityManager = (AccessibilityManager) com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService("accessibility");
        this.f172148p1 = accessibilityManager;
        h1 h1Var = new h1(this);
        this.f172150q1 = h1Var;
        accessibilityManager.addAccessibilityStateChangeListener(h1Var);
        luggageMMWebPage$1.alive();
    }

    public Boolean A() {
        return Boolean.FALSE;
    }

    public void B(String str) {
        if (str != null) {
            this.f443451i.c(new l1(this, str));
        }
    }

    public abstract void C(String str);

    public abstract void D(int i16, String str, String str2);

    public abstract void E(String str, String str2, Map map);

    public void F(Runnable runnable) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
        } else {
            this.M.post(runnable);
        }
    }

    public void G() {
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
            this.M.post(new m1(this));
        } else {
            y1 y1Var = this.f172155t;
            int i16 = this.S;
            p1 p1Var = this.f172154s1;
            y1Var.f(i16, p1Var.f172560a, p1Var.f172561b);
        }
    }

    public void H(String str) {
    }

    public void I(String str, int i16) {
        if (this.Y) {
            this.D.b2(str);
        }
        this.E.L(str);
        HandOffURL handOffURL = this.F;
        if (handOffURL != null) {
            handOffURL.setTitle(str);
            ((mx2.i) bv4.n0.c(mx2.i.class)).qb(this.F);
        }
        this.M.post(new o1(this, str, i16));
    }

    public void J(boolean z16) {
        if (!z16) {
            this.f172160w.a();
            return;
        }
        if (this.f172160w.isShown()) {
            return;
        }
        this.f172160w.c();
        this.f172160w.f176916e.setText("");
        WebViewSearchContentInputFooter webViewSearchContentInputFooter = this.f172160w;
        webViewSearchContentInputFooter.setVisibility(0);
        n7 n7Var = webViewSearchContentInputFooter.f176921m;
        if (n7Var != null) {
            n7Var.onShow();
        }
        webViewSearchContentInputFooter.f176916e.requestFocus();
        webViewSearchContentInputFooter.postDelayed(new m7(webViewSearchContentInputFooter), 100L);
    }

    @Override // zc.u0
    public String j() {
        return zc1.h.e("luggage_mm_adapter.js");
    }

    @Override // zc.u0
    public View k() {
        String strS = s();
        this.f172154s1 = new p1(null);
        Uri uri = Uri.parse(strS);
        String queryParameter = uri.getQueryParameter("immersiveUIStyle");
        boolean z16 = x8.f182599a;
        if (queryParameter == null) {
            queryParameter = "";
        }
        if (queryParameter.equals("1")) {
            this.f172154s1.f172560a = true;
        }
        String queryParameter2 = uri.getQueryParameter("immersivePageBgIsDark");
        if (queryParameter2 == null) {
            queryParameter2 = "";
        }
        if (queryParameter2.equals("1")) {
            this.f172154s1.f172561b = true;
        } else {
            String queryParameter3 = uri.getQueryParameter("immersivePageBgIsDark");
            if (queryParameter3 == null) {
                queryParameter3 = "";
            }
            if (queryParameter3.equals("2") && oj.C()) {
                this.f172154s1.f172561b = true;
            } else {
                this.f172154s1.f172561b = false;
            }
        }
        String queryParameter4 = uri.getQueryParameter("hide_share_option");
        if ((queryParameter4 != null ? queryParameter4 : "").equals("1")) {
            this.f172154s1.f172562c = true;
        }
        this.f172146p = (nj4.n) this.f443451i.h();
        Context context = this.f443406d;
        this.f172149q = new x1(context, super.k());
        this.f172146p.setSource(this.f443453n.getString("KPublisherId"));
        this.f172151r = new FrameLayout(context);
        r rVar = new r(context);
        this.f172153s = rVar;
        Object obj = u3.j.f369215a;
        rVar.setBackgroundColor(u3.f.a(context, R.color.aaw));
        this.f172151r.addView(this.f172153s, new FrameLayout.LayoutParams(-1, -1));
        View viewInflate = ad.b(context).inflate(R.layout.bve, (ViewGroup) this.f172153s, false);
        m();
        if (A().booleanValue()) {
            this.f172153s.addView(viewInflate);
        } else {
            r rVar2 = this.f172153s;
            y1 y1Var = this.f172155t;
            boolean z17 = this.f172154s1.f172560a;
            rVar2.getClass();
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
            layoutParams.addRule(10);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
            if (z17) {
                layoutParams2.addRule(10);
                rVar2.addView(viewInflate, layoutParams2);
                rVar2.addView(y1Var, layoutParams);
            } else {
                rVar2.addView(y1Var, layoutParams);
                layoutParams2.addRule(3, y1Var.getId());
                rVar2.addView(viewInflate, layoutParams2);
            }
        }
        if (this.f172154s1.f172562c) {
            this.f172155t.a(true);
        }
        this.f172153s.setActionBar(this.f172155t);
        this.f172153s.setWebView(this.f172146p);
        this.f172165z = (FrameLayout) viewInflate.findViewById(R.id.cg7);
        MovingImageButton movingImageButton = (MovingImageButton) viewInflate.findViewById(R.id.gh6);
        this.f172163y = movingImageButton;
        movingImageButton.setOnClickListener(new i1(this));
        this.f172157u = (WebViewKeyboardLinearLayout) viewInflate.findViewById(R.id.gpo);
        FrameLayout frameLayout = (FrameLayout) viewInflate.findViewById(R.id.phl);
        this.A = frameLayout;
        frameLayout.addView(this.f172149q, new ViewGroup.LayoutParams(-1, -1));
        WebViewInputFooter webViewInputFooter = (WebViewInputFooter) viewInflate.findViewById(R.id.pib);
        this.f172159v = webViewInputFooter;
        webViewInputFooter.a();
        this.f172159v.setOnTextSendListener(new f0(this));
        this.f172159v.setOnSmileyChosenListener(new h0(this));
        this.f172159v.setOnSmileyPanelVisibilityChangedListener(new i0(this));
        WebViewSearchContentInputFooter webViewSearchContentInputFooter = (WebViewSearchContentInputFooter) viewInflate.findViewById(R.id.mdt);
        this.f172160w = webViewSearchContentInputFooter;
        webViewSearchContentInputFooter.setActionDelegate(new j0(this));
        this.f172146p.setFindListener(new k0(this));
        this.f172161x = (FrameLayout) viewInflate.findViewById(R.id.lr_);
        TextView textView = (TextView) viewInflate.findViewById(R.id.pir);
        if (textView != null) {
            oj.p0(textView.getPaint());
            textView.setOnClickListener(new j1(this));
        }
        this.f172157u.setOnkbdStateListener(new l0(this));
        this.f172146p.setOnTouchListener(new k1(this));
        return this.f172151r;
    }

    public final void l() {
        int i16 = this.f443453n.getInt("screen_orientation", -1);
        if (((zc.u) this.f443408f).f443449a.f443459d.peek() == this || this.U) {
            ((Activity) this.f443406d).setRequestedOrientation(i16);
        }
    }

    public abstract View m();

    public boolean n() {
        boolean z16 = !this.f443453n.getBoolean("disable_minimize", false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuggageMMWebPage", "enableMinimize class:%s enable:%b", getClass(), Boolean.valueOf(z16));
        return z16;
    }

    public void o(String str, ValueCallback valueCallback) {
        nj4.n nVar = this.f172146p;
        if (nVar != null) {
            nVar.evaluateJavascript(str, valueCallback);
        }
    }

    public void p(boolean z16) {
        x2 x2Var = this.D;
        if (x2Var != null) {
            x2Var.w1();
        }
        if (x2Var == null || !x2Var.p2(1)) {
            x3 x3Var = this.E;
            if (x3Var == null || !x3Var.U(1, true)) {
                if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
                    com.tencent.mm.ipcinvoker.w0.c(true, new e1(this, z16));
                    return;
                }
                zc.x xVar = this.f443408f;
                if (((zc.u) xVar).f443449a.f(z16)) {
                    return;
                }
                ((zc.u) xVar).f443449a.f443461f.e();
            }
        }
    }

    public void q() {
        boolean zF = true;
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
            com.tencent.mm.ipcinvoker.w0.c(true, new d1(this));
            return;
        }
        int iIndexOf = ((zc.u) this.f443408f).f443449a.f443459d.indexOf(this);
        if (iIndexOf < 0) {
            return;
        }
        zc.w wVar = ((zc.u) this.f443408f).f443449a;
        if (iIndexOf < 0) {
            wVar.getClass();
        } else {
            zc.v vVar = wVar.f443459d;
            if (vVar.size() <= 1 || vVar.size() <= iIndexOf) {
                zF = false;
            } else if (iIndexOf == 0) {
                zF = wVar.f(false);
            } else {
                wVar.j((zc.k) vVar.remove(iIndexOf));
            }
        }
        if (!zF) {
            ((zc.u) this.f443408f).f443449a.f443461f.e();
            return;
        }
        rd5.u0 u0Var = rd5.t0.f344539d;
        c1 c1Var = new c1(this);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.z(c1Var, 250L, false);
    }

    public final void r(int i16) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f172160w.getLayoutParams();
        if (marginLayoutParams.bottomMargin != i16) {
            marginLayoutParams.bottomMargin = i16;
            this.f172160w.setLayoutParams(marginLayoutParams);
        }
        if (this.f172160w.isShown()) {
            i16 += this.f172160w.getHeight();
        }
        x1 x1Var = this.f172149q;
        x1Var.setPadding(x1Var.getPaddingLeft(), this.f172149q.getPaddingTop(), this.f172149q.getPaddingRight(), i16);
    }

    public String s() {
        return this.f443453n.getString("rawUrl");
    }

    public String t() {
        return this.f172155t.getTitle();
    }

    public String u() {
        zc.o0 o0Var = this.f443451i;
        return o0Var != null ? o0Var.f443434q : "";
    }

    public abstract boolean v(int i16);

    public abstract void w();

    public boolean x() {
        Bundle bundle = this.f443453n;
        boolean z16 = bundle.getBoolean("forceHideShare", false);
        boolean z17 = bundle.getBoolean("showShare", true);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuggageMMWebPage", "forceHideShare:%b showShareBtn:%b enableMinimize:%b", Boolean.valueOf(z16), Boolean.valueOf(z17), Boolean.valueOf(n()));
        return !z16 && z17 && n();
    }

    public abstract boolean y(String str);

    public void z(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuggageMMWebPage", "localSetFontSize, fontSize = " + i16, null);
        switch (i16) {
            case 1:
                this.f172146p.getSettings().O(80);
                break;
            case 2:
                this.f172146p.getSettings().O(100);
                break;
            case 3:
                this.f172146p.getSettings().O(110);
                break;
            case 4:
                this.f172146p.getSettings().O(112);
                break;
            case 5:
                this.f172146p.getSettings().O(112);
                break;
            case 6:
                this.f172146p.getSettings().O(140);
                break;
            case 7:
                this.f172146p.getSettings().O(155);
                break;
            case 8:
                this.f172146p.getSettings().O(165);
                break;
            default:
                this.f172146p.getSettings().O(100);
                break;
        }
    }
}
