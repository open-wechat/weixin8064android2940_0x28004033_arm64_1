package com.tencent.mm.plugin.appbrand.pip;

import android.graphics.Point;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.page.za;
import com.tencent.mm.plugin.appbrand.utils.y3;
import com.tencent.mm.plugin.appbrand.widget.AppBrandPipContainerView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class i {
    public int A;
    public int B;
    public int C;
    public int D;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public int R;

    /* renamed from: b, reason: collision with root package name */
    public final p5 f82376b;

    /* renamed from: c, reason: collision with root package name */
    public final AppBrandPipContainerView f82377c;

    /* renamed from: d, reason: collision with root package name */
    public final View f82378d;

    /* renamed from: e, reason: collision with root package name */
    public final l61.j f82379e;

    /* renamed from: f, reason: collision with root package name */
    public final l61.o f82380f;

    /* renamed from: g, reason: collision with root package name */
    public final y3 f82381g;

    /* renamed from: j, reason: collision with root package name */
    public int f82384j;

    /* renamed from: k, reason: collision with root package name */
    public int f82385k;

    /* renamed from: m, reason: collision with root package name */
    public int f82387m;

    /* renamed from: n, reason: collision with root package name */
    public int f82388n;

    /* renamed from: o, reason: collision with root package name */
    public int f82389o;

    /* renamed from: p, reason: collision with root package name */
    public int f82390p;

    /* renamed from: q, reason: collision with root package name */
    public int f82391q;

    /* renamed from: r, reason: collision with root package name */
    public int f82392r;

    /* renamed from: s, reason: collision with root package name */
    public int f82393s;

    /* renamed from: t, reason: collision with root package name */
    public int f82394t;

    /* renamed from: u, reason: collision with root package name */
    public int f82395u;

    /* renamed from: v, reason: collision with root package name */
    public int f82396v;

    /* renamed from: w, reason: collision with root package name */
    public int f82397w;

    /* renamed from: x, reason: collision with root package name */
    public int f82398x;

    /* renamed from: y, reason: collision with root package name */
    public int f82399y;

    /* renamed from: z, reason: collision with root package name */
    public int f82400z;

    /* renamed from: a, reason: collision with root package name */
    public final String f82375a = "MicroMsg.AppBrand.AppBrandPipContainerOnPageSwitchHandler#" + hashCode();

    /* renamed from: h, reason: collision with root package name */
    public volatile boolean f82382h = false;

    /* renamed from: i, reason: collision with root package name */
    public volatile boolean f82383i = false;

    /* renamed from: l, reason: collision with root package name */
    public h f82386l = null;
    public final int E = AppBrandPipContainerView.f85721l1;
    public final int F = AppBrandPipContainerView.f85730y0;
    public final int G = AppBrandPipContainerView.f85723p1;
    public final int H = AppBrandPipContainerView.f85724q1;
    public final int I = AppBrandPipContainerView.f85725r1;

    /* renamed from: J, reason: collision with root package name */
    public final int f82374J = AppBrandPipContainerView.f85726s1;

    public i(p5 p5Var, AppBrandPipContainerView appBrandPipContainerView, View view, l61.j jVar, l61.o oVar, y3 y3Var) {
        this.f82376b = p5Var;
        this.f82377c = appBrandPipContainerView;
        this.f82378d = view;
        this.f82379e = jVar;
        this.f82380f = oVar;
        this.f82381g = y3Var;
    }

    public final void a(float f16, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29, int i36, int i37, int i38, int i39) {
        float f17 = f16 / 100.0f;
        int i46 = (int) (i28 * f17);
        int i47 = (int) (i29 * f17);
        int i48 = (int) (i36 * f17);
        int i49 = (int) (i37 * f17);
        int i56 = (int) (i38 * f17);
        int i57 = (int) (f17 * i39);
        AppBrandPipContainerView appBrandPipContainerView = this.f82377c;
        ViewGroup.LayoutParams layoutParams = appBrandPipContainerView.getLayoutParams();
        layoutParams.width = (i46 * 2) + i26;
        layoutParams.height = i27 + i47 + i48;
        appBrandPipContainerView.setLayoutParams(layoutParams);
        appBrandPipContainerView.setX(i18 + ((i16 - r7) / 2));
        appBrandPipContainerView.setY(i19 + ((i17 - r8) / 2));
        View view = this.f82378d;
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        layoutParams2.width = i26;
        layoutParams2.height = i27;
        view.setLayoutParams(layoutParams2);
        this.f82377c.m(i26, i46, i47, i48, i49, i56, i57);
    }

    public final Point b() {
        za zaVar = this.f82376b.L;
        String str = this.f82375a;
        if (zaVar == null) {
            m2.s(str, "calculateWebView2PipContainerParentOffset, null == appBrandWebView", null);
            return null;
        }
        View contentView = zaVar.getContentView();
        if (contentView == null) {
            m2.s(str, "calculateWebView2PipContainerParentOffset, null == webView", null);
            return null;
        }
        ViewParent parent = this.f82377c.getParent();
        if (!(parent instanceof ViewGroup)) {
            m2.s(str, "calculateWebView2PipContainerParentOffset, viewParent is not ViewGroup", null);
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) parent;
        this.f82384j = viewGroup.getWidth();
        this.f82385k = viewGroup.getHeight();
        ViewParent parent2 = contentView.getParent();
        int x16 = 0;
        int y16 = 0;
        while (parent2 != null) {
            if (!(parent2 instanceof ViewGroup)) {
                m2.s(str, "calculateWebView2PipContainerParentOffset, parent is not ViewGroup", null);
                return null;
            }
            x16 = (int) (x16 + contentView.getX());
            y16 = (int) (y16 + contentView.getY());
            if (parent2 == viewGroup) {
                return new Point(x16, y16);
            }
            contentView = parent2;
            parent2 = contentView.getParent();
        }
        return null;
    }

    public void c() {
        m2.j(this.f82375a, "handleVideoPage2PipEnd", null);
        if (!this.f82382h) {
            d(false);
        }
        a(100.0f, this.f82399y, this.f82400z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, this.I, this.f82374J);
    }

    public final boolean d(boolean z16) {
        l61.o oVar = this.f82380f;
        int videoWidth = oVar.getVideoWidth();
        int i16 = videoWidth == 0 ? -1 : videoWidth;
        int videoHeight = oVar.getVideoHeight();
        int i17 = videoHeight == 0 ? -1 : videoHeight;
        Point pointB = b();
        if (pointB == null) {
            m2.s(this.f82375a, "handleVideoPage2PipStart, null == webView2PipContainerParentOffset", null);
            return false;
        }
        Point point = new Point();
        f fVar = new f(this, point, pointB, i16, i17);
        l61.j jVar = this.f82379e;
        if (z16) {
            jVar.e(this.f82376b, new g(this, point, fVar));
            return true;
        }
        Point pointM = jVar.m();
        point.x = pointM.x;
        point.y = pointM.y;
        fVar.run();
        return true;
    }

    public void e(float f16) {
        if (!this.f82382h) {
            m2.s(this.f82375a, "handleVideoTransferProgress, false == mHandleStarted", null);
            return;
        }
        float f17 = f16 / 100.0f;
        this.K = this.f82387m + ((int) ((this.f82399y - r0) * f17));
        this.L = this.f82388n + ((int) ((this.f82400z - r2) * f17));
        this.M = this.f82389o + ((int) ((this.A - r2) * f17));
        this.N = this.f82390p + ((int) ((this.B - r2) * f17));
        this.O = this.f82391q + ((int) ((this.C - r2) * f17));
        this.P = this.f82392r + ((int) ((this.D - r3) * f17));
        this.Q = (int) Math.ceil((r0 - r2) * 0.5f);
        this.R = (int) Math.ceil((this.L - this.P) * 0.4f);
        a(f16, this.K, this.L, this.M, this.N, this.O, this.P, this.Q, this.R, (int) Math.ceil((this.L - this.P) * 0.6f), this.f82396v + ((int) ((this.H - r0) * f17)), this.f82397w + ((int) ((this.I - r0) * f17)), this.f82398x + ((int) (f17 * (this.f82374J - r0))));
    }
}
