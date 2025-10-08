package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.google.android.material.appbar.AppBarLayout;
import com.tencent.mm.plugin.finder.view.drawer.FinderDraggableLayout;
import com.tencent.mm.ui.vas.VASCommonFragment;
import java.util.Map;

/* loaded from: classes2.dex */
public final class ru implements bo2.b, pp2.n8 {

    /* renamed from: d, reason: collision with root package name */
    public final FragmentActivity f127686d;

    /* renamed from: e, reason: collision with root package name */
    public final int f127687e;

    /* renamed from: f, reason: collision with root package name */
    public VASCommonFragment f127688f;

    /* renamed from: g, reason: collision with root package name */
    public bo2.q f127689g;

    /* renamed from: h, reason: collision with root package name */
    public FrameLayout f127690h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f127691i;

    /* renamed from: m, reason: collision with root package name */
    public int f127692m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f127693n;

    /* renamed from: o, reason: collision with root package name */
    public final String f127694o;

    /* renamed from: p, reason: collision with root package name */
    public di5.a f127695p;

    /* renamed from: q, reason: collision with root package name */
    public di5.l f127696q;

    /* renamed from: r, reason: collision with root package name */
    public di5.p f127697r;

    /* renamed from: s, reason: collision with root package name */
    public di5.p f127698s;

    /* renamed from: t, reason: collision with root package name */
    public di5.a f127699t;

    /* renamed from: u, reason: collision with root package name */
    public String f127700u;

    /* renamed from: v, reason: collision with root package name */
    public final Rect f127701v;

    public ru(FragmentActivity context, int i16) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f127686d = context;
        this.f127687e = i16;
        pp2.l8 l8Var = pp2.l8.f329500d;
        this.f127694o = "FinderPoiDrawer";
        this.f127701v = new Rect();
    }

    @Override // pp2.n8
    public void A2(di5.q qVar) {
        com.tencent.mm.sdk.platformtools.m2.s(this.f127694o, "setOnDrawerTranslateProgressChange: ", null);
    }

    @Override // pp2.n8
    public void F4(di5.l lVar) {
        this.f127696q = lVar;
    }

    @Override // pp2.n8
    public boolean K3() throws Resources.NotFoundException {
        if (!this.f127693n) {
            bo2.q qVar = this.f127689g;
            float translation = qVar != null ? qVar.getTranslation() : 0.0f;
            bo2.q qVar2 = this.f127689g;
            if (translation < (qVar2 != null ? qVar2.getBorderPeek() : 0.0f)) {
                bo2.q qVar3 = this.f127689g;
                if (qVar3 != null) {
                    FinderDraggableLayout.b(qVar3, false, null, false, null, 14, null);
                }
                return true;
            }
        }
        return false;
    }

    @Override // pp2.n8
    public void L2(di5.a aVar) {
        this.f127699t = aVar;
    }

    @Override // bo2.b
    public Rect O1(bo2.q drawer) {
        com.tencent.mm.plugin.finder.activity.poi.uic.u0 u0Var;
        kotlin.jvm.internal.o.g(drawer, "drawer");
        VASCommonFragment vASCommonFragment = this.f127688f;
        Rect rect = this.f127701v;
        if (vASCommonFragment == null || (u0Var = (com.tencent.mm.plugin.finder.activity.poi.uic.u0) d05.z.f207384a.b(vASCommonFragment).e(com.tencent.mm.plugin.finder.activity.poi.uic.u0.class)) == null) {
            return rect;
        }
        View view = u0Var.D;
        Rect rect2 = u0Var.V;
        boolean z16 = false;
        boolean globalVisibleRect = view != null ? view.getGlobalVisibleRect(rect2) : false;
        Rect rect3 = u0Var.W;
        if (globalVisibleRect) {
            AppBarLayout appBarLayout = u0Var.C;
            if (appBarLayout != null ? appBarLayout.getGlobalVisibleRect(rect3) : false) {
                z16 = true;
            }
        }
        if (z16) {
            rect2.set(rect2.left, rect2.top, rect3.right, rect3.bottom);
        } else {
            rect2 = null;
        }
        return rect2 == null ? rect : rect2;
    }

    @Override // pp2.n8
    public void Q5(di5.p pVar) {
        this.f127698s = pVar;
    }

    @Override // pp2.n8
    public void S3(String eventId, Map paramMap) {
        kotlin.jvm.internal.o.g(eventId, "eventId");
        kotlin.jvm.internal.o.g(paramMap, "paramMap");
        com.tencent.mm.sdk.platformtools.m2.s(this.f127694o, "reportPOIDetailCustomEvent: ", null);
    }

    @Override // pp2.n8
    public void V4() {
        com.tencent.mm.sdk.platformtools.m2.s(this.f127694o, "showPOICorrectGuideView: ", null);
    }

    @Override // pp2.n8
    public void Z5(di5.a aVar) {
        this.f127695p = aVar;
    }

    public final void a() {
        com.tencent.mm.plugin.finder.activity.poi.uic.u0 u0Var;
        int i16;
        if (this.f127693n) {
            bo2.q qVar = this.f127689g;
            if (qVar != null) {
                Context context = this.f127686d;
                if (context == null) {
                    context = com.tencent.mm.sdk.platformtools.a3.f181960a;
                }
                int iC = com.tencent.mm.ui.nk.c(context);
                Point pointB = com.tencent.mm.ui.nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a);
                int i17 = pointB.x;
                int i18 = pointB.y;
                System.nanoTime();
                boolean z16 = com.tencent.mm.ui.oj.y() || com.tencent.mm.ui.oj.Q() || com.tencent.mm.ui.oj.A();
                String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                if (z16) {
                    i16 = i18 - iC;
                } else {
                    if (i18 >= i17) {
                        i17 = i18;
                    }
                    i16 = i17 - iC;
                }
                float f16 = i16 * 0.25f;
                int i19 = FinderDraggableLayout.f124078v;
                qVar.n(f16, true);
            }
            VASCommonFragment vASCommonFragment = this.f127688f;
            if (vASCommonFragment == null || (u0Var = (com.tencent.mm.plugin.finder.activity.poi.uic.u0) d05.z.f207384a.b(vASCommonFragment).e(com.tencent.mm.plugin.finder.activity.poi.uic.u0.class)) == null) {
                return;
            }
            u0Var.R = 3;
        }
    }

    @Override // pp2.n8
    public void onDestroy() {
        this.f127688f = null;
        this.f127689g = null;
    }

    @Override // pp2.n8
    public void y6(di5.p pVar) {
        this.f127697r = pVar;
    }
}
