package com.tencent.mm.plugin.finder.webview;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment;
import com.tencent.mm.plugin.finder.viewmodel.component.p90;
import com.tencent.mm.plugin.scanner.MultiCodeMaskView;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.MMWebView;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.UUID;
import wq4.am;
import yb0.m2;

/* loaded from: classes6.dex */
public final class l0 implements n0 {

    /* renamed from: n, reason: collision with root package name */
    public static boolean f128681n;

    /* renamed from: a, reason: collision with root package name */
    public final Context f128682a;

    /* renamed from: b, reason: collision with root package name */
    public final ep2.l f128683b;

    /* renamed from: c, reason: collision with root package name */
    public final ep2.p f128684c;

    /* renamed from: d, reason: collision with root package name */
    public MMWebView f128685d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f128686e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f128687f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f128688g;

    /* renamed from: h, reason: collision with root package name */
    public MMActivity f128689h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f128690i;

    /* renamed from: j, reason: collision with root package name */
    public DialogInterface.OnDismissListener f128691j;

    /* renamed from: k, reason: collision with root package name */
    public final ep2.a0 f128692k;

    /* renamed from: l, reason: collision with root package name */
    public final p0 f128693l;

    /* renamed from: m, reason: collision with root package name */
    public final FinderWebViewScrollViewWrapper$lifecycleObserver$1 f128694m;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v7, types: [androidx.lifecycle.x, com.tencent.mm.plugin.finder.webview.FinderWebViewScrollViewWrapper$lifecycleObserver$1] */
    public l0(Context context, String url, ep2.l dialog, int i16, String str, ep2.p scConfig, Map map) {
        m2 webViewController;
        MMWebView mMWebView;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(dialog, "dialog");
        kotlin.jvm.internal.o.g(scConfig, "scConfig");
        this.f128682a = context;
        this.f128683b = dialog;
        this.f128684c = scConfig;
        ep2.a0 a0Var = new ep2.a0(this);
        this.f128692k = a0Var;
        am amVar = new am();
        amVar.f394891e = UUID.randomUUID().toString();
        amVar.f394892f = url;
        FinderWebViewHelper finderWebViewHelper = new FinderWebViewHelper(context, amVar, null, i16, scConfig.f222998f, 4, null);
        finderWebViewHelper.setDialogWindow(dialog.getWindow());
        MultiCodeMaskView multiCodeMaskView = a0Var.f222945i;
        if (multiCodeMaskView == null) {
            kotlin.jvm.internal.o.o("codeMaskView");
            throw null;
        }
        finderWebViewHelper.setCodeMaskView(multiCodeMaskView);
        finderWebViewHelper.getWebViewEnv().f128736d = str;
        finderWebViewHelper.setWxWebViewEnvMap(map);
        this.f128693l = finderWebViewHelper;
        ?? r16 = new androidx.lifecycle.x() { // from class: com.tencent.mm.plugin.finder.webview.FinderWebViewScrollViewWrapper$lifecycleObserver$1
            @androidx.lifecycle.l0(androidx.lifecycle.m.ON_DESTROY)
            public final void onDestroy() {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.AdCenterDialog", "OnLifecycleEvent onDestroy", null);
                ep2.l lVar = this.f128607d.f128683b;
                if (lVar.isAttachedToWindow()) {
                    lVar.b();
                }
            }

            @androidx.lifecycle.l0(androidx.lifecycle.m.ON_PAUSE)
            public final void onPause() {
                l0.f128681n = false;
                com.tencent.mm.sdk.platformtools.m2.j("Finder.AdCenterDialog", "OnLifecycleEvent onPause", null);
            }

            @androidx.lifecycle.l0(androidx.lifecycle.m.ON_RESUME)
            public final void onResume() {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.AdCenterDialog", "OnLifecycleEvent onResume", null);
            }

            @androidx.lifecycle.l0(androidx.lifecycle.m.ON_STOP)
            public final void onStop() {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.AdCenterDialog", "OnLifecycleEvent onStop", null);
            }
        };
        this.f128694m = r16;
        finderWebViewHelper.addWebViewStateListener(new i0(this));
        this.f128685d = finderWebViewHelper.getWithInitWebView();
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (((p90) zVar.a((AppCompatActivity) context).e(p90.class)) != null && (context instanceof Activity) && (webViewController = finderWebViewHelper.getWebViewController()) != null && (mMWebView = this.f128685d) != null) {
            mMWebView.setWebChromeClient(new r(new WeakReference(context), new WeakReference(webViewController)));
        }
        ah0.v.V(new j0(this));
        dialog.setOnDismissListener(new f0(this));
        MMWebView mMWebView2 = this.f128685d;
        kotlin.jvm.internal.o.d(mMWebView2);
        a0Var.f222940d = mMWebView2;
        mMWebView2.O0(new ep2.t(a0Var));
        RelativeInterceptScrollLayout relativeInterceptScrollLayout = a0Var.f222939c;
        if (relativeInterceptScrollLayout == null) {
            kotlin.jvm.internal.o.o("mWebViewContainer");
            throw null;
        }
        relativeInterceptScrollLayout.addView(a0Var.f222940d, new RelativeLayout.LayoutParams(-1, -2));
        MMWebView mMWebView3 = a0Var.f222940d;
        if (mMWebView3 != null) {
            mMWebView3.setWebViewCallbackClient(a0Var.f222950n);
        }
        a0Var.f222947k = new g0(this);
        k0 k0Var = new k0(this);
        if (vs4.c.a()) {
            a0Var.f222949m = k0Var;
        } else {
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        }
        if (context instanceof MMActivity) {
            MMActivity mMActivity = (MMActivity) context;
            this.f128689h = mMActivity;
            mMActivity.getLifecycle().a(r16);
        } else if (context instanceof MMFinderFragment) {
            MMFinderFragment mMFinderFragment = (MMFinderFragment) context;
            if (mMFinderFragment.getActivity() instanceof MMActivity) {
                FragmentActivity activity = mMFinderFragment.getActivity();
                kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
                this.f128689h = (MMActivity) activity;
                FragmentActivity activity2 = mMFinderFragment.getActivity();
                kotlin.jvm.internal.o.e(activity2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
                ((MMActivity) activity2).getLifecycle().a(r16);
            }
        }
        dialog.setCurScrollHeightListener(finderWebViewHelper.getScrollHeightListener());
    }

    @Override // com.tencent.mm.plugin.finder.webview.n0
    public ep2.m a() {
        return this.f128683b;
    }

    public final void b() {
        Window window;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.AdCenterDialog", "realShow", null);
        ep2.l lVar = this.f128683b;
        lVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderScrollDialog", "show", null);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 80;
        Context context = lVar.getContext();
        MMActivity mMActivity = context instanceof MMActivity ? (MMActivity) context : null;
        View decorView = (mMActivity == null || (window = mMActivity.getWindow()) == null) ? null : window.getDecorView();
        FrameLayout frameLayout = decorView instanceof FrameLayout ? (FrameLayout) decorView : null;
        if (frameLayout != null) {
            frameLayout.addView(lVar, layoutParams);
        }
        f128681n = true;
    }

    public void c() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.AdCenterDialog", "showDialog showAfterWebViewReady: %b, webViewReady: %b", Boolean.valueOf(this.f128688g), Boolean.valueOf(this.f128686e));
        if (!this.f128688g) {
            b();
        } else if (this.f128686e) {
            b();
        } else {
            this.f128687f = true;
        }
    }
}
