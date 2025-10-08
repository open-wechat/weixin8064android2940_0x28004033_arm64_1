package com.tencent.mm.plugin.appbrand.pip;

import android.graphics.Point;
import android.view.KeyEvent;
import android.widget.LinearLayout;
import com.tencent.mm.plugin.appbrand.widget.AppBrandPipContainerView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class f implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Point f82357d;

    /* renamed from: e */
    public final /* synthetic */ Point f82358e;

    /* renamed from: f */
    public final /* synthetic */ int f82359f;

    /* renamed from: g */
    public final /* synthetic */ int f82360g;

    /* renamed from: h */
    public final /* synthetic */ i f82361h;

    public f(i iVar, Point point, Point point2, int i16, int i17) {
        this.f82361h = iVar;
        this.f82357d = point;
        this.f82358e = point2;
        this.f82359f = i16;
        this.f82360g = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f82361h.f82382h) {
            m2.j(this.f82361h.f82375a, "handleVideoPage2PipStart, true == mHandleStarted", null);
            return;
        }
        int iH = this.f82361h.f82379e.h();
        int iK = this.f82361h.f82379e.k();
        Point point = this.f82357d;
        int i16 = point.x;
        Point point2 = this.f82358e;
        m2.j(this.f82361h.f82375a, "handleVideoPage2PipStart, originVideoPosX: %d, originVideoPosY: %d", Integer.valueOf(i16 + point2.x), Integer.valueOf(point.y + point2.y));
        i iVar = this.f82361h;
        AppBrandPipContainerView appBrandPipContainerView = iVar.f82377c;
        Point point3 = this.f82357d;
        int i17 = point3.x;
        int i18 = point3.y;
        Point point4 = this.f82358e;
        if (iVar.f82386l == null) {
            iVar.f82386l = new h(iVar, null);
        }
        h hVar = iVar.f82386l;
        hVar.f82368a = i17;
        hVar.f82369b = i18;
        hVar.f82370c = point4;
        appBrandPipContainerView.a(hVar);
        i iVar2 = this.f82361h;
        int i19 = this.f82359f;
        int i26 = this.f82360g;
        iVar2.getClass();
        boolean z16 = false;
        if (!((-1 == i19 || -1 == i26) ? false : true) ? iH >= iK : i19 >= i26) {
            z16 = true;
        }
        if (z16) {
            iVar2.f82399y = AppBrandPipContainerView.K;
            iVar2.f82400z = AppBrandPipContainerView.L;
        } else {
            iVar2.f82399y = AppBrandPipContainerView.P;
            iVar2.f82400z = AppBrandPipContainerView.Q;
        }
        KeyEvent.Callback callback = iVar2.f82378d;
        if (callback instanceof l61.h) {
            l61.h hVar2 = (l61.h) callback;
            l61.g gVar = z16 ? l61.g.f296137d : l61.g.f296138e;
            af.q0 q0Var = (af.q0) hVar2;
            m2.j(q0Var.f2829g.f2832a, "onModeConfirmed, mode: " + gVar, null);
            if (l61.g.f296138e == gVar) {
                ((LinearLayout.LayoutParams) q0Var.f2826d.getLayoutParams()).weight = 75.0f;
                ((LinearLayout.LayoutParams) q0Var.f2828f.getLayoutParams()).weight = 75.0f;
                ((LinearLayout.LayoutParams) q0Var.f2827e.getLayoutParams()).weight = 48.0f;
            }
        }
        i iVar3 = this.f82361h;
        AppBrandPipContainerView appBrandPipContainerView2 = iVar3.f82377c;
        int i27 = iVar3.f82399y;
        int i28 = iVar3.f82400z;
        appBrandPipContainerView2.f85743r = appBrandPipContainerView2.k(appBrandPipContainerView2.f85743r, i27);
        appBrandPipContainerView2.o(appBrandPipContainerView2.f85744s, i28);
        m2.j("MicroMsg.AppBrand.AppBrandPipContainerView", "adjustStablePos, mStablePosX: " + appBrandPipContainerView2.f85743r + ", mStablePosY: " + appBrandPipContainerView2.f85744s, null);
        appBrandPipContainerView2.d(appBrandPipContainerView2.f85743r, appBrandPipContainerView2.f85744s);
        i iVar4 = this.f82361h;
        iVar4.a(0.0f, iVar4.f82387m, iVar4.f82388n, iVar4.f82389o, iVar4.f82390p, iVar4.f82391q, iVar4.f82392r, iVar4.f82393s, iVar4.f82394t, iVar4.f82395u, iVar4.f82396v, iVar4.f82397w, iVar4.f82398x);
        this.f82361h.f82382h = true;
        i iVar5 = this.f82361h;
        if (iVar5.f82381g != null) {
            m2.j(iVar5.f82375a, "handleVideoPage2PipStart, run afterStartTask", null);
            this.f82361h.f82381g.a();
        }
    }
}
