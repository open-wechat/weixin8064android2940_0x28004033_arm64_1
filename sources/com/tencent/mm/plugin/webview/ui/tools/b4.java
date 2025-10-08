package com.tencent.mm.plugin.webview.ui.tools;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMWebView;

/* loaded from: classes3.dex */
public final class b4 {

    /* renamed from: l, reason: collision with root package name */
    public static final x3 f173887l = new x3(null);

    /* renamed from: a, reason: collision with root package name */
    public final View f173888a;

    /* renamed from: b, reason: collision with root package name */
    public final View f173889b;

    /* renamed from: c, reason: collision with root package name */
    public final MMWebView f173890c;

    /* renamed from: d, reason: collision with root package name */
    public long f173891d;

    /* renamed from: e, reason: collision with root package name */
    public int f173892e;

    /* renamed from: f, reason: collision with root package name */
    public final int f173893f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f173894g;

    /* renamed from: h, reason: collision with root package name */
    public Boolean f173895h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f173896i;

    /* renamed from: j, reason: collision with root package name */
    public int f173897j;

    /* renamed from: k, reason: collision with root package name */
    public final oh5.g f173898k;

    public b4(View bottomNavigator, View root, MMWebView mMWebView) {
        kotlin.jvm.internal.o.g(bottomNavigator, "bottomNavigator");
        kotlin.jvm.internal.o.g(root, "root");
        this.f173888a = bottomNavigator;
        this.f173889b = root;
        this.f173890c = mMWebView;
        this.f173893f = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 16);
        if (mMWebView != null) {
            this.f173896i = mMWebView.isXWalkKernel();
        }
        this.f173898k = oh5.h.a(new y3(this));
    }

    public static final void a(b4 b4Var, boolean z16) {
        if (!b4Var.f173896i) {
            View view = b4Var.f173889b;
            if (view.getLayoutParams() instanceof RelativeLayout.LayoutParams) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                if (z16) {
                    layoutParams2.addRule(2, R.id.php);
                } else {
                    layoutParams2.removeRule(2);
                }
                view.setLayoutParams(layoutParams2);
                return;
            }
            return;
        }
        if (b4Var.f173897j <= 0) {
            b4Var.f173897j = b4Var.f173888a.getHeight();
        }
        MMWebView mMWebView = b4Var.f173890c;
        if (z16) {
            if (mMWebView != null) {
                mMWebView.setBottomHeight(b4Var.f173897j);
            }
        } else if (mMWebView != null) {
            mMWebView.setBottomHeight(0);
        }
    }

    public final void b() {
        View view = this.f173888a;
        if (view.getVisibility() == 8) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewBottomNavigatorHelper", "hideBottomNavigator", null);
        view.clearAnimation();
        view.animate().setDuration(300L).translationY(view.getHeight()).setInterpolator(new AccelerateInterpolator(2.0f)).setListener(new z3(this)).start();
    }

    public final void c() {
        View view = this.f173888a;
        if (view.getVisibility() == 0) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewBottomNavigatorHelper", "showBottomNavigator", null);
        view.clearAnimation();
        view.animate().setDuration(300L).translationY(0.0f).setInterpolator(new AccelerateInterpolator(2.0f)).setListener(new a4(this)).start();
    }
}
