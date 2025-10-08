package com.tencent.mm.plugin.appbrand.pip;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime$$e;
import com.tencent.mm.plugin.appbrand.jsapi.media.p1;
import com.tencent.mm.plugin.appbrand.jsapi.media.t7;
import com.tencent.mm.plugin.appbrand.page.g3;
import com.tencent.mm.plugin.appbrand.page.u2;
import com.tencent.mm.plugin.appbrand.utils.y3;
import com.tencent.mm.plugin.appbrand.we;
import com.tencent.mm.plugin.appbrand.widget.AppBrandPipContainerView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z9;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public final class o0 {
    public t0 A;
    public s0 B;
    public k C;
    public volatile boolean D;

    /* renamed from: b, reason: collision with root package name */
    public final Context f82423b;

    /* renamed from: c, reason: collision with root package name */
    public final AppBrandRuntime f82424c;

    /* renamed from: d, reason: collision with root package name */
    public final g3 f82425d;

    /* renamed from: e, reason: collision with root package name */
    public final n0 f82426e;

    /* renamed from: y, reason: collision with root package name */
    public p1 f82446y;

    /* renamed from: z, reason: collision with root package name */
    public final t7 f82447z;

    /* renamed from: a, reason: collision with root package name */
    public final String f82422a = "MicroMsg.AppBrand.AppBrandPipManager#" + hashCode();

    /* renamed from: f, reason: collision with root package name */
    public AppBrandPipContainerView f82427f = null;

    /* renamed from: g, reason: collision with root package name */
    public volatile boolean f82428g = false;

    /* renamed from: h, reason: collision with root package name */
    public final Map f82429h = new ConcurrentHashMap();

    /* renamed from: i, reason: collision with root package name */
    public final Map f82430i = new ConcurrentHashMap();

    /* renamed from: j, reason: collision with root package name */
    public View f82431j = null;

    /* renamed from: k, reason: collision with root package name */
    public i f82432k = null;

    /* renamed from: l, reason: collision with root package name */
    public l61.l f82433l = null;

    /* renamed from: m, reason: collision with root package name */
    public String f82434m = null;

    /* renamed from: n, reason: collision with root package name */
    public u2 f82435n = null;

    /* renamed from: o, reason: collision with root package name */
    public boolean f82436o = true;

    /* renamed from: p, reason: collision with root package name */
    public c f82437p = null;

    /* renamed from: q, reason: collision with root package name */
    public l61.m f82438q = null;

    /* renamed from: r, reason: collision with root package name */
    public volatile boolean f82439r = false;

    /* renamed from: s, reason: collision with root package name */
    public boolean f82440s = false;

    /* renamed from: t, reason: collision with root package name */
    public volatile Integer f82441t = null;

    /* renamed from: u, reason: collision with root package name */
    public boolean f82442u = false;

    /* renamed from: v, reason: collision with root package name */
    public boolean f82443v = false;

    /* renamed from: w, reason: collision with root package name */
    public y3 f82444w = null;

    /* renamed from: x, reason: collision with root package name */
    public y3 f82445x = null;

    public o0(Context context, AppBrandRuntime appBrandRuntime, n0 n0Var) {
        this.f82446y = null;
        d0 d0Var = new d0(this);
        this.f82446y = new c0(this);
        this.f82447z = new t7(d0Var, this.f82446y);
        this.A = null;
        this.B = null;
        this.C = null;
        this.f82423b = context;
        this.f82424c = appBrandRuntime;
        this.f82425d = appBrandRuntime.d0();
        this.f82426e = n0Var;
        this.D = !appBrandRuntime.U;
    }

    public static boolean b(o0 o0Var) {
        Set set;
        Integer num = o0Var.f82441t;
        if (num != null) {
            return (((ConcurrentHashMap) o0Var.f82430i).isEmpty() || (set = (Set) ((ConcurrentHashMap) o0Var.f82430i).get(num)) == null || set.isEmpty()) ? false : true;
        }
        m2.s(o0Var.f82422a, "isVideoInPipVideoTargetPageViewPlaying, pipVideoTargetPageViewId is null", null);
        return false;
    }

    public static void c(o0 o0Var) {
        if (o0Var.m(false)) {
            o0Var.a("exitPip");
            m2.j(o0Var.f82422a, "exitPip, clearPipVideoRelated", null);
            o0Var.e(true, true);
        }
        AppBrandPipContainerView appBrandPipContainerView = o0Var.f82427f;
        if (appBrandPipContainerView != null) {
            appBrandPipContainerView.setVisibility(4);
        }
    }

    public static String k(u2 u2Var) {
        if (u2Var == null) {
            return "null";
        }
        return u2Var.getClass().getSimpleName() + "@" + u2Var.hashCode() + "(" + u2Var.getCurrentUrl() + ")";
    }

    public final void a(String str) {
        this.f82447z.a();
    }

    public final void d(int i16, String str, String str2) {
        Map map = this.f82430i;
        Set hashSet = (Set) ((ConcurrentHashMap) map).get(Integer.valueOf(i16));
        if (hashSet == null) {
            hashSet = new HashSet();
            ((ConcurrentHashMap) map).put(Integer.valueOf(i16), hashSet);
        }
        m2.j(this.f82422a, str2 + ", mPageView2VideosMap add " + str + " for " + i16, null);
        hashSet.add(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d2  */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.tencent.mm.plugin.appbrand.page.u2, com.tencent.mm.plugin.appbrand.pip.c] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e(boolean r21, boolean r22) {
        /*
            Method dump skipped, instructions count: 224
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.pip.o0.e(boolean, boolean):void");
    }

    public final void f() {
        t0 t0Var;
        if (this.f82427f == null || (t0Var = this.A) == null) {
            return;
        }
        if (this.B == null) {
            String appId = this.f82424c.f70470m;
            AppBrandPipContainerView pipContainerView = this.f82427f;
            ((u0) t0Var).getClass();
            kotlin.jvm.internal.o.g(appId, "appId");
            kotlin.jvm.internal.o.g(pipContainerView, "pipContainerView");
            this.B = new x0(appId, pipContainerView);
        }
        s0 s0Var = this.B;
        i0 i0Var = new i0(this);
        x0 x0Var = (x0) s0Var;
        x0Var.getClass();
        com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, new IPCString(x0Var.f82456a), z0.class, new v0(x0Var, i0Var));
    }

    public l g(int i16) {
        k kVar;
        m2.j(this.f82422a, "exitPip, viewId: " + i16, null);
        if (this.f82439r) {
            m2.s(this.f82422a, "exitPip when mPipClickProcessing, return", null);
            return l.f82408e;
        }
        String str = this.f82434m;
        if (str == null || !str.contains(String.valueOf(i16))) {
            return l.f82409f;
        }
        c cVar = this.f82437p;
        if (cVar != null && (kVar = this.C) != null) {
            ((p0) kVar).b(cVar.f82341i, n.EXIT_PIP_CALLED);
        }
        AppBrandPipContainerView appBrandPipContainerView = this.f82427f;
        if (appBrandPipContainerView != null) {
            appBrandPipContainerView.post(new g0(this));
        }
        return l.f82407d;
    }

    public final d h(int i16) {
        d dVar = (d) ((ConcurrentHashMap) this.f82429h).get(Integer.valueOf(i16));
        if (dVar != null) {
            return dVar;
        }
        m2.s(this.f82422a, "getPageScopedPipInfo, null == pageScopedPipInfo", null);
        return null;
    }

    public AppBrandPipContainerView i() {
        if (this.f82427f == null) {
            AppBrandPipContainerView appBrandPipContainerView = new AppBrandPipContainerView(this.f82423b, null);
            this.f82427f = appBrandPipContainerView;
            appBrandPipContainerView.setVisibility(4);
            this.f82427f.setOnCloseButtonClickListener(new e0(this));
            this.f82427f.setOnClickListener(new f0(this));
            AppBrandPipContainerView appBrandPipContainerView2 = this.f82427f;
            AppBrandRuntime appBrandRuntime = ((AppBrandRuntime$$e) this.f82426e).f70501a;
            appBrandRuntime.getClass();
            we.PipContainer.a(appBrandRuntime, appBrandPipContainerView2);
            ViewGroup.LayoutParams layoutParams = this.f82427f.getLayoutParams();
            layoutParams.width = AppBrandPipContainerView.K;
            layoutParams.height = AppBrandPipContainerView.L;
            this.f82427f.setLayoutParams(layoutParams);
            f();
        }
        return this.f82427f;
    }

    public final c j(int i16, String str) {
        d dVar = (d) ((ConcurrentHashMap) this.f82429h).get(Integer.valueOf(i16));
        if (dVar != null) {
            return (c) ((ConcurrentHashMap) dVar.f82351i).get(str);
        }
        m2.s(this.f82422a, "getPipVideoSession, null == pageScopedPipInfo", null);
        return null;
    }

    public final void l(int i16, String str, String str2) {
        Set set = (Set) ((ConcurrentHashMap) this.f82430i).get(Integer.valueOf(i16));
        if (set != null) {
            m2.j(this.f82422a, str2 + ", mPageView2VideosMap remove " + str + " for " + i16, null);
            set.remove(str);
        }
    }

    public final boolean m(boolean z16) {
        if (this.f82427f == null || this.f82433l == null || this.f82431j == null) {
            return false;
        }
        y3 y3Var = this.f82445x;
        if (y3Var != null) {
            y3Var.f85371g.set(0);
            y3Var.run();
            this.f82445x = null;
        }
        j0 j0Var = new j0(this);
        m2.j(this.f82422a, "transferFrom", null);
        if (!z16) {
            this.f82433l.d(this.f82431j, null);
            j0Var.run();
            return true;
        }
        l61.l lVar = this.f82433l;
        View view = this.f82431j;
        y3 y3Var2 = new y3(j0Var, 0, null);
        this.f82444w = y3Var2;
        lVar.d(view, y3Var2);
        return true;
    }
}
