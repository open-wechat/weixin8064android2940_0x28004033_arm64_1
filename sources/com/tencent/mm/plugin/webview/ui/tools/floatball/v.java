package com.tencent.mm.plugin.webview.ui.tools.floatball;

import android.view.View;
import android.widget.FrameLayout;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.ball.view.ContentFloatBallEduView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.widget.SwipeBackLayout;
import rd5.t0;
import s65.n6;

/* loaded from: classes6.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public boolean f174170a;

    /* renamed from: b, reason: collision with root package name */
    public ContentFloatBallEduView f174171b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f174172c;

    /* renamed from: d, reason: collision with root package name */
    public wt.b0 f174173d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f174174e = oh5.h.a(t.f174167d);

    /* renamed from: f, reason: collision with root package name */
    public Long f174175f;

    /* renamed from: g, reason: collision with root package name */
    public Boolean f174176g;

    public final boolean a(long j16, wt.c0 scene) {
        boolean zBooleanValue;
        kotlin.jvm.internal.o.g(scene, "scene");
        Long l16 = this.f174175f;
        if (l16 == null || l16 == null || l16.longValue() != j16) {
            this.f174175f = Long.valueOf(j16);
            Boolean boolValueOf = Boolean.valueOf(((vt.f0) ((wt.d0) n0.c(wt.d0.class))).aa(scene));
            this.f174176g = boolValueOf;
            kotlin.jvm.internal.o.d(boolValueOf);
            zBooleanValue = boolValueOf.booleanValue();
        } else {
            Boolean bool = this.f174176g;
            zBooleanValue = bool != null ? bool.booleanValue() : false;
        }
        scene.toString();
        return zBooleanValue;
    }

    public final void b(MMActivity mMActivity, boolean z16, di5.a aVar) {
        int width;
        androidx.appcompat.app.b supportActionBar = mMActivity.getSupportActionBar();
        View viewJ = supportActionBar != null ? supportActionBar.j() : null;
        m2.j("MicroMsg.WebViewFloatBallEduHelper", "doAddFloatBallEduView actionBar.customView: " + viewJ, null);
        if (viewJ == null) {
            return;
        }
        View viewFindViewById = viewJ.findViewById(R.id.f39223fq);
        if (viewFindViewById == null || viewFindViewById.getVisibility() == 8) {
            m2.e("MicroMsg.WebViewFloatBallEduHelper", "doAddFloatBallEduView optionIcon invalid and not show", null);
            return;
        }
        int[] iArrR = ah0.v.r(viewJ);
        viewJ.getHeight();
        SwipeBackLayout swipeBackLayout = mMActivity.getSwipeBackLayout();
        if (swipeBackLayout == null) {
            m2.e("MicroMsg.WebViewFloatBallEduHelper", "doAddFloatBallEduView swipeLayout is null", null);
            return;
        }
        View viewFindViewById2 = swipeBackLayout.findViewById(R.id.jlt);
        if (viewFindViewById2 == null) {
            m2.e("MicroMsg.WebViewFloatBallEduHelper", "doAddFloatBallEduView contentRootLayout is null", null);
            width = 0;
        } else {
            width = swipeBackLayout.getWidth() - viewFindViewById2.getWidth();
        }
        m2.j("MicroMsg.WebViewFloatBallEduHelper", "doAddFloatBallEduView swipeLayout: " + swipeBackLayout + ", childCount: " + swipeBackLayout.getChildCount() + ", diff: " + width, null);
        ContentFloatBallEduView contentFloatBallEduView = this.f174171b;
        if (contentFloatBallEduView != null) {
            wt.d0 d0Var = (wt.d0) n0.c(wt.d0.class);
            wt.b0 b0Var = this.f174173d;
            kotlin.jvm.internal.o.d(b0Var);
            contentFloatBallEduView.setEduText(((vt.f0) d0Var).fa(b0Var));
        }
        ContentFloatBallEduView contentFloatBallEduView2 = this.f174171b;
        if (contentFloatBallEduView2 != null) {
            contentFloatBallEduView2.setArrowIconPosition(lk.a(mMActivity, 13));
        }
        ContentFloatBallEduView contentFloatBallEduView3 = this.f174171b;
        if (contentFloatBallEduView3 != null) {
            contentFloatBallEduView3.setMarginEnd(width);
        }
        ContentFloatBallEduView contentFloatBallEduView4 = this.f174171b;
        if (contentFloatBallEduView4 != null) {
            contentFloatBallEduView4.setTopOffsetY(viewJ.getHeight() + iArrR[1]);
        }
        ContentFloatBallEduView contentFloatBallEduView5 = this.f174171b;
        if (contentFloatBallEduView5 != null) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 8388613;
            contentFloatBallEduView5.setLayoutParams(layoutParams);
        }
        if (z16) {
            n6.b(swipeBackLayout, this.f174171b);
            if (aVar != null) {
                aVar.invoke();
            }
        }
        ((t0) t0.f344539d).B(new r(this));
    }

    public final void c() {
        m2.j("MicroMsg.WebViewFloatBallEduHelper", "hideFloatBallEduView", null);
        this.f174172c = true;
        ContentFloatBallEduView contentFloatBallEduView = this.f174171b;
        if (contentFloatBallEduView == null) {
            return;
        }
        contentFloatBallEduView.setVisibility(8);
    }
}
