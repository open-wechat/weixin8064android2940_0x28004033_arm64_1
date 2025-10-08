package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import androidx.legacy.widget.Space;
import com.tencent.mm.autogen.events.SnsAdWebViewFileResultEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.widget.ad.ScrollableLayout;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.MMWebView;
import dl.hv;

/* loaded from: classes4.dex */
public class k0 extends a2 implements com.tencent.mm.plugin.sns.ui.widget.ad.e1, com.tencent.mm.plugin.sns.ui.widget.ad.f1 {
    public e0 A;
    public boolean B;

    /* renamed from: s */
    public MMWebView f155566s;

    /* renamed from: t */
    public ScrollableLayout f155567t;

    /* renamed from: u */
    public View f155568u;

    /* renamed from: v */
    public yb0.m2 f155569v;

    /* renamed from: w */
    public final nx3.f f155570w;

    /* renamed from: x */
    public IListener f155571x;

    /* renamed from: y */
    public f0 f155572y;

    /* renamed from: z */
    public boolean f155573z;

    public k0(Context context, nx3.f fVar, ViewGroup viewGroup) {
        super(context, fVar, viewGroup);
        this.f155573z = false;
        this.A = null;
        this.B = false;
        try {
            this.f155570w = fVar;
            SnsMethodCalculate.markStartTimeMs("ensureEventListener", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent");
            if (this.f155571x == null) {
                final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
                IListener<SnsAdWebViewFileResultEvent> iListener = new IListener<SnsAdWebViewFileResultEvent>(b0Var) { // from class: com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent$4
                    {
                        this.__eventId = -1022821005;
                    }

                    @Override // com.tencent.mm.sdk.event.IListener
                    public boolean callback(IEvent iEvent) {
                        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent$4");
                        SnsAdWebViewFileResultEvent snsAdWebViewFileResultEvent = (SnsAdWebViewFileResultEvent) iEvent;
                        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent$4");
                        try {
                            k0.L(this.f155296d, snsAdWebViewFileResultEvent);
                        } catch (Throwable unused) {
                            com.tencent.mm.sdk.platformtools.m2.s("AdLandingFloatWebView", "resizing layout has wrong!", null);
                        }
                        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent$4");
                        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent$4");
                        return true;
                    }
                };
                this.f155571x = iListener;
                iListener.alive();
            }
            SnsMethodCalculate.markEndTimeMs("ensureEventListener", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent");
        } catch (Throwable unused) {
        }
    }

    public static void L(k0 k0Var, SnsAdWebViewFileResultEvent snsAdWebViewFileResultEvent) {
        hv hvVar;
        int i16;
        f0 f0Var;
        SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent");
        k0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("onEventCall", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent");
        if (snsAdWebViewFileResultEvent != null && (i16 = (hvVar = snsAdWebViewFileResultEvent.f52141g).f213087a) != 0 && i16 == 1) {
            int i17 = hvVar.f213088b;
            int i18 = hvVar.f213089c;
            Intent intent = hvVar.f213090d;
            SnsMethodCalculate.markStartTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent");
            if (i17 == 2003 && (f0Var = k0Var.f155572y) != null) {
                f0Var.b((Activity) k0Var.f155306d, i17, i18, intent);
            }
            SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent");
        }
        SnsMethodCalculate.markEndTimeMs("onEventCall", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent");
        SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent");
    }

    public static void N(k0 k0Var, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent");
        k0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("onResizeViewLayout", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent");
        View view = k0Var.f155568u;
        if (view != null && k0Var.f155567t != null && k0Var.f155566s != null) {
            view.getHeight();
            k0Var.f155567t.getHeight();
            k0Var.f155566s.getHeight();
            ViewGroup.LayoutParams layoutParams = k0Var.f155568u.getLayoutParams();
            layoutParams.height = i17;
            k0Var.f155568u.setLayoutParams(layoutParams);
            ViewGroup.LayoutParams layoutParams2 = k0Var.f155566s.getLayoutParams();
            int height = k0Var.f155567t.getHeight();
            Context context = k0Var.f155306d;
            SnsMethodCalculate.markStartTimeMs("computeWebViewHeight", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent");
            try {
                int i18 = ka.c(context)[1];
                if (height == i18 && oj.u(context, false)) {
                    height = i18 - oj.p(context);
                }
            } catch (Throwable unused) {
            }
            SnsMethodCalculate.markEndTimeMs("computeWebViewHeight", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent");
            layoutParams2.height = height;
            k0Var.f155566s.setLayoutParams(layoutParams2);
            k0Var.f155567t.setMaxYScrollOffset(i17);
            k0Var.f155567t.requestLayout();
        }
        SnsMethodCalculate.markEndTimeMs("onResizeViewLayout", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent");
        SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent");
    }

    public static boolean Q(Activity activity) {
        SnsMethodCalculate.markStartTimeMs("isActivityAlive", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent");
        boolean z16 = (activity == null || activity.isFinishing() || activity.isDestroyed()) ? false : true;
        SnsMethodCalculate.markEndTimeMs("isActivityAlive", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent");
        return z16;
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void I() {
        SnsMethodCalculate.markStartTimeMs("viewWillDestroy", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent");
        super.I();
        try {
            SnsMethodCalculate.markStartTimeMs("onViewWillDestroy", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent");
            com.tencent.mm.sdk.platformtools.m2.j("AdLandingFloatWebView", "the view is going to destroy", null);
            IListener iListener = this.f155571x;
            if (iListener != null) {
                iListener.dead();
            }
            yb0.m2 m2Var = this.f155569v;
            if (m2Var != null) {
                ((com.tencent.mm.plugin.webview.core.c3) m2Var).D0();
            }
            MMWebView mMWebView = this.f155566s;
            if (mMWebView != null) {
                mMWebView.destroy();
            }
            SnsMethodCalculate.markEndTimeMs("onViewWillDestroy", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent");
        } catch (Throwable unused) {
            com.tencent.mm.sdk.platformtools.m2.s("AdLandingFloatWebView", "the destroy method has something wrong", null);
        }
        SnsMethodCalculate.markEndTimeMs("viewWillDestroy", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent");
    }

    public final String O(String str) {
        SnsMethodCalculate.markStartTimeMs("fillUrlParams", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent");
        try {
            nx3.n0 n0VarS = s();
            if (n0VarS != null && !TextUtils.isEmpty(str)) {
                String strN = n0VarS.n();
                if (TextUtils.isEmpty(strN)) {
                    strN = n0VarS.o();
                }
                if (!TextUtils.isEmpty(strN)) {
                    str = pw3.x0.b(str, strN);
                }
                str = hr3.a.e(str);
            }
        } catch (Throwable unused) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingFloatWebView", "fill url param occur error!", null);
        }
        SnsMethodCalculate.markEndTimeMs("fillUrlParams", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent");
        return str;
    }

    public boolean P() {
        SnsMethodCalculate.markStartTimeMs("fixWebViewScroll", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent");
        try {
            int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_timeline_ad_h5_fix_scroll_switch, 1);
            com.tencent.mm.sdk.platformtools.m2.j("AdLandingFloatWebView", "fixWebViewScroll, exptValue=" + iSa, null);
            boolean z16 = iSa > 0;
            SnsMethodCalculate.markEndTimeMs("fixWebViewScroll", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent");
            return z16;
        } catch (Throwable unused) {
            SnsMethodCalculate.markEndTimeMs("fixWebViewScroll", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent");
            return true;
        }
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void g() {
        SnsMethodCalculate.markStartTimeMs("createView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent");
        super.g();
        SnsMethodCalculate.markStartTimeMs("obtainPlaceViewHeight", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent");
        if (!this.f155573z) {
            this.f155573z = true;
            try {
                View view = this.f155313n;
                if (view != null) {
                    ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                    if (viewTreeObserver.isAlive()) {
                        viewTreeObserver.addOnGlobalLayoutListener(new g0(this));
                    }
                }
            } catch (Throwable unused) {
            }
        }
        SnsMethodCalculate.markEndTimeMs("obtainPlaceViewHeight", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent");
        SnsMethodCalculate.markEndTimeMs("createView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public View i() {
        Context context = this.f155306d;
        SnsMethodCalculate.markStartTimeMs("customLayout", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent");
        try {
            this.f155567t = new ScrollableLayout(context, null);
            SnsMethodCalculate.markStartTimeMs("createWebView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent");
            String str = this.f155570w.F;
            String[] strArr = vk4.p0.f384078a;
            MMWebView mMWebViewA = y45.d2.a(context);
            mMWebViewA.Q0();
            SnsMethodCalculate.markEndTimeMs("createWebView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent");
            this.f155566s = mMWebViewA;
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
            Space space = new Space(context, null);
            this.f155568u = space;
            space.setLayoutParams(layoutParams);
            this.f155567t.addView(this.f155568u);
            this.f155572y = new f0();
            this.f155567t.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            this.f155567t.setDescendantScrollStatusHunter(this);
            this.f155567t.setOnScrollStatusListener(this);
            this.f155567t.setChildScrollableListener(new a0(this));
            if (P()) {
                this.f155566s.setWebViewCallbackClient(new b0(this));
            }
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -1);
            ScrollableLayout scrollableLayout = this.f155567t;
            MMWebView mMWebView = this.f155566s;
            scrollableLayout.getClass();
            SnsMethodCalculate.markStartTimeMs("addView", "com.tencent.mm.plugin.sns.ui.widget.ad.ScrollableLayout");
            try {
                scrollableLayout.addView(mMWebView, layoutParams2);
                scrollableLayout.f161089h = mMWebView;
            } catch (Throwable unused) {
                com.tencent.mm.sdk.platformtools.m2.s("ScrollLinearLayout", "the addView has something wrong!", null);
            }
            SnsMethodCalculate.markEndTimeMs("addView", "com.tencent.mm.plugin.sns.ui.widget.ad.ScrollableLayout");
        } catch (Throwable unused2) {
            com.tencent.mm.sdk.platformtools.m2.s("AdLandingFloatWebView", "the customLayout method has something wrong", null);
        }
        ScrollableLayout scrollableLayout2 = this.f155567t;
        SnsMethodCalculate.markEndTimeMs("customLayout", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent");
        return scrollableLayout2;
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void j() {
        SnsMethodCalculate.markStartTimeMs("fillItem", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent");
        try {
            if (this.f155569v == null) {
                String strO = O(this.f155570w.F);
                SnsMethodCalculate.markStartTimeMs("generateWebViewIntent", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent");
                Intent intent = new Intent();
                intent.putExtra("rawUrl", strO);
                intent.putExtra("useJs", true);
                intent.putExtra("type", -255);
                intent.putExtra("geta8key_scene", 69);
                SnsMethodCalculate.markEndTimeMs("generateWebViewIntent", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent");
                this.f155569v = ((xb0.r3) ((yb0.b3) bv4.n0.c(yb0.b3.class))).aa(this.f155566s, 69);
                e0 e0Var = this.A;
                Context context = this.f155306d;
                if (e0Var == null) {
                    this.A = new e0(context, this.f155569v);
                }
                ((com.tencent.mm.plugin.webview.core.q0) this.f155569v).E(new z(this));
                this.f155566s.setWebChromeClient(new y45.f2(new j0((Activity) context, ((com.tencent.mm.plugin.webview.core.q0) this.f155569v).Q, this.f155572y)));
                ((com.tencent.mm.plugin.webview.core.q0) this.f155569v).q0();
                this.f155569v.j(intent);
            }
        } catch (Throwable unused) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingFloatWebView", "bind webview callback failed", null);
        }
        SnsMethodCalculate.markEndTimeMs("fillItem", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent");
    }
}
