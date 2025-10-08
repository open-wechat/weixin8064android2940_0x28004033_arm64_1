package com.tencent.mm.plugin.ball.ui;

import android.app.Activity;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.ball.view.FloatIndicatorView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.widget.SwipeBackLayout;

/* loaded from: classes13.dex */
public class u0 {

    /* renamed from: a, reason: collision with root package name */
    public final wh1.w f87941a;

    /* renamed from: b, reason: collision with root package name */
    public final fi1.h f87942b;

    /* renamed from: c, reason: collision with root package name */
    public FloatIndicatorView f87943c;

    /* renamed from: d, reason: collision with root package name */
    public int f87944d;

    /* renamed from: e, reason: collision with root package name */
    public int f87945e;

    /* renamed from: f, reason: collision with root package name */
    public FrameLayout.LayoutParams f87946f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f87947g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f87948h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f87949i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f87950j;

    /* renamed from: k, reason: collision with root package name */
    public long f87951k = -1;

    /* renamed from: l, reason: collision with root package name */
    public float f87952l;

    public u0(wh1.w wVar, fi1.h hVar) {
        this.f87941a = wVar;
        this.f87942b = hVar;
        FloatIndicatorView floatIndicatorView = new FloatIndicatorView(wVar.getActivity(), null);
        this.f87943c = floatIndicatorView;
        floatIndicatorView.setOnOrientationChangedListener(new r0(this));
        boolean z16 = is4.a.B(a3.f181960a) > is4.a.k(a3.f181960a);
        m2.j("MicroMsg.FloatIndicatorController", "updateOrientation, isLandscape:%b", Boolean.valueOf(z16));
        this.f87947g = z16;
        d();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        this.f87946f = layoutParams;
        layoutParams.gravity = 8388693;
        layoutParams.bottomMargin = this.f87945e;
        layoutParams.rightMargin = this.f87944d;
        this.f87943c.setLayoutParams(layoutParams);
        m2.j("MicroMsg.FloatIndicatorController", "createFloatIndicator layoutParams, right:%s, bottom:%s", Integer.valueOf(this.f87946f.rightMargin), Integer.valueOf(this.f87946f.bottomMargin));
    }

    public final int a() {
        wh1.w wVar = this.f87941a;
        return wVar.b() >= 0 ? wVar.b() : ji1.c0.f280168t;
    }

    public final void b() {
        FloatIndicatorView floatIndicatorView;
        if (this.f87949i && (floatIndicatorView = this.f87943c) != null) {
            floatIndicatorView.setVisibility(8);
            this.f87949i = false;
        }
    }

    public void c() {
        m2.j("MicroMsg.FloatIndicatorController", "start FloatIndicatorController", null);
        b();
        this.f87951k = -1L;
        int i16 = 0;
        this.f87948h = false;
        this.f87949i = false;
        this.f87950j = false;
        wh1.w wVar = this.f87941a;
        if (wVar.t()) {
            wVar.g(new s0(this));
            FloatIndicatorView floatIndicatorView = this.f87943c;
            if (floatIndicatorView != null) {
                floatIndicatorView.setVisibility(8);
                ViewGroup viewGroupA = wVar.a();
                try {
                    if (this.f87943c.getParent() != null) {
                        m2.s("MicroMsg.FloatIndicatorController", "attachFloatIndicatorView, already attached", null);
                        return;
                    }
                    int childCount = viewGroupA.getChildCount();
                    while (true) {
                        if (i16 >= viewGroupA.getChildCount()) {
                            break;
                        }
                        if (viewGroupA.getChildAt(i16) instanceof SwipeBackLayout) {
                            childCount = i16 + 1;
                            break;
                        }
                        i16++;
                    }
                    viewGroupA.addView(this.f87943c, childCount);
                } catch (Exception e16) {
                    m2.n("MicroMsg.FloatIndicatorController", e16, "attachFloatIndicatorView exception:%s", e16);
                }
            }
        }
    }

    public final void d() {
        int iC;
        Activity activity = this.f87941a.getActivity();
        int i16 = ji1.c0.f280149a;
        try {
            iC = nk.c(activity);
        } catch (Exception e16) {
            m2.e("MicroMsg.FloatBallViewConstants", "getNavigationBarHeight exception:%s", e16);
            iC = 0;
        }
        ji1.c0.f280168t = iC;
        if (this.f87947g) {
            int i17 = ji1.c0.f280166r;
            this.f87945e = -i17;
            this.f87944d = a() - i17;
        } else {
            int i18 = ji1.c0.f280166r;
            this.f87944d = -i18;
            this.f87945e = a() - i18;
        }
    }
}
