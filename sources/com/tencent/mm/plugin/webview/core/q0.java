package com.tencent.mm.plugin.webview.core;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import com.tencent.mm.plugin.webview.model.SendDataToH5Event;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;
import com.tencent.mm.plugin.webview.ui.tools.vb;
import com.tencent.mm.plugin.webview.ui.tools.wb;
import com.tencent.mm.protocal.GeneralControlWrapper;
import com.tencent.mm.protocal.JsapiPermissionWrapper;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.MMWebView;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import com.tencent.xweb.WebView;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.ConcurrentSkipListSet;
import vj.l9;
import wq4.sz2;
import wq4.uz2;
import wq4.vz2;
import wq4.wz2;

/* loaded from: classes6.dex */
public abstract class q0 extends com.tencent.xweb.h1 implements com.tencent.mm.plugin.webview.permission.a, yb0.m2 {
    public static final c N0 = new c(null);
    public static final String[] O0 = {"https://statres.quickapp.cn/quickapp/js/routerinline.min.js", "http://fastappjump-drcn.hispace.hicloud.com/", "http://thefatherofsalmon.com/", "http://v2.thefatherofsalmon.com/"};
    public com.tencent.mm.plugin.webview.stub.v0 A;
    public final ConcurrentSkipListSet A0;
    public Intent B;
    public final ConcurrentSkipListSet B0;
    public String C;
    public final ConcurrentSkipListSet C0;
    public String D;
    public final boolean D0;
    public String E;
    public w0 E0;
    public String F;
    public final oh5.g F0;
    public String G;
    public final oh5.g G0;
    public String H;
    public boolean H0;
    public boolean I;
    public nf.c I0;

    /* renamed from: J */
    public boolean f171879J;
    public z0 J0;
    public boolean K;
    public boolean K0;
    public boolean L;
    public final oh5.g L0;
    public final oh5.g M;
    public final oh5.g M0;
    public final oh5.g N;
    public final oh5.g O;
    public final oh5.g P;
    public final com.tencent.mm.plugin.webview.permission.v Q;
    public final Map R;
    public final oh5.g S;
    public final h3 T;
    public final vk4.k0 U;
    public final oh5.g V;
    public final ConcurrentLinkedDeque W;
    public final ConcurrentLinkedDeque X;
    public final ConcurrentLinkedDeque Y;
    public final ConcurrentHashMap Z;

    /* renamed from: a */
    public final MMWebView f171880a;

    /* renamed from: a0 */
    public boolean f171881a0;

    /* renamed from: b */
    public final yb0.g2 f171882b;

    /* renamed from: b0 */
    public y0 f171883b0;

    /* renamed from: c */
    public final Set f171884c;

    /* renamed from: c0 */
    public final View.OnTouchListener f171885c0;

    /* renamed from: d */
    public final gj4.i f171886d;

    /* renamed from: d0 */
    public final oh5.g f171887d0;

    /* renamed from: e */
    public final oh5.g f171888e;

    /* renamed from: e0 */
    public final int f171889e0;

    /* renamed from: f */
    public final BaseWebViewController$sendDataToH5Listener$1 f171890f;

    /* renamed from: f0 */
    public final int f171891f0;

    /* renamed from: g */
    public final sj4.d f171892g;

    /* renamed from: g0 */
    public final int f171893g0;

    /* renamed from: h */
    public final vj4.q f171894h;

    /* renamed from: h0 */
    public final int f171895h0;

    /* renamed from: i */
    public HashMap f171896i;

    /* renamed from: i0 */
    public final int f171897i0;

    /* renamed from: j */
    public vk4.l0 f171898j;

    /* renamed from: j0 */
    public final int f171899j0;

    /* renamed from: k */
    public final oh5.g f171900k;

    /* renamed from: k0 */
    public final int f171901k0;

    /* renamed from: l */
    public final ij4.b f171902l;

    /* renamed from: l0 */
    public final int f171903l0;

    /* renamed from: m */
    public boolean f171904m;

    /* renamed from: m0 */
    public final int f171905m0;

    /* renamed from: n */
    public String f171906n;

    /* renamed from: n0 */
    public final int f171907n0;

    /* renamed from: o */
    public Dialog f171908o;

    /* renamed from: o0 */
    public final int f171909o0;

    /* renamed from: p */
    public String f171910p;

    /* renamed from: p0 */
    public final int f171911p0;

    /* renamed from: q */
    public int f171912q;

    /* renamed from: q0 */
    public final int f171913q0;

    /* renamed from: r */
    public long f171914r;

    /* renamed from: r0 */
    public final int f171915r0;

    /* renamed from: s */
    public boolean f171916s;

    /* renamed from: s0 */
    public final int f171917s0;

    /* renamed from: t */
    public boolean f171918t;

    /* renamed from: t0 */
    public final Set f171919t0;

    /* renamed from: u */
    public boolean f171920u;

    /* renamed from: u0 */
    public final Set f171921u0;

    /* renamed from: v */
    public final oh5.g f171922v;

    /* renamed from: v0 */
    public final boolean f171923v0;

    /* renamed from: w */
    public vj4.n f171924w;

    /* renamed from: w0 */
    public final List f171925w0;

    /* renamed from: x */
    public final oh5.g f171926x;

    /* renamed from: x0 */
    public final ConcurrentLinkedDeque f171927x0;

    /* renamed from: y */
    public String f171928y;

    /* renamed from: y0 */
    public final ConcurrentLinkedDeque f171929y0;

    /* renamed from: z */
    public final oh5.g f171930z;

    /* renamed from: z0 */
    public final ConcurrentSkipListSet f171931z0;

    /* JADX WARN: Type inference failed for: r2v1, types: [com.tencent.mm.plugin.webview.core.BaseWebViewController$sendDataToH5Listener$1] */
    public q0(MMWebView viewWV, yb0.g2 options, Set set, gj4.i iVar) {
        kotlin.jvm.internal.o.g(viewWV, "viewWV");
        kotlin.jvm.internal.o.g(options, "options");
        this.f171880a = viewWV;
        this.f171882b = options;
        this.f171884c = set;
        this.f171886d = iVar;
        this.f171888e = oh5.h.a(new a(this));
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f171890f = new IListener<SendDataToH5Event>(b0Var) { // from class: com.tencent.mm.plugin.webview.core.BaseWebViewController$sendDataToH5Listener$1
            {
                this.__eventId = -739196989;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SendDataToH5Event event = (SendDataToH5Event) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                q0 q0Var = this.f171725d;
                if (event.f172696g != q0Var.V()) {
                    return false;
                }
                q0Var.g0().o(event.f172697h, event.f172698i);
                return true;
            }
        };
        this.f171892g = new sj4.d();
        this.f171894h = new vj4.q();
        this.f171900k = oh5.h.a(new q(this));
        this.f171902l = new ij4.b();
        this.f171922v = oh5.h.a(new i0(this));
        this.f171924w = vj4.n.f383540e;
        this.f171926x = oh5.h.a(new m0(this));
        this.f171930z = oh5.h.a(f.f171799d);
        this.C = "";
        this.D = "";
        this.E = "";
        this.F = "";
        this.G = "";
        this.H = "";
        this.L = true;
        this.M = oh5.h.a(new a0(this));
        this.N = oh5.h.a(new b0(this));
        this.O = oh5.h.a(new r(this));
        this.P = oh5.h.a(z.f171993d);
        this.Q = new com.tencent.mm.plugin.webview.permission.v(new p0(this));
        this.R = new ConcurrentHashMap();
        this.S = oh5.h.a(new k0(this));
        this.T = new l0(this);
        this.U = new vk4.k0();
        this.V = oh5.h.a(new h0(this));
        this.W = new ConcurrentLinkedDeque();
        this.X = new ConcurrentLinkedDeque();
        this.Y = new ConcurrentLinkedDeque();
        this.Z = new ConcurrentHashMap();
        this.f171883b0 = new y0();
        this.f171885c0 = new o0(this);
        this.f171887d0 = oh5.h.a(new v(this));
        this.f171889e0 = -1;
        this.f171891f0 = -2;
        this.f171893g0 = -3;
        this.f171895h0 = -10;
        this.f171897i0 = -5;
        this.f171899j0 = 1;
        this.f171901k0 = 2;
        this.f171903l0 = 3;
        this.f171905m0 = 4;
        this.f171907n0 = 6;
        this.f171909o0 = 7;
        this.f171911p0 = 10;
        this.f171913q0 = 11;
        this.f171915r0 = 12;
        this.f171917s0 = 13;
        this.f171919t0 = ph5.z.y0(new Integer[]{11, 12, 10, 13});
        this.f171921u0 = ph5.z.y0(new Integer[]{3, 4, 6});
        this.f171923v0 = true;
        this.f171925w0 = ph5.c0.k(new e(new BaseWebViewController$ControllerAction() { // from class: com.tencent.mm.plugin.webview.core.BaseWebViewController$Init
            @Override // com.tencent.mm.plugin.webview.core.BaseWebViewController$ControllerAction
            public boolean verify() {
                return waitFor(getController().f171889e0);
            }
        }, new h(this)), new e(new BaseWebViewController$PageAction() { // from class: com.tencent.mm.plugin.webview.core.BaseWebViewController$PageLoadEndForCommitNotSupport
            @Override // com.tencent.mm.plugin.webview.core.BaseWebViewController$PageAction
            public boolean verify(String url) {
                kotlin.jvm.internal.o.g(url, "url");
                q0 controller = getController();
                return waitFor(kotlin.jvm.internal.i0.a(BaseWebViewController$Start.class)) && waitFor(controller.f171913q0, url) && waitFor(controller.f171917s0, url);
            }
        }, new i(this)), new e(new BaseWebViewController$PageAction() { // from class: com.tencent.mm.plugin.webview.core.BaseWebViewController$Inject
            @Override // com.tencent.mm.plugin.webview.core.BaseWebViewController$PageAction
            public boolean verify(String url) {
                kotlin.jvm.internal.o.g(url, "url");
                q0 controller = getController();
                return ((controller.f171880a.f197975t || waitFor(controller.f171911p0, url) || waitFor(kotlin.jvm.internal.i0.a(BaseWebViewController$PageLoadEndForCommitNotSupport.class), url)) && waitFor(controller.f171891f0) && (controller.f171882b.f433524e || controller.Q.e(url) || waitFor(controller.f171899j0, url))) || controller.b1();
            }
        }, new j(this)), new e(new BaseWebViewController$ControllerAction() { // from class: com.tencent.mm.plugin.webview.core.BaseWebViewController$Bind
            @Override // com.tencent.mm.plugin.webview.core.BaseWebViewController$ControllerAction
            public boolean verify() {
                q0 controller = getController();
                return waitFor(controller.f171893g0) && waitFor(controller.f171891f0);
            }
        }, new k(this)), new e(new BaseWebViewController$PageAction() { // from class: com.tencent.mm.plugin.webview.core.BaseWebViewController$Auth
            @Override // com.tencent.mm.plugin.webview.core.BaseWebViewController$PageAction
            public boolean verify(String url) {
                kotlin.jvm.internal.o.g(url, "url");
                q0 controller = getController();
                return waitFor(kotlin.jvm.internal.i0.a(BaseWebViewController$Inject.class), url) && waitFor(controller.f171891f0) && (controller.f171882b.f433524e || controller.Q.e(url) || waitFor(controller.f171899j0, url));
            }
        }, new l(this)), new e(new BaseWebViewController$PageAction() { // from class: com.tencent.mm.plugin.webview.core.BaseWebViewController$Ready
            @Override // com.tencent.mm.plugin.webview.core.BaseWebViewController$PageAction
            public boolean verify(String url) {
                kotlin.jvm.internal.o.g(url, "url");
                q0 controller = getController();
                return (waitFor(kotlin.jvm.internal.i0.a(BaseWebViewController$Start.class)) && waitFor(kotlin.jvm.internal.i0.a(BaseWebViewController$Auth.class), url) && (waitFor(controller.f171913q0, url) || controller.f171880a.f197975t)) || controller.c1();
            }
        }, new m(this)), new e(new BaseWebViewController$ControllerAction() { // from class: com.tencent.mm.plugin.webview.core.BaseWebViewController$Start
            @Override // com.tencent.mm.plugin.webview.core.BaseWebViewController$ControllerAction
            public boolean verify() {
                q0 controller = getController();
                if (!waitFor(controller.f171893g0)) {
                    return false;
                }
                if (controller.A0() && !waitFor(controller.f171891f0)) {
                    return false;
                }
                if (!(controller.i().length() > 0)) {
                    String str = (String) ((oh5.n) controller.f171887d0).getValue();
                    if (str == null || wk5.n0.K(str)) {
                        return false;
                    }
                }
                return true;
            }
        }, new n(this)), new e(new BaseWebViewController$PageAction() { // from class: com.tencent.mm.plugin.webview.core.BaseWebViewController$SPAUpdated
            private final boolean keep = true;

            @Override // com.tencent.mm.plugin.webview.core.BaseWebViewController$WebAction
            public boolean getKeep() {
                return this.keep;
            }

            @Override // com.tencent.mm.plugin.webview.core.BaseWebViewController$PageAction
            public boolean verify(String url) {
                kotlin.jvm.internal.o.g(url, "url");
                return waitFor(kotlin.jvm.internal.i0.a(BaseWebViewController$Ready.class), url) && waitFor(getController().f171915r0, url);
            }
        }, new o(this)), new e(new BaseWebViewController$PageAction() { // from class: com.tencent.mm.plugin.webview.core.BaseWebViewController$ProgressBarStart
            @Override // com.tencent.mm.plugin.webview.core.BaseWebViewController$PageAction
            public boolean verify(String url) {
                kotlin.jvm.internal.o.g(url, "url");
                q0 controller = getController();
                return waitFor(kotlin.jvm.internal.i0.a(BaseWebViewController$Start.class)) && ((!controller.p0(controller.f171897i0) && (waitFor(controller.f171905m0, url) || waitFor(controller.f171903l0, url))) || (!waitFor(kotlin.jvm.internal.i0.a(BaseWebViewController$ProgressBarEnd.class), url) && controller.p0(controller.f171897i0) && waitFor(controller.f171907n0, url)));
            }
        }, new p(this)), new e(new BaseWebViewController$PageAction() { // from class: com.tencent.mm.plugin.webview.core.BaseWebViewController$ProgressBarEnd
            @Override // com.tencent.mm.plugin.webview.core.BaseWebViewController$PageAction
            public boolean verify(String url) {
                kotlin.jvm.internal.o.g(url, "url");
                q0 controller = getController();
                return controller.Y() && (controller.c1() || waitFor(kotlin.jvm.internal.i0.a(BaseWebViewController$Ready.class), url) || waitFor(controller.f171913q0, url) || waitFor(controller.f171911p0, url) || waitFor(controller.f171901k0, url));
            }
        }, new g(this)));
        this.f171927x0 = new ConcurrentLinkedDeque();
        this.f171929y0 = new ConcurrentLinkedDeque();
        this.f171931z0 = new ConcurrentSkipListSet();
        this.A0 = new ConcurrentSkipListSet();
        this.B0 = new ConcurrentSkipListSet();
        this.C0 = new ConcurrentSkipListSet();
        this.D0 = P().f173327a.size() > 0;
        this.F0 = oh5.h.a(n0.f171863d);
        this.G0 = oh5.h.a(c0.f171742d);
        this.L0 = oh5.h.a(g0.f171806d);
        this.M0 = oh5.h.a(f0.f171800d);
    }

    public static /* synthetic */ com.tencent.mm.plugin.webview.permission.h W0(q0 q0Var, String str, boolean z16, int i16, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startGetA8Key");
        }
        if ((i17 & 2) != 0) {
            z16 = false;
        }
        if ((i17 & 4) != 0) {
            i16 = q0Var.Q(str);
        }
        return q0Var.V0(str, z16, i16);
    }

    public abstract boolean A0();

    @Override // com.tencent.xweb.h1
    public final boolean B(WebView webView, com.tencent.xweb.x0 x0Var) {
        f3 f3Var;
        if (x0Var == null || webView == null) {
            return false;
        }
        String strU = U();
        Object[] objArr = new Object[1];
        Uri url = x0Var.getUrl();
        objArr[0] = url != null ? url.toString() : null;
        com.tencent.mm.sdk.platformtools.m2.j(strU, "shouldOverrideUrlLoading url: %s", objArr);
        Iterator it = this.W.iterator();
        while (true) {
            if (!it.hasNext()) {
                f3Var = new f3(false, false);
                break;
            }
            f3Var = ((g3) it.next()).q(webView, x0Var);
            if (f3Var.f171803a) {
                break;
            }
        }
        if (f3Var.f171803a ? f3Var.f171804b : false) {
            return true;
        }
        return super.B(webView, x0Var);
    }

    public final String B0(String str) {
        return ((str == null || wk5.n0.K(str)) || ue.e.c(str, "about:blank", true) || ue.e.c(str, "data:text/html;charset=utf-8", true)) ? this.C : str;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00c2  */
    @Override // com.tencent.xweb.h1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean C(com.tencent.xweb.WebView r13, java.lang.String r14) {
        /*
            r12 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.o.g(r13, r0)
            java.lang.String r0 = "url"
            kotlin.jvm.internal.o.g(r14, r0)
            java.lang.String r0 = r12.U()
            java.lang.String r1 = "shouldOverrideUrlLoading: "
            java.lang.String r1 = r1.concat(r14)
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r2)
            r12.U()
            boolean r13 = r12.J0(r13, r14)
            r0 = 1
            if (r13 == 0) goto L27
            goto Lc3
        L27:
            int r13 = r12.Q(r14)
            r1 = 2
            r3 = 0
            if (r13 != r1) goto L89
            com.tencent.mm.plugin.webview.permission.d r13 = r12.P()
            r13.getClass()
            boolean r4 = com.tencent.mm.sdk.platformtools.x8.K0(r14)
            if (r4 != 0) goto L84
            int r4 = r13.m()
            if (r4 > 0) goto L43
            goto L84
        L43:
            char[] r4 = com.tencent.mm.sdk.platformtools.z2.f182641a
            byte[] r4 = r14.getBytes()
            java.lang.String r4 = com.tencent.mm.sdk.platformtools.z2.b(r4)
            java.util.HashMap r5 = r13.f173328b
            java.lang.Integer r6 = java.lang.Integer.valueOf(r3)
            java.lang.Object r4 = r5.getOrDefault(r4, r6)
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r4 = r4.intValue()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r4)
            java.lang.Object[] r5 = new java.lang.Object[]{r5, r14}
            java.lang.String r6 = "MicroMsg.LuggageGetA8Key"
            java.lang.String r7 = "isRedirectLimit currentCnt:%d url:%s "
            com.tencent.mm.sdk.platformtools.m2.j(r6, r7, r5)
            int r13 = r13.m()
            if (r4 < r13) goto L74
            r13 = r0
            goto L75
        L74:
            r13 = r3
        L75:
            if (r13 == 0) goto L85
            com.tencent.mm.plugin.report.service.g0 r4 = com.tencent.mm.plugin.report.service.g0.INSTANCE
            r5 = 1653(0x675, double:8.167E-321)
            r7 = 14
            r9 = 1
            r11 = 0
            r4.idkeyStat(r5, r7, r9, r11)
            goto L85
        L84:
            r13 = r3
        L85:
            if (r13 != 0) goto L89
            r13 = r0
            goto L8a
        L89:
            r13 = r3
        L8a:
            java.lang.String r4 = r12.U()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "doShouldOverrideUrlLoading needForceGetA8key:"
            r5.<init>(r6)
            r5.append(r13)
            java.lang.String r5 = r5.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r4, r5, r2)
            boolean r13 = r12.U0(r14, r13)
            if (r13 == 0) goto Lc2
            yb0.g2 r13 = r12.f171882b
            boolean r13 = r13.f433524e
            if (r13 != 0) goto Lbe
            int r13 = r12.Q(r14)
            if (r13 == 0) goto Lb9
            if (r13 == r1) goto Lb9
            r1 = 8
            if (r13 == r1) goto Lb9
            r13 = r3
            goto Lba
        Lb9:
            r13 = r0
        Lba:
            if (r13 == 0) goto Lbe
            r13 = r0
            goto Lbf
        Lbe:
            r13 = r3
        Lbf:
            if (r13 == 0) goto Lc2
            goto Lc3
        Lc2:
            r0 = r3
        Lc3:
            if (r0 != 0) goto Lce
            com.tencent.mm.plugin.webview.core.y0 r13 = new com.tencent.mm.plugin.webview.core.y0
            r13.<init>()
            r12.f171883b0 = r13
            r12.f171928y = r14
        Lce:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.core.q0.C(com.tencent.xweb.WebView, java.lang.String):boolean");
    }

    public abstract void C0();

    public void D(n1 listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        ConcurrentLinkedDeque concurrentLinkedDeque = this.X;
        if (concurrentLinkedDeque.contains(listener)) {
            return;
        }
        concurrentLinkedDeque.add(listener);
    }

    public abstract void D0();

    public synchronized void E(d3 listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        if (!this.Y.contains(listener)) {
            listener.f171787a = this;
            this.Y.add(listener);
            if (this.C0.contains(kotlin.jvm.internal.i0.a(BaseWebViewController$Bind.class).g())) {
                com.tencent.mm.sdk.platformtools.m2.j(U(), "Abe-Debug Patch Call onBind", null);
                listener.e();
            }
        }
    }

    public final void E0() {
        String strU = U();
        StringBuilder sb6 = new StringBuilder("onFinish ");
        boolean z16 = x8.f182599a;
        sb6.append(new c4());
        com.tencent.mm.sdk.platformtools.m2.j(strU, sb6.toString(), null);
        Iterator it = this.Y.iterator();
        while (it.hasNext()) {
            ((d3) it.next()).f();
        }
    }

    public final void F(g3 interceptor) {
        kotlin.jvm.internal.o.g(interceptor, "interceptor");
        this.W.add(interceptor);
        n1 n1VarB = interceptor.b();
        if (n1VarB != null) {
            D(n1VarB);
        }
        d3 d3VarD = interceptor.d();
        if (d3VarD != null) {
            E(d3VarD);
        }
        interceptor.f171813a = this;
        interceptor.h();
    }

    public abstract void F0();

    public final boolean G(int i16, String url) {
        kotlin.jvm.internal.o.g(url, "url");
        return kotlin.jvm.internal.o.b(url, this.D) || i16 == this.f171909o0 || (this.f171919t0.contains(Integer.valueOf(i16)) && kotlin.jvm.internal.o.b(url, this.F)) || this.f171921u0.contains(Integer.valueOf(i16));
    }

    @Override // com.tencent.mm.plugin.webview.permission.a
    /* renamed from: G0 */
    public void e(int i16, String reqUrl, String fullUrl, sz2 response) {
        kotlin.jvm.internal.o.g(reqUrl, "reqUrl");
        kotlin.jvm.internal.o.g(fullUrl, "fullUrl");
        kotlin.jvm.internal.o.g(response, "response");
        U();
        V();
        if (v0()) {
            U();
            return;
        }
        this.H = fullUrl;
        JsapiPermissionWrapper jsapiPermissionWrapperH = P().h(reqUrl);
        GeneralControlWrapper generalControlWrapperE = P().e(reqUrl);
        com.tencent.mm.plugin.webview.permission.v vVar = this.Q;
        vVar.g(reqUrl, jsapiPermissionWrapperH, generalControlWrapperE);
        vVar.g(fullUrl, P().h(fullUrl), P().e(fullUrl));
        Iterator it = this.Y.iterator();
        while (it.hasNext()) {
            ((d3) it.next()).k(i16, reqUrl, response);
        }
        int i17 = this.f171899j0;
        K(i17, reqUrl);
        K(i17, fullUrl);
        if (!this.f171918t) {
            GeneralControlWrapper generalControlWrapperB = vVar.b();
            this.f171918t = generalControlWrapperB != null && (generalControlWrapperB.f181712d & 8388608) > 0;
        }
        if (!this.f171920u) {
            vz2 vz2Var = P().E;
            this.f171920u = vz2Var != null && vz2Var.f412977f == 1;
        }
        if (kotlin.jvm.internal.o.b(reqUrl, this.F)) {
            K(this.f171915r0, reqUrl);
            com.tencent.mm.sdk.platformtools.m2.j(U(), "WebAction:Ready onPermissionUpdated Patch: " + this.F, null);
        }
    }

    public boolean H(String url) {
        kotlin.jvm.internal.o.g(url, "url");
        if (yy0.o1.f440465o) {
            com.tencent.mm.sdk.platformtools.m2.s(U(), "skipLoadUrlCheck", null);
            return true;
        }
        if (this.f171882b.f433521b) {
            com.tencent.mm.sdk.platformtools.m2.j(U(), "albie: trust this url(%s)", url);
            return true;
        }
        if (!ue.e.c(url, "file://", true) || y0(url)) {
            return true;
        }
        if (!y0(i())) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j(U(), "canLoadUrl rawUrl(%s) is in fileUrlWhiteList, url: %s", i(), url);
        return true;
    }

    public abstract boolean I(String str);

    public abstract void I0();

    public final synchronized void J(int i16) {
        if (v0()) {
            return;
        }
        ((rd5.t0) rd5.t0.f344539d).B(new t(i16, this));
    }

    public abstract boolean J0(WebView webView, String str);

    public final synchronized void K(int i16, String url) {
        kotlin.jvm.internal.o.g(url, "url");
        if (!v0() && !wk5.n0.K(url)) {
            ((rd5.t0) rd5.t0.f344539d).B(new u(i16, this, url));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.s(U(), "checkStatus return url=".concat(url), null);
    }

    public void K0() {
        MMWebView mMWebView = this.f171880a;
        if (mMWebView == null || x8.K0(mMWebView.getUrl())) {
            return;
        }
        for (g3 g3Var : this.W) {
            String url = mMWebView.getUrl();
            kotlin.jvm.internal.o.f(url, "getUrl(...)");
            if (g3Var.m(X(url))) {
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j(U(), "reload", null);
        mMWebView.reload();
    }

    public final void L(WebView webView, String str) {
        if (webView != null && this.f171881a0 && webView.canGoBack()) {
            com.tencent.mm.sdk.platformtools.m2.j(U(), "clearHistory :" + str, null);
            webView.clearHistory();
            if (x8.D0(str, "about:blank")) {
                return;
            }
            this.f171881a0 = false;
        }
    }

    public void L0(n1 listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        ConcurrentLinkedDeque concurrentLinkedDeque = this.X;
        if (concurrentLinkedDeque.contains(listener)) {
            concurrentLinkedDeque.remove(listener);
        }
    }

    public final void M(String script, di5.l lVar) {
        kotlin.jvm.internal.o.g(script, "script");
        ah0.v.V(new y(this, script, lVar));
    }

    public synchronized void M0(d3 listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        if (this.Y.contains(listener)) {
            this.Y.remove(listener);
        }
    }

    public final boolean N() {
        boolean zRemove;
        synchronized (this) {
            int i16 = this.f171897i0;
            synchronized (this) {
                this.A0.remove(Integer.valueOf(i16));
            }
            return zRemove;
        }
        int i17 = this.f171895h0;
        synchronized (this) {
            zRemove = this.A0.remove(Integer.valueOf(i17));
        }
        return zRemove;
    }

    public final void N0(g3 interceptor) {
        kotlin.jvm.internal.o.g(interceptor, "interceptor");
        this.W.remove(interceptor);
        n1 n1VarB = interceptor.b();
        if (n1VarB != null) {
            L0(n1VarB);
        }
        d3 d3VarD = interceptor.d();
        if (d3VarD != null) {
            M0(d3VarD);
        }
    }

    public final boolean O(String url) {
        kotlin.jvm.internal.o.g(url, "url");
        if (H(url)) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.f(U(), "forceQuitOnUrlForbidden, canLoadUrl fail, url = ".concat(url), null);
        Iterator it = this.Y.iterator();
        while (it.hasNext()) {
            ((d3) it.next()).h();
        }
        return true;
    }

    public final void O0(boolean z16) {
        try {
            e0();
            if (!z16) {
                e0().Q4(V());
            }
            e0().lc(V(), z16);
            com.tencent.mm.sdk.platformtools.m2.j(U(), "removeInvoker ok", null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.s(U(), "onDestroy, remove callback and invoke event on webview destroy, ex = " + e16, null);
        }
    }

    public final com.tencent.mm.plugin.webview.permission.d P() {
        return (com.tencent.mm.plugin.webview.permission.d) this.f171930z.getValue();
    }

    public final void P0(int i16) {
        String strA0 = a0();
        boolean z16 = false;
        if ((strA0 == null || wk5.n0.K(strA0)) || I(strA0) || !p0(this.f171893g0)) {
            return;
        }
        int i17 = P().E.f412980i;
        if (i17 <= 0) {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        }
        if ((i17 > 0) && (!wk5.n0.K(i())) && !h0().c(i16)) {
            sj1.u uVar = (sj1.u) rg0.j1.s(sj1.u.class);
            if (uVar != null && !((rj1.f0) uVar).n(strA0)) {
                z16 = true;
            }
            if (z16) {
                h0().a(this.f171880a, strA0, i(), P(), i16, true);
            }
        }
    }

    public final int Q(String str) {
        Iterator it = this.W.iterator();
        while (it.hasNext()) {
            int iA = ((g3) it.next()).a(str);
            if (iA != -1) {
                return iA;
            }
        }
        return P().l(str, false);
    }

    public void Q0(String value) {
        kotlin.jvm.internal.o.g(value, "value");
        if (Y0(value)) {
            U();
            this.E = value;
        }
    }

    public abstract int R();

    public final void R0(String value) {
        kotlin.jvm.internal.o.g(value, "value");
        if (Z0(value)) {
            U();
            this.D = value;
        }
    }

    public final void S0() {
        if (this.I0 != null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j(U(), "WebView-Trace setWebViewPluginClient", null);
        ((xb0.j3) ((yb0.z2) bv4.n0.c(yb0.z2.class))).getClass();
        if (tk4.e.f365236d == null) {
            tk4.e.f365236d = new tk4.e();
        }
        this.I0 = ze.i.a(this.f171880a, nf.b.getInstance(), tk4.e.f365236d, null);
    }

    public List T() {
        return this.f171925w0;
    }

    public abstract void T0(boolean z16, Context context);

    public final String U() {
        return (String) ((oh5.n) this.f171888e).getValue();
    }

    public boolean U0(String url, boolean z16) {
        kotlin.jvm.internal.o.g(url, "url");
        return W0(this, url, z16, 0, 4, null) == com.tencent.mm.plugin.webview.permission.h.WILL_GET;
    }

    public int V() {
        return ((Number) ((oh5.n) this.O).getValue()).intValue();
    }

    public final com.tencent.mm.plugin.webview.permission.h V0(String url, boolean z16, int i16) {
        kotlin.jvm.internal.o.g(url, "url");
        if (this.f171882b.f433524e) {
            com.tencent.mm.sdk.platformtools.m2.s(U(), "startGetA8Key neverGetA8Key ".concat(url), null);
            return com.tencent.mm.plugin.webview.permission.h.NO_NEED;
        }
        Iterator it = this.W.iterator();
        while (it.hasNext()) {
            if (((g3) it.next()).j(url, z16, i16)) {
                return com.tencent.mm.plugin.webview.permission.h.INTERCEPTED;
            }
        }
        if (this.f171912q > 0) {
            com.tencent.mm.plugin.webview.permission.d dVarP = P();
            wz2 wz2Var = new wz2();
            wz2Var.f413857d = this.f171912q;
            wz2Var.f413858e = (int) (System.currentTimeMillis() - this.f171914r);
            com.tencent.mm.sdk.platformtools.m2.j(U(), "GetA8KeySecurityInfo KeyBackCounts=" + wz2Var.f413857d + ", KeyBackTimes=" + wz2Var.f413858e, null);
            dVarP.C = wz2Var;
        }
        String stringExtra = d0().getStringExtra("KTemplateId");
        String stringExtra2 = d0().getStringExtra("srcUsername");
        boolean zK0 = x8.K0(stringExtra);
        oh5.g gVar = this.f171926x;
        if (!zK0 || !x8.K0(stringExtra2) || ((Boolean) ((oh5.n) gVar).getValue()).booleanValue()) {
            com.tencent.mm.plugin.webview.permission.d dVarP2 = P();
            uz2 uz2Var = new uz2();
            uz2Var.f412111d = stringExtra2;
            uz2Var.f412112e = stringExtra;
            uz2Var.f412113f = ((Boolean) ((oh5.n) gVar).getValue()).booleanValue() ? 1 : 0;
            com.tencent.mm.sdk.platformtools.m2.j(U(), "GetA8KeySceneNote tmpl_appid=" + uz2Var.f412111d + ", tmpl_id=" + uz2Var.f412112e + ", share_middle_page=" + uz2Var.f412113f, null);
            dVarP2.B = uz2Var;
        }
        return P().t(url, z16, i16, (com.tencent.mm.plugin.webview.permission.r) ((oh5.n) this.f171900k).getValue());
    }

    public abstract String W(String str);

    public final String X(String str) {
        if (!Y0(str)) {
            str = this.E;
        }
        return (wk5.n0.K(str) && p0(this.f171893g0)) ? i() : str;
    }

    public final void X0(String str) {
        boolean zContains;
        gj4.m mVarG0;
        if (!((Boolean) ((oh5.n) this.F0).getValue()).booleanValue() || this.f171880a.f197975t || p0(this.f171895h0) || str == null || wk5.i0.w(str, "file:", false)) {
            return;
        }
        synchronized (this) {
            zContains = this.B0.contains(kotlin.jvm.internal.i0.a(BaseWebViewController$Inject.class).g());
        }
        if (zContains || (mVarG0 = g0()) == null) {
            return;
        }
        mVarG0.f247439q = true;
        String strX = x8.X(16);
        mVarG0.f247440r = strX;
        mVarG0.f247423a.setRandomStr(strX);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "WebView-Trace js digest updateDgtVerify randomStr = %s, hashCode: %d", mVarG0.f247440r, Integer.valueOf(mVarG0.hashCode()));
    }

    public boolean Y() {
        return this.f171923v0;
    }

    public boolean Y0(String url) {
        kotlin.jvm.internal.o.g(url, "url");
        if ((!wk5.n0.K(url)) && !wk5.i0.w(url, "data:text/html;charset=utf-8", false) && !wk5.i0.w(url, "about:blank", false)) {
            if (!p0(this.f171895h0)) {
                return true;
            }
            String HARDCODE_URL = tj4.a.f365058a;
            kotlin.jvm.internal.o.f(HARDCODE_URL, "HARDCODE_URL");
            if (!wk5.i0.w(url, HARDCODE_URL, false)) {
                return true;
            }
        }
        return false;
    }

    public final Context Z() {
        Context activityContextIfHas = this.f171880a.getActivityContextIfHas();
        kotlin.jvm.internal.o.f(activityContextIfHas, "getActivityContextIfHas(...)");
        return activityContextIfHas;
    }

    public boolean Z0(String url) {
        kotlin.jvm.internal.o.g(url, "url");
        return true;
    }

    public com.tencent.mm.plugin.webview.permission.d a() {
        return P();
    }

    public String a0() {
        return wk5.n0.K(this.F) ? this.E : this.F;
    }

    public final synchronized void a1(Iterable iterable, Set set, String str) {
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            oh5.l lVar = (oh5.l) it.next();
            BaseWebViewController$WebAction baseWebViewController$WebAction = (BaseWebViewController$WebAction) lVar.f319907d;
            di5.a aVar = (di5.a) lVar.f319908e;
            boolean zVerify = false;
            if (baseWebViewController$WebAction instanceof BaseWebViewController$PageAction) {
                if (str != null && ((BaseWebViewController$PageAction) baseWebViewController$WebAction).verify(str)) {
                    zVerify = true;
                }
            } else if (baseWebViewController$WebAction instanceof BaseWebViewController$ControllerAction) {
                zVerify = ((BaseWebViewController$ControllerAction) baseWebViewController$WebAction).verify();
            }
            if (zVerify) {
                com.tencent.mm.sdk.platformtools.m2.j(U(), "verify WebAction: " + kotlin.jvm.internal.i0.a(baseWebViewController$WebAction.getClass()).g() + " start", null);
                if (!baseWebViewController$WebAction.getKeep()) {
                    it.remove();
                }
                aVar.invoke();
                String strG = kotlin.jvm.internal.i0.a(baseWebViewController$WebAction.getClass()).g();
                if (strG == null) {
                    strG = "";
                }
                set.add(strG);
                U();
                kotlin.jvm.internal.i0.a(baseWebViewController$WebAction.getClass()).g();
            }
        }
    }

    @Override // com.tencent.mm.plugin.webview.permission.a
    public void b(int i16, String str, String str2) {
        if (str2 != null) {
            MMWebView mMWebView = this.f171880a;
            com.tencent.xweb.z0 settings = mMWebView.getSettings();
            if (settings != null) {
                settings.E(false);
            }
            mMWebView.loadData(str2, "text/html", ProtocolPackage.ServerEncoding);
        }
    }

    public final byte[] b0() {
        try {
            com.tencent.mm.plugin.webview.permission.d dVarP = P();
            String strA0 = a0();
            return dVarP.f(strA0 == null || wk5.n0.K(strA0) ? i() : a0()).toByteArray();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.s(U(), "saveLiveBarResp ex " + e16.getMessage(), null);
            return null;
        }
    }

    public boolean b1() {
        return false;
    }

    @Override // com.tencent.mm.plugin.webview.permission.a
    public void c(int i16, String reqUrl, int i17, int i18, String errMsg) {
        kotlin.jvm.internal.o.g(reqUrl, "reqUrl");
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        if (i16 == -1 || i16 == 0) {
            this.f171928y = null;
        }
        this.H = reqUrl;
        K(this.f171901k0, reqUrl);
        Iterator it = this.Y.iterator();
        while (it.hasNext()) {
            ((d3) it.next()).b(i16, reqUrl, i17, i18, errMsg);
        }
    }

    public final com.tencent.mm.sdk.platformtools.q3 c0() {
        return (com.tencent.mm.sdk.platformtools.q3) ((oh5.n) this.P).getValue();
    }

    public boolean c1() {
        return false;
    }

    @Override // com.tencent.mm.plugin.webview.permission.a
    public void d(int i16, String reqUrl) {
        kotlin.jvm.internal.o.g(reqUrl, "reqUrl");
        this.U.a("getA8KeyStart", System.currentTimeMillis());
        if (i16 != 5) {
            K(this.f171905m0, reqUrl);
        }
        if (kotlin.jvm.internal.o.b(this.F, reqUrl)) {
            return;
        }
        ((rd5.t0) rd5.t0.f344539d).B(new e0(this, i16, reqUrl));
    }

    public final Intent d0() {
        Intent intent = this.B;
        if (intent != null) {
            return intent;
        }
        kotlin.jvm.internal.o.o("intent");
        throw null;
    }

    public com.tencent.mm.plugin.webview.stub.v0 e0() {
        com.tencent.mm.plugin.webview.stub.v0 v0Var = this.A;
        if (v0Var != null) {
            return v0Var;
        }
        kotlin.jvm.internal.o.o("invoker");
        throw null;
    }

    @Override // com.tencent.mm.plugin.webview.permission.a
    public void f(int i16, String reqUrl) {
        kotlin.jvm.internal.o.g(reqUrl, "reqUrl");
        this.U.a("getA8KeyEnd", System.currentTimeMillis());
        Iterator it = this.Y.iterator();
        while (it.hasNext()) {
            ((d3) it.next()).a(i16, reqUrl);
        }
    }

    public final gj4.v2 f0() {
        return (gj4.v2) ((oh5.n) this.M).getValue();
    }

    public final gj4.m g0() {
        return (gj4.m) ((oh5.n) this.N).getValue();
    }

    public int getBinderID() {
        return V();
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x006a A[ORIG_RETURN, RETURN] */
    @Override // com.tencent.mm.plugin.webview.permission.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(int r7, boolean r8, java.lang.String r9, java.lang.String r10, java.lang.Object r11) {
        /*
            r6 = this;
            wq4.sz2 r11 = (wq4.sz2) r11
            java.lang.String r0 = "reqUrl"
            kotlin.jvm.internal.o.g(r9, r0)
            java.lang.String r0 = "fullUrl"
            kotlin.jvm.internal.o.g(r10, r0)
            java.lang.String r0 = "response"
            kotlin.jvm.internal.o.g(r11, r0)
            boolean r0 = r6.O(r10)
            if (r0 == 0) goto L29
            java.lang.String r8 = r6.U()
            java.lang.String r0 = "processGetA8Key qrcode, canLoadUrl fail, url = "
            java.lang.String r0 = r0.concat(r10)
            r1 = 0
            com.tencent.mm.sdk.platformtools.m2.f(r8, r0, r1)
            goto L41
        L29:
            java.util.concurrent.ConcurrentLinkedDeque r0 = r6.W
            java.util.Iterator r0 = r0.iterator()
        L2f:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L43
            java.lang.Object r1 = r0.next()
            com.tencent.mm.plugin.webview.core.g3 r1 = (com.tencent.mm.plugin.webview.core.g3) r1
            boolean r1 = r1.s(r7, r8, r9, r10)
            if (r1 == 0) goto L2f
        L41:
            r8 = 1
            goto L44
        L43:
            r8 = 0
        L44:
            if (r8 == 0) goto L47
            goto L6a
        L47:
            r6.U()
            java.util.Map r2 = r6.R
            r3 = 0
            r4 = 4
            r5 = 0
            r0 = r6
            r1 = r10
            yb0.m2.k(r0, r1, r2, r3, r4, r5)
            java.util.concurrent.ConcurrentLinkedDeque r8 = r6.Y
            java.util.Iterator r8 = r8.iterator()
        L5a:
            boolean r10 = r8.hasNext()
            if (r10 == 0) goto L6a
            java.lang.Object r10 = r8.next()
            com.tencent.mm.plugin.webview.core.d3 r10 = (com.tencent.mm.plugin.webview.core.d3) r10
            r10.q(r7, r9, r11)
            goto L5a
        L6a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.core.q0.h(int, boolean, java.lang.String, java.lang.String, java.lang.Object):void");
    }

    public final vj4.m h0() {
        return (vj4.m) ((oh5.n) this.G0).getValue();
    }

    @Override // yb0.m2
    public String i() {
        try {
            return N0.a(d0());
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e(U(), String.valueOf(e16.getMessage()), null);
            E0();
            return "";
        }
    }

    public final g1 i0() {
        return (g1) ((oh5.n) this.V).getValue();
    }

    public abstract void j(Intent intent);

    public final int j0() {
        if (w0()) {
            return this.f171916s ? 2 : 1;
        }
        return 0;
    }

    public abstract int k0(String str);

    public final String l0() {
        com.tencent.mm.plugin.webview.permission.d dVarP = P();
        String strA0 = a0();
        return dVarP.p(strA0 == null || wk5.n0.K(strA0) ? i() : a0());
    }

    public final String m0() {
        return this.f171906n;
    }

    public final boolean n0() {
        return this.f171920u;
    }

    public Object o0(gj4.m jsapi) {
        kotlin.jvm.internal.o.g(jsapi, "jsapi");
        if (jsapi.F == null) {
            jsapi.F = new gj4.b3();
        }
        gj4.b3 b3Var = jsapi.F;
        b3Var.getClass();
        b3Var.f247347a = jsapi;
        gj4.b3 b3Var2 = jsapi.F;
        kotlin.jvm.internal.o.f(b3Var2, "getWebTransApi(...)");
        return b3Var2;
    }

    public final synchronized boolean p0(int i16) {
        return this.A0.contains(Integer.valueOf(i16));
    }

    @Override // com.tencent.xweb.h1
    public void q(WebView webView, int i16, String str, String str2) {
        if (eo.h.c(23)) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j(U(), "WebView-Trace onReceivedError-old#" + V() + ", errCode:" + i16 + ", description:" + str + ", failingUrl:" + str2, null);
        if (!p0(this.f171893g0)) {
            com.tencent.mm.sdk.platformtools.m2.j(U(), "onReceivedError, intent not ready", null);
            return;
        }
        if (p0(this.f171891f0)) {
            g1 g1VarI0 = i0();
            String strW = W(a0());
            MMWebView mMWebView = this.f171880a;
            g1VarI0.c(i16, str, str2, strW, mMWebView == null ? 0 : mMWebView.isXWalkKernel() ? 2 : 3, j0(), true);
        }
        for (n1 n1Var : this.X) {
            if (x0()) {
                n1Var.i(webView, i16, str, str2);
            }
        }
    }

    public void q0() {
        synchronized (this) {
            com.tencent.mm.sdk.platformtools.m2.j(U(), "resetActions", null);
            this.A0.clear();
            this.C0.clear();
            this.f171927x0.clear();
            this.f171931z0.clear();
            this.B0.clear();
            this.f171929y0.clear();
            try {
                System.currentTimeMillis();
                for (e eVar : T()) {
                    BaseWebViewController$WebAction baseWebViewController$WebAction = eVar.f171788a;
                    baseWebViewController$WebAction.setController(this);
                    if (baseWebViewController$WebAction instanceof BaseWebViewController$ControllerAction) {
                        this.f171927x0.add(new oh5.l(baseWebViewController$WebAction, eVar.f171789b));
                    } else if (baseWebViewController$WebAction instanceof BaseWebViewController$PageAction) {
                        this.f171929y0.add(new oh5.l(baseWebViewController$WebAction, eVar.f171789b));
                    }
                }
                U();
                System.currentTimeMillis();
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.j(U(), "resetActions ex" + e16.getMessage(), null);
            }
        }
        J(this.f171889e0);
        this.f171880a.D.add(new d(this));
        gj4.m mVarG0 = g0();
        mVarG0.getClass();
        mVarG0.f247437o = this;
        int iV = V();
        gk4.b bVar = mVarG0.A;
        bVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewExtEventHandler", "setWebViewId: " + iV, null);
        bVar.f247932a = iV;
        mVarG0.f247442t = mVarG0.f247437o.V();
    }

    @Override // com.tencent.xweb.h1
    public void r(WebView webView, com.tencent.xweb.x0 x0Var, com.tencent.xweb.w0 w0Var) {
        if (x0Var == null || w0Var == null || eo.h.a(23)) {
            return;
        }
        int iB = w0Var.b();
        CharSequence charSequenceA = w0Var.a();
        String string = charSequenceA != null ? charSequenceA.toString() : null;
        Uri url = x0Var.getUrl();
        String string2 = url != null ? url.toString() : null;
        com.tencent.mm.sdk.platformtools.m2.j(U(), "WebView-Trace onReceivedError#" + V() + ", errCode:" + iB + ", description:" + string + ", failingUrl:" + string2, null);
        if (!p0(this.f171893g0)) {
            com.tencent.mm.sdk.platformtools.m2.j(U(), "onReceivedError, intent not ready", null);
            return;
        }
        if (p0(this.f171891f0)) {
            g1 g1VarI0 = i0();
            String strW = W(a0());
            MMWebView mMWebView = this.f171880a;
            g1VarI0.c(iB, string, string2, strW, mMWebView == null ? 0 : mMWebView.isXWalkKernel() ? 2 : 3, j0(), x0Var.isForMainFrame());
        }
        for (n1 n1Var : this.X) {
            if (x0()) {
                n1Var.j(webView, x0Var, w0Var);
            }
        }
    }

    public abstract void r0();

    @Override // com.tencent.xweb.h1
    public void s(WebView webView, com.tencent.xweb.u handler, String str, String str2) {
        kotlin.jvm.internal.o.g(handler, "handler");
        handler.cancel();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.B(155L, 35L, 1L);
    }

    public final void s0(String url) {
        kotlin.jvm.internal.o.g(url, "url");
        try {
            if (e0().da()) {
                l9 l9Var = (l9) bv4.n0.c(l9.class);
                Context contextZ = Z();
                com.tencent.mm.plugin.webview.stub.v0 v0VarE0 = e0();
                ((vi4.v0) l9Var).getClass();
                z0(vk4.b0.b(contextZ, v0VarE0, url));
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.s(U(), "initFont, ex = " + e16.getMessage(), null);
        }
    }

    @Override // com.tencent.xweb.h1
    public void t(WebView webView, com.tencent.xweb.x0 x0Var, com.tencent.xweb.y0 y0Var) {
        String strU = U();
        StringBuilder sb6 = new StringBuilder("WebView-Trace onReceivedHttpError#");
        sb6.append(V());
        sb6.append(", errCode:");
        sb6.append(y0Var != null ? Integer.valueOf(y0Var.f204625c) : null);
        sb6.append(", description:");
        sb6.append(y0Var != null ? y0Var.f204626d : null);
        sb6.append(", failingUrl:");
        sb6.append(x0Var != null ? x0Var.getUrl() : null);
        com.tencent.mm.sdk.platformtools.m2.j(strU, sb6.toString(), null);
        if (!p0(this.f171893g0)) {
            com.tencent.mm.sdk.platformtools.m2.j(U(), "onReceivedHttpError, intent not ready", null);
            return;
        }
        if (p0(this.f171891f0)) {
            g1 g1VarI0 = i0();
            String strW = W(a0());
            MMWebView mMWebView = this.f171880a;
            int i16 = mMWebView == null ? 0 : mMWebView.isXWalkKernel() ? 2 : 3;
            int iJ0 = j0();
            if (g1VarI0.d() && x0Var != null) {
                ((rd5.t0) rd5.t0.f344539d).h(new d1(x0Var, g1VarI0, y0Var, strW, i16, iJ0), "MicroMsg.WebPageErrorMonitor");
            }
        }
        for (n1 n1Var : this.X) {
            if (x0()) {
                n1Var.k(webView, x0Var, y0Var);
            }
        }
    }

    public final void t0(Intent intent, long j16, long j17, boolean z16, String str) {
        if (str == null) {
            str = "";
        }
        vk4.k0 k0Var = this.U;
        k0Var.getClass();
        k0Var.f384029o = str;
        k0Var.f384030p = z16;
        String controllerId = String.valueOf(V());
        k0Var.getClass();
        kotlin.jvm.internal.o.g(controllerId, "controllerId");
        k0Var.f384035u = controllerId;
        k0Var.f384033s = j16;
        k0Var.f384036v = j17;
        k0Var.f384031q = j16 <= 0 ? vj4.n.f383540e : ((vg0.c) rg0.j1.p().a()).f381492e.f381487f - j16 > 0 ? vj4.n.f383541f : vj4.n.f383542g;
        k0Var.f384032r = vj4.s.b();
        k0Var.a("onCreate", k0Var.f384036v);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewPerformanceHelper", "initPerformanceHelper#" + controllerId + " start: " + j16 + ", create: " + j17 + ", reCreateUI: " + k0Var.f384030p + ", processBootType: " + k0Var.f384031q, null);
        k0Var.f384038x = intent != null ? intent.getIntExtra("KPageScene", 0) : 0;
        String stringExtra = intent != null ? intent.getStringExtra("KPageInfo") : null;
        String str2 = stringExtra != null ? stringExtra : "";
        k0Var.getClass();
        k0Var.f384037w = str2;
    }

    public abstract com.tencent.xweb.y0 u0(WebView webView, com.tencent.xweb.x0 x0Var, Bundle bundle);

    @Override // com.tencent.xweb.h1
    public boolean v(WebView webView, com.tencent.xweb.j0 j0Var) {
        z0 z0Var;
        if (!this.K0 && (z0Var = this.J0) != null) {
            wb wbVar = (wb) z0Var;
            WebViewUI webViewUI = wbVar.f176856a;
            if (webViewUI.X1 || webViewUI.W1 || webViewUI.isFinishing()) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewUI", "WebView-Trace RenderProcess has destroyed", null);
            } else if (wbVar.f176856a.isPaused()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "WebView-Trace RenderProcess has pause", null);
            } else {
                wbVar.f176856a.getClass();
                String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                if (!(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_web_view_render_recover, 0) == 1)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "WebView-Trace RenderProcess recover mode not enable", null);
                } else if (wbVar.f176856a.f173768i3) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewUI", "WebView-Trace RenderProcessGone, hasCallRenderProcessGone, return", null);
                } else {
                    com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                    g0Var.y(1009, x61.a1.CTRL_INDEX);
                    WebViewUI webViewUI2 = wbVar.f176856a;
                    webViewUI2.f173768i3 = true;
                    Bundle extras = webViewUI2.getIntent().getExtras();
                    if (extras.getBoolean("renderRecoverMode", false)) {
                        g0Var.y(1009, x61.b0.CTRL_INDEX);
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewUI", "WebView-Trace RenderProcessGone, will not open new page to recover", null);
                    } else {
                        g0Var.y(1009, x61.z0.CTRL_INDEX);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "WebView-Trace RenderProcessGone do , will not open new page to recover", null);
                        Intent intent = new Intent();
                        intent.putExtras(extras);
                        intent.putExtra("renderRecoverMode", true);
                        oq4.l.j(wbVar.f176856a, "webview", ".ui.tools.WebViewUI", intent, null);
                        rd5.u0 u0Var = rd5.t0.f344539d;
                        vb vbVar = new vb(wbVar);
                        rd5.t0 t0Var = (rd5.t0) u0Var;
                        t0Var.getClass();
                        t0Var.z(vbVar, 100L, false);
                    }
                }
            }
            this.K0 = true;
        }
        return true;
    }

    public final boolean v0() {
        return this.K || this.f171879J;
    }

    public boolean w0() {
        return p0(this.f171895h0) && kotlin.jvm.internal.o.b(this.C, this.E);
    }

    @Override // com.tencent.xweb.h1
    public final boolean x(WebView webview, int i16, String description, String failingUrl) {
        int i17;
        kotlin.jvm.internal.o.g(webview, "webview");
        kotlin.jvm.internal.o.g(description, "description");
        kotlin.jvm.internal.o.g(failingUrl, "failingUrl");
        com.tencent.mm.sdk.platformtools.m2.e(U(), "shouldInterceptLoadError, failingUrl = %s, errorCode = %d, desc = %s", failingUrl, Integer.valueOf(i16), description);
        String strW = W(a0());
        MMWebView mMWebView = this.f171880a;
        if (mMWebView == null) {
            i17 = 0;
        } else {
            i17 = mMWebView.isXWalkKernel() ? 2 : 3;
        }
        g1 g1VarI0 = i0();
        int iJ0 = j0();
        if (g1VarI0.d()) {
            ((rd5.t0) rd5.t0.f344539d).h(new b1(failingUrl, i16, g1VarI0, description, strW, i17, iJ0), "MicroMsg.WebPageErrorMonitor");
        }
        Iterator it = this.W.iterator();
        while (it.hasNext()) {
            if (((g3) it.next()).g(webview, i16, description, failingUrl)) {
                return true;
            }
        }
        return false;
    }

    public final synchronized boolean x0() {
        return this.C0.contains(kotlin.jvm.internal.i0.a(BaseWebViewController$Start.class).g());
    }

    @Override // com.tencent.xweb.h1
    public final com.tencent.xweb.y0 y(WebView webview, com.tencent.xweb.x0 request) {
        kotlin.jvm.internal.o.g(webview, "webview");
        kotlin.jvm.internal.o.g(request, "request");
        com.tencent.xweb.y0 y0VarU0 = u0(webview, request, null);
        return y0VarU0 == null ? super.y(webview, request) : y0VarU0;
    }

    public final boolean y0(String str) {
        Iterator it = ((Set) ((oh5.n) ((c3) this).f171752a1).getValue()).iterator();
        while (it.hasNext()) {
            if (ue.e.c(str, (String) it.next(), true)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.tencent.xweb.h1
    public final com.tencent.xweb.y0 z(WebView webview, com.tencent.xweb.x0 request, Bundle bundle) {
        kotlin.jvm.internal.o.g(webview, "webview");
        kotlin.jvm.internal.o.g(request, "request");
        com.tencent.xweb.y0 y0VarU0 = u0(webview, request, bundle);
        if (y0VarU0 == null) {
            return null;
        }
        return y0VarU0;
    }

    public void z0(int i16) {
        MMWebView mMWebView = this.f171880a;
        if ((mMWebView != null ? mMWebView.getSettings() : null) == null) {
            return;
        }
        if (i16 < 1) {
            i16 = 2;
        }
        com.tencent.mm.sdk.platformtools.m2.j(U(), "localSetFontSize, fontSize = " + i16, null);
        switch (i16) {
            case 1:
                mMWebView.getSettings().O(80);
                break;
            case 2:
                mMWebView.getSettings().O(100);
                break;
            case 3:
                mMWebView.getSettings().O(110);
                break;
            case 4:
                mMWebView.getSettings().O(112);
                break;
            case 5:
                mMWebView.getSettings().O(113);
                break;
            case 6:
                mMWebView.getSettings().O(140);
                break;
            case 7:
                mMWebView.getSettings().O(155);
                break;
            case 8:
                mMWebView.getSettings().O(165);
                break;
            default:
                mMWebView.getSettings().O(100);
                break;
        }
        int iF = mMWebView.getSettings().f();
        ij4.b bVar = this.f171902l;
        bVar.f270539g = i16;
        bVar.f270540h = iF;
    }
}
