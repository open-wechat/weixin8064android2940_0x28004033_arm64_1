package com.tencent.mm.plugin.appbrand.page;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.tencent.luggage.sdk.config.AppBrandSysConfigLU;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.appcache.WxaPkgWrappingInfo;
import com.tencent.mm.plugin.appbrand.appcache.WxaRuntimeModulePluginListMap;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import java.lang.reflect.Proxy;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;

/* loaded from: classes8.dex */
public abstract class a extends yd.a implements com.tencent.luggage.sdk.jsapi.component.o, db1.d {

    /* renamed from: f */
    public ViewGroup f81317f;

    /* renamed from: g */
    public za f81318g;

    /* renamed from: h */
    public boolean f81319h;

    /* renamed from: i */
    public boolean f81320i;

    /* renamed from: m */
    public String f81321m;

    /* renamed from: n */
    public i8 f81322n;

    /* renamed from: o */
    public cb f81323o;

    /* renamed from: p */
    public ba f81324p;

    /* renamed from: q */
    public uc f81325q;

    /* renamed from: r */
    public boolean f81326r;

    /* renamed from: s */
    public l f81327s;

    /* renamed from: t */
    public bb f81328t;

    /* renamed from: u */
    public i f81329u;

    /* renamed from: v */
    public hb f81330v;

    public a(com.tencent.luggage.sdk.jsapi.component.b bVar) {
        super(bVar);
        this.f81319h = false;
        this.f81320i = false;
    }

    public static int K(h21.f fVar, boolean z16, h21.f3 f3Var, boolean z17) {
        h21.f3 f3Var2 = h21.f3.TRANSPARENT;
        int i16 = 0;
        int iL = f3Var == f3Var2 ? 0 : z16 ? -15132391 : -1;
        try {
            iL = zc1.z.l(fVar.f258323h);
        } catch (Exception unused) {
        }
        if (f3Var != f3Var2 && !z17) {
            i16 = -16777216;
        }
        return i16 | iL;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.w6
    public void A(View view) {
        FrameLayout frameLayout = (FrameLayout) view;
        this.f81317f = frameLayout;
        frameLayout.addOnAttachStateChangeListener(new b(this));
        this.f81323o = new com.tencent.mm.plugin.appbrand.widget.input.s5((p5) F());
        if (this.f81318g == null) {
            ((com.tencent.luggage.sdk.jsapi.component.b) F()).N();
        }
        this.f81318g.f(I());
        this.f81318g.setFullscreenImpl(((com.tencent.luggage.sdk.jsapi.component.b) F()).Q0());
        this.f81318g.setOnScrollChangedListener(this.f81323o);
        this.f81318g.setWebViewLayoutListener(this.f81323o);
        ((com.tencent.mm.plugin.appbrand.widget.input.s5) this.f81323o).b(this.f81318g);
        if (c0()) {
            i8 i8Var = new i8(J() != null ? J().f70463d : I(), this.f81318g);
            this.f81322n = i8Var;
            i8Var.addView(((com.tencent.mm.plugin.appbrand.widget.input.s5) this.f81323o).f86394e);
            this.f81322n.setOnPullDownOffsetListener(this.f81323o);
            this.f81322n.setOnPullDownListener(new a$$a(this));
            this.f81317f.addView(this.f81322n);
        } else {
            this.f81322n = null;
            this.f81317f.addView(this.f81318g.getWrapperView());
            this.f81317f.addView(((com.tencent.mm.plugin.appbrand.widget.input.s5) this.f81323o).f86394e);
        }
        ba baVar = new ba(((com.tencent.mm.plugin.appbrand.widget.input.s5) this.f81323o).f86394e);
        this.f81324p = baVar;
        nb1.k kVarQ0 = ((com.tencent.luggage.sdk.jsapi.component.b) F()).Q0();
        baVar.f81398h = kVarQ0;
        kVarQ0.d(new s9(baVar));
    }

    @Override // db1.d
    public final za C(Context context) {
        if (context == null) {
            context = I();
        }
        this.f81318g = U(context);
        if (System.currentTimeMillis() % 1000 == 1 || vs4.c.a()) {
            com.tencent.mm.sdk.platformtools.m2.j("Luggage.AbstractMPPageViewRenderer", "do observeLongTask", null);
            this.f81318g.addJavascriptInterface(L(), "PageLongTaskReporter");
            this.f81326r = true;
        } else {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        }
        za zaVar = this.f81318g;
        l lVar = new l(this, context);
        this.f81327s = lVar;
        zaVar.addJavascriptInterface(lVar, "__deviceInfo");
        return this.f81318g;
    }

    public com.tencent.mm.plugin.appbrand.performance.v L() {
        return new f(this);
    }

    public final int M() {
        return ((com.tencent.luggage.sdk.jsapi.component.b) F()).getComponentId();
    }

    public final u2 N() {
        if (F() != null) {
            return ((com.tencent.luggage.sdk.jsapi.component.b) F()).W;
        }
        return null;
    }

    public final int O() {
        return ((com.tencent.luggage.sdk.jsapi.component.b) F()).M0();
    }

    public final i P(String str) {
        if (this.f81329u == null) {
            this.f81329u = V();
            this.f81330v = W();
            com.tencent.mm.sdk.platformtools.m2.j("Luggage.AbstractMPPageViewRenderer", "getInjectionMode created mode name = %s, appId = %s, reason = %s", this.f81329u.name(), H(), str);
        }
        return this.f81329u;
    }

    public final bb Q() {
        if (this.f81328t == null) {
            bb bbVarT = T();
            this.f81328t = bbVarT;
            if (bbVarT == null) {
                this.f81328t = new ib(this);
            }
        }
        return this.f81328t;
    }

    public final void R(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            com.tencent.mm.sdk.platformtools.m2.e("Luggage.AbstractMPPageViewRenderer", "[!]injectScript appId[%s] name[%s] url[%s] hash[%d] source EMPTY", H(), str, this.f81321m, Integer.valueOf(hashCode()));
            return;
        }
        com.tencent.luggage.sdk.jsapi.component.n nVar = new com.tencent.luggage.sdk.jsapi.component.n();
        nVar.f28882i = str;
        nVar.f28883j = str2;
        nVar.f28884k = str2.length();
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iF = jc1.l.f(H(), "public:inject", "\u4ee3\u7801\u6ce8\u5165-" + str);
        com.tencent.mm.sdk.platformtools.m2.j("Luggage.AbstractMPPageViewRenderer", "injectScript start, appId[%s] name[%s] url[%s] hash[%d]", H(), str, this.f81321m, Integer.valueOf(hashCode()));
        URL url = null;
        try {
            if (TextUtils.isEmpty(str)) {
                com.tencent.mm.sdk.platformtools.m2.s("Luggage.AbstractMPPageViewRenderer", "[!] injectScript, valid name is required, appId:%s, url:%s", H(), this.f81321m);
            } else {
                url = new URL("https", com.tencent.mm.sdk.platformtools.w9.a(R.string.fyj), str);
            }
        } catch (Exception unused) {
        }
        com.tencent.mm.plugin.appbrand.utils.d3.b(((com.tencent.luggage.sdk.jsapi.component.b) F()).getF139120e(), url, str2, new g(this, nVar, jCurrentTimeMillis, iF));
    }

    public final boolean S() {
        com.tencent.luggage.sdk.jsapi.component.b bVar = (com.tencent.luggage.sdk.jsapi.component.b) F();
        return bVar != null && bVar.isRunning();
    }

    public bb T() {
        return null;
    }

    public abstract za U(Context context);

    public i V() {
        return ((o5) ((com.tencent.luggage.sdk.jsapi.component.b) F()).b(o5.class)).a() ? new j(this, null) : new k(this, null);
    }

    public hb W() {
        WxaRuntimeModulePluginListMap wxaRuntimeModulePluginListMap;
        com.tencent.mm.plugin.appbrand.jsapi.l lVarF = F();
        kotlin.jvm.internal.o.d(lVarF);
        WxaPkgWrappingInfo wxaPkgWrappingInfo = ((AppBrandSysConfigLU) ((com.tencent.luggage.sdk.jsapi.component.b) lVarF).b(AppBrandSysConfigLU.class)).f258277r;
        if (((wxaPkgWrappingInfo == null || (wxaRuntimeModulePluginListMap = wxaPkgWrappingInfo.f71041i) == null) ? 0 : wxaRuntimeModulePluginListMap.f71043d.size()) <= 0) {
            return new gb();
        }
        WxaRuntimeModulePluginListMap wxaRuntimeModulePluginListMap2 = wxaPkgWrappingInfo.f71041i;
        kotlin.jvm.internal.o.d(wxaRuntimeModulePluginListMap2);
        return new fb(this, wxaRuntimeModulePluginListMap2);
    }

    public void X(String str) {
        ((com.tencent.luggage.sdk.jsapi.component.b) F()).y1(str);
    }

    public void Y() {
        ((com.tencent.luggage.sdk.jsapi.component.b) F()).Y();
    }

    public final void Z(s6 s6Var) {
        com.tencent.luggage.sdk.jsapi.component.b bVar = (com.tencent.luggage.sdk.jsapi.component.b) F();
        if (!bVar.isRunning() || bVar.getRuntime() == null) {
            return;
        }
        g3 g3VarD0 = bVar.getRuntime().d0();
        synchronized (g3VarD0.f81555o) {
            g3VarD0.f81558r.push(s6Var);
        }
    }

    public boolean a(int i16, String str) {
        return false;
    }

    public void a0(com.tencent.luggage.sdk.jsapi.component.n nVar, boolean z16, long j16, long j17, Object obj) {
    }

    public boolean b0(qd qdVar) {
        return (F() == null || !((com.tencent.luggage.sdk.jsapi.component.b) F()).Z) && ((com.tencent.luggage.sdk.jsapi.component.b) F()).T1().a0().n() != h21.f3.TRANSPARENT && qd.AUTO_RE_LAUNCH == qdVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.w6
    public View c(LayoutInflater layoutInflater) {
        return new FrameLayout(layoutInflater.getContext().getApplicationContext());
    }

    public boolean c0() {
        return true;
    }

    @Override // db1.d
    public boolean d(String str, String str2, int[] iArr) {
        return false;
    }

    @Override // db1.d
    public boolean e(String str, String str2, int i16) {
        return false;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.w6
    public boolean f() {
        if (TextUtils.isEmpty(this.f81321m)) {
            this.f81321m = ((com.tencent.luggage.sdk.jsapi.component.b) F()).e1();
            ((com.tencent.luggage.sdk.jsapi.component.b) F()).f1();
        } else {
            String str = this.f81321m;
            String strE1 = ((com.tencent.luggage.sdk.jsapi.component.b) F()).e1();
            if ((str != null || strE1 != null) && (str == null || !str.equals(strE1))) {
                throw new nh5.d(null, str, strE1);
            }
        }
        return !((com.tencent.luggage.sdk.jsapi.component.b) F()).d0().c(this.f81321m, true);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.w6
    public final ba getCustomViewContainer() {
        return this.f81324p;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.w6
    public final cb j() {
        return this.f81323o;
    }

    public boolean k(String str, qd qdVar) {
        this.f81321m = ((com.tencent.luggage.sdk.jsapi.component.b) F()).e1();
        ((com.tencent.luggage.sdk.jsapi.component.b) F()).f1();
        if (c0()) {
            i8 i8Var = this.f81322n;
            Objects.requireNonNull(i8Var);
            G(db1.h.class, new e(this, (p5) F(), i8Var));
        }
        this.f81324p.v(new c(this));
        ((com.tencent.luggage.sdk.jsapi.component.b) F()).z0(qdVar);
        if (S()) {
            Objects.requireNonNull((com.tencent.luggage.sdk.jsapi.component.b) F());
            Objects.requireNonNull(((com.tencent.luggage.sdk.jsapi.component.b) F()).W0());
            Objects.requireNonNull(((com.tencent.luggage.sdk.jsapi.component.b) F()).T1());
            this.f81318g.setBackgroundColor(K(((com.tencent.luggage.sdk.jsapi.component.b) F()).W0(), ((com.tencent.luggage.sdk.jsapi.component.b) F()).T1().P().g(), ((com.tencent.luggage.sdk.jsapi.component.b) F()).T1().a0().n(), false));
        }
        mb mbVar = new mb((p5) F());
        G(db1.a.class, mbVar);
        rd1.b bVar = mbVar.f81788a.H;
        kotlin.jvm.internal.o.f(bVar, "getActionBar(...)");
        mbVar.a(bVar);
        if (f()) {
            com.tencent.mm.sdk.platformtools.m2.e("Luggage.AbstractMPPageViewRenderer", "Empty page content, appId[%s] url[%s], abort inject", H(), str);
            X(str);
            return false;
        }
        if (b0(qdVar)) {
            this.f81325q = new uc(J().f70463d, (p5) F());
        }
        Y();
        if (!this.f81319h) {
            try {
                P("injectAppSharedPageFrameScript").d();
                this.f81319h = true;
            } catch (com.tencent.mm.plugin.appbrand.appcache.f6 unused) {
            }
        }
        String str2 = this.f81321m;
        try {
            P(String.format(Locale.ENGLISH, "injectModuleSharedPageFrameScript(%s)", str2)).a(str2);
        } catch (com.tencent.mm.plugin.appbrand.appcache.f6 unused2) {
            com.tencent.mm.sdk.platformtools.m2.e("Luggage.AbstractMPPageViewRenderer", "injectModuleSharedPageFrameScript appId[%s] path[%s] ScriptNotFoundException", H(), str2);
        }
        String str3 = this.f81321m;
        try {
            P(String.format(Locale.ENGLISH, "injectPageScript(%s)", str3)).b(str3);
        } catch (com.tencent.mm.plugin.appbrand.appcache.f6 unused3) {
            com.tencent.mm.sdk.platformtools.m2.e("Luggage.AbstractMPPageViewRenderer", "injectPageScript appId[%s] url[%s] ScriptNotFoundException", H(), str3);
        }
        return true;
    }

    @Override // yd.a, com.tencent.mm.plugin.appbrand.page.w6
    public void l() {
        super.l();
        this.f81318g.c();
    }

    @Override // yd.a, com.tencent.mm.plugin.appbrand.page.w6
    public void n() {
        super.n();
        this.f81323o.l(this.f81318g);
        this.f81318g.destroy();
        this.f81318g = null;
        this.f81317f.removeAllViewsInLayout();
        i8 i8Var = this.f81322n;
        if (i8Var != null) {
            i8Var.removeAllViewsInLayout();
            this.f81322n = null;
        }
        this.f81323o = null;
    }

    @Override // yd.a, com.tencent.mm.plugin.appbrand.page.w6
    public void o() {
        uc ucVar;
        com.tencent.mm.sdk.platformtools.m2.j("Luggage.AbstractMPPageViewRenderer", "dispatchForeground appId:%s, url:%s, mIsPageReady:%b", H(), this.f81321m, Boolean.valueOf(this.f81320i));
        super.o();
        this.f81318g.b();
        ((com.tencent.luggage.sdk.jsapi.component.b) F()).Y1();
        if (this.f81320i || (ucVar = this.f81325q) == null) {
            return;
        }
        FrameLayout frameLayout = (FrameLayout) this.f81317f;
        if (ucVar.getParent() != frameLayout) {
            View view = ((com.tencent.luggage.sdk.jsapi.component.b) F()).H.f344374q;
            boolean z16 = view != null && view.getVisibility() == 0;
            ((com.tencent.luggage.sdk.jsapi.component.b) F()).H.setLoadingIconVisibility(true);
            ((com.tencent.luggage.sdk.jsapi.component.b) F()).H.setNavLoadingIconVisibilityResetListener(this.f81325q);
            uc ucVar2 = this.f81325q;
            ucVar2.f82049g = z16;
            if (ucVar2.getParent() instanceof ViewGroup) {
                ((ViewGroup) this.f81325q.getParent()).removeView(this.f81325q);
            }
            frameLayout.addView(this.f81325q, new FrameLayout.LayoutParams(-1, -1));
        }
        uc ucVar3 = this.f81325q;
        Context contextI = I();
        rd1.l lVar = ucVar3.f82047e;
        if (lVar != null) {
            lVar.G(contextI);
        }
        this.f81325q.b();
        this.f81325q.bringToFront();
        com.tencent.mm.sdk.platformtools.m2.j("Luggage.AbstractMPPageViewRenderer", "revealWaitingReadyCover appId:%s, url:%s", H(), this.f81321m);
    }

    public Map p() {
        sd.a aVar = new sd.a();
        aVar.a(new com.tencent.mm.plugin.appbrand.jsapi.e9());
        aVar.a(new m51.v());
        aVar.a(new m51.e());
        aVar.a(new m51.c());
        aVar.a(new m51.x());
        aVar.a(new m51.n());
        aVar.a(new m51.i());
        aVar.a(new m51.y());
        aVar.a(new m51.k());
        aVar.a(new m51.m());
        aVar.a(new x61.f0());
        aVar.a(new x61.g0());
        aVar.a(new x61.d0());
        aVar.a(new x61.a0());
        aVar.a(new j61.n());
        aVar.a(new j61.f0());
        aVar.a(new j61.e0());
        aVar.a(new com.tencent.mm.plugin.appbrand.jsapi.xd());
        aVar.a(new com.tencent.mm.plugin.appbrand.jsapi.picker.l());
        aVar.a(new com.tencent.mm.plugin.appbrand.jsapi.picker.z());
        aVar.a(new j61.d());
        aVar.a(new com.tencent.mm.plugin.appbrand.jsapi.e6());
        aVar.a(new com.tencent.mm.plugin.appbrand.jsapi.video.jsapi.a());
        aVar.a(new com.tencent.mm.plugin.appbrand.jsapi.video.jsapi.m());
        aVar.a(new com.tencent.mm.plugin.appbrand.jsapi.video.jsapi.l());
        aVar.a(new com.tencent.mm.plugin.appbrand.jsapi.video.jsapi.h());
        aVar.a(new com.tencent.mm.plugin.appbrand.jsapi.video.jsapi.g());
        aVar.a(new com.tencent.mm.plugin.appbrand.jsapi.video.jsapi.j());
        aVar.a(new r41.m());
        aVar.a(new r41.p());
        aVar.a(new r41.w());
        aVar.a(new r41.y());
        aVar.a(new j61.c());
        aVar.a(new y31.m0());
        aVar.a(new y31.a1());
        aVar.a(new y31.g());
        aVar.a(new y31.y0());
        aVar.a(new com.tencent.mm.plugin.appbrand.jsapi.zd());
        aVar.a(new x61.a1());
        aVar.a(new x41.b());
        aVar.a(new x41.g());
        aVar.a(new x41.c());
        aVar.a(new y31.j0());
        aVar.a(new com.tencent.mm.plugin.appbrand.jsapi.picker.y());
        aVar.a(new com.tencent.mm.plugin.appbrand.jsapi.picker.c0());
        aVar.a(new com.tencent.mm.plugin.appbrand.jsapi.yd());
        aVar.a(new com.tencent.mm.plugin.appbrand.jsapi.coverview.e0());
        aVar.a(new com.tencent.mm.plugin.appbrand.jsapi.coverview.p0());
        aVar.a(new com.tencent.mm.plugin.appbrand.jsapi.coverview.k0());
        aVar.a(new com.tencent.mm.plugin.appbrand.jsapi.coverview.u());
        aVar.a(new com.tencent.mm.plugin.appbrand.jsapi.coverview.m0());
        aVar.a(new com.tencent.mm.plugin.appbrand.jsapi.coverview.i0());
        aVar.a(new p41.k0());
        aVar.a(new p41.t0());
        aVar.a(new p41.s0());
        aVar.a(new com.tencent.mm.plugin.appbrand.debugger.l0());
        aVar.a(new com.tencent.mm.plugin.appbrand.jsapi.coverview.n());
        aVar.a(new j61.p0());
        aVar.a(new com.tencent.mm.plugin.appbrand.jsapi.coverview.x());
        aVar.a(new com.tencent.mm.plugin.appbrand.jsapi.coverview.o0());
        aVar.a(new com.tencent.mm.plugin.appbrand.jsapi.coverview.j0());
        aVar.a(new j61.h1());
        aVar.a(new j61.b1());
        aVar.a(new j61.a2());
        aVar.a(new j61.j());
        aVar.a(new j61.r0());
        aVar.a(new j61.q0());
        ArrayList arrayList = (ArrayList) q51.h2.a();
        if (arrayList.size() > 0) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                aVar.a((com.tencent.mm.plugin.appbrand.jsapi.j0) it.next());
            }
        }
        aVar.a(new z61.g());
        aVar.a(new z61.c());
        aVar.a(new j61.y1());
        aVar.a(new j61.h());
        aVar.a(new z61.i());
        aVar.a(new z61.f());
        aVar.a(new com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.s());
        aVar.a(new com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.n());
        aVar.a(new j61.f1());
        aVar.a(new com.tencent.mm.plugin.appbrand.jsapi.storage.l());
        aVar.a(new com.tencent.mm.plugin.appbrand.jsapi.storage.z());
        aVar.a(new com.tencent.mm.plugin.appbrand.jsapi.storage.e0());
        aVar.a(new com.tencent.mm.plugin.appbrand.jsapi.storage.m());
        aVar.a(new x61.b0());
        aVar.a(new x61.w0());
        aVar.a(new x61.j0());
        aVar.a(new x61.x0());
        aVar.a(new j61.h2());
        aVar.a(new q61.b());
        aVar.a(new com.tencent.mm.plugin.appbrand.jsapi.file.r0());
        aVar.a(new j61.j2());
        aVar.a(new j61.i1());
        aVar.a(new j61.h0());
        aVar.a(new com.tencent.mm.plugin.appbrand.jsapi.c6());
        aVar.a(new com.tencent.mm.plugin.appbrand.jsapi.d6());
        aVar.a(new com.tencent.mm.plugin.appbrand.jsapi.webrtc.i());
        aVar.a(new com.tencent.mm.plugin.appbrand.jsapi.webrtc.v());
        aVar.a(new com.tencent.mm.plugin.appbrand.jsapi.webrtc.n());
        aVar.a(new com.tencent.mm.plugin.appbrand.jsapi.file.v0());
        return aVar.f354809a;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.w6
    public RelativeLayout.LayoutParams r(View view, View view2) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        if (view2 != null) {
            if (view2.getId() == -1) {
                view2.setId(R.id.yr);
            }
            layoutParams.addRule(2, view2.getId());
        }
        return layoutParams;
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.a
    public Object s(Class cls) {
        return ICommLibReader.class.equals(cls) ? cls.cast(((com.tencent.luggage.sdk.jsapi.component.b) F()).z()) : cls.isInstance(this) ? cls.cast(this) : super.s(cls);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.w6
    public boolean u() {
        return false;
    }

    @Override // yd.a, com.tencent.mm.plugin.appbrand.page.w6
    public void x() {
        G(db1.e.class, new wb((p5) F()));
        G(db1.j.class, new tc((p5) F()));
        G(db1.h.class, (db1.h) Proxy.newProxyInstance(db1.h.class.getClassLoader(), new Class[]{db1.h.class}, new h()));
        p5 pv5 = (p5) F();
        kotlin.jvm.internal.o.g(pv5, "pv");
        yd.b bVar = new yd.b(pv5, null);
        pv5.A(bVar);
        pv5.x(bVar);
        pv5.f(bVar);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.w6
    public void z() {
        com.tencent.mm.sdk.platformtools.m2.j("Luggage.AbstractMPPageViewRenderer", "dispatchPageReady appId:%s, url:%s", H(), this.f81321m);
        this.f81320i = true;
        uc ucVar = this.f81325q;
        if (ucVar != null) {
            ucVar.setVisibility(8);
            uc ucVar2 = this.f81325q;
            WeakHashMap weakHashMap = g4.o1.f235921a;
            if (g4.a1.b(ucVar2)) {
                ((com.tencent.luggage.sdk.jsapi.component.b) F()).H.setNavLoadingIconVisibilityResetListener(null);
                ((com.tencent.luggage.sdk.jsapi.component.b) F()).H.setLoadingIconVisibility(this.f81325q.f82049g);
                ((ViewGroup) this.f81325q.getParent()).removeView(this.f81325q);
                com.tencent.mm.sdk.platformtools.m2.j("Luggage.AbstractMPPageViewRenderer", "dismissWaitingReadyCover appId:%s, url:%s", H(), this.f81321m);
            }
            uc ucVar3 = this.f81325q;
            ucVar3.removeAllViews();
            rd1.b bVar = ucVar3.f82048f;
            if (bVar != null) {
                bVar.g();
            }
            this.f81325q = null;
        }
    }
}
